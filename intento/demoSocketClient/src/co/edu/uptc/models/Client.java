package co.edu.uptc.models;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

import co.edu.uptc.interfaces.UfoInterface.presenter;

public class Client implements co.edu.uptc.interfaces.UfoInterface.model {
    private String ip = "localhost";
    private int port = 5000;
    private Socket socket;
    private ObjectInputStream reader;
    private ObjectOutputStream writer;
    private presenter presenter;

    public void connect() {
        try {
            socket = new Socket(ip, port);
            writer = new ObjectOutputStream(socket.getOutputStream());
            reader = new ObjectInputStream(socket.getInputStream());

            // Escuchar actualizaciones desde el servidor
            new Thread(this::listenForUpdates).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void listenForUpdates() {
        try {
            while (true) {
                Object response = reader.readObject();
                if (response instanceof ArrayList) {
                    ArrayList<int[]> points = (ArrayList<int[]>) response;
                    presenter.recievedPoints(points); // Actualizar vista
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void setPresenter(presenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void getCoordenadas(int[] coordenadas) {
        try {
            writer.writeObject(coordenadas);
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
