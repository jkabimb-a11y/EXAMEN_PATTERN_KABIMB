package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Set;

public class ClientHandler extends Thread {
    private final Socket socket;
    private final Set<ClientHandler> clients;
    private PrintWriter writer;
    private String username;

    public ClientHandler(Socket socket, Set<ClientHandler> clients) {
        this.socket = socket;
        this.clients = clients;
    }

    @Override
    public void run() {
        try (
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ) {
            writer = new PrintWriter(socket.getOutputStream(), true);

            writer.println("Entrez votre nom : ");
            username = reader.readLine();

            if (username == null || username.trim().isEmpty()) {
                username = "Utilisateur" + socket.getPort();
            }

            broadcast("[SERVEUR] " + username + " a rejoint le chat.", this);
            writer.println("Bienvenue " + username + " ! Tapez /quit pour quitter.");

            String message;
            while ((message = reader.readLine()) != null) {
                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
                broadcast(username + " : " + message, this);
            }
        } catch (IOException e) {
            System.out.println("Connexion perdue avec un client.");
        } finally {
            disconnect();
        }
    }

    private void broadcast(String message, ClientHandler sender) {
        synchronized (clients) {
            for (ClientHandler client : clients) {
                if (client != sender) {
                    client.sendMessage(message);
                }
            }
        }
    }

    private void sendMessage(String message) {
        if (writer != null) {
            writer.println(message);
        }
    }

    private void disconnect() {
        clients.remove(this);
        if (username != null) {
            broadcast("[SERVEUR] " + username + " a quitte le chat.", this);
            System.out.println(username + " est deconnecte.");
        }

        try {
            socket.close();
        } catch (IOException e) {
            System.out.println("Erreur fermeture socket : " + e.getMessage());
        }
    }
}
