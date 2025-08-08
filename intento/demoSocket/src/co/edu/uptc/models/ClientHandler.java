package co.edu.uptc.models;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private ObjectInputStream reader;
    private ObjectOutputStream writer;
    private int clientId;
    private Server server;

    public ClientHandler(Socket clientSocket, int clientId, Server server) {
        this.clientSocket = clientSocket;
        this.clientId = clientId;
        this.server = server;

        try {
            writer = new ObjectOutputStream(clientSocket.getOutputStream());
            reader = new ObjectInputStream(clientSocket.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                // Recibir un punto del cliente
                int[] point = (int[]) reader.readObject();
                System.out.println("Cliente " + clientId + " envió: " + point[0] + ", " + point[1]);

                // Añadir punto a la lista global y notificar a todos
                server.addPoint(point);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Cliente " + clientId + " desconectado.");
        } finally {
            closeResources();
        }
    }

    public void sendPoints(ArrayList<int[]> points) {
        try {
            writer.writeObject(points);
            writer.flush();
            writer.reset(); // Borra el estado de los objetos serializados
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void closeResources() {
        try {
            if (reader != null)
                reader.close();
            if (writer != null)
                writer.close();
            if (clientSocket != null)
                clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
