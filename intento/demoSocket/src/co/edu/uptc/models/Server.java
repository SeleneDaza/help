package co.edu.uptc.models;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server {
    private ServerSocket serverSocket;
    private CopyOnWriteArrayList<ClientHandler> clients;
    private ArrayList<int[]> points;
    private int clientIdCounter;

    public Server(int port) {
        try {
            serverSocket = new ServerSocket(port);
            clients = new CopyOnWriteArrayList<>();
            points = new ArrayList<>();
            clientIdCounter = 0;
            System.out.println("Servidor iniciado en el puerto " + port);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void start() {
        while (true) {
            try {
                Socket clientSocket = serverSocket.accept();
                clientIdCounter++;
                ClientHandler clientHandler = new ClientHandler(clientSocket, clientIdCounter, this);
                clients.add(clientHandler);
                System.out.println("Cliente " + clientIdCounter + " conectado.");
                new Thread(clientHandler).start();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void broadcastPoints() {
        for (ClientHandler client : clients) {
            client.sendPoints(points);
        }
    }

    public synchronized void addPoint(int[] point) {
        points.add(point);
        broadcastPoints();
    }
}
