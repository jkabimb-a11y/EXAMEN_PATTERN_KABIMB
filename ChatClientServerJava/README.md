# Chat Client-Serveur en Java

Ce petit projet illustre l'architecture client-serveur avec Java Socket.

## Architecture

Le projet est divise en deux parties :

- `server` : contient le serveur de chat.
- `client` : contient l'application cliente.

Le serveur ecoute les connexions sur le port `5000`. Chaque client se connecte au serveur, saisit son nom, puis peut envoyer des messages aux autres clients connectes.

## Structure du projet

```text
ChatClientServerJava/
├── src/
│   ├── server/
│   │   ├── ChatServer.java
│   │   └── ClientHandler.java
│   └── client/
│       └── ChatClient.java
├── scripts/
│   ├── run-server.bat
│   ├── run-client.bat
│   ├── run-server.sh
│   └── run-client.sh
└── README.md
```

## Compilation

Dans le dossier du projet, executer :

```bash
javac -d out src/server/*.java src/client/*.java
```

## Execution du serveur

```bash
java -cp out server.ChatServer
```

## Execution du client

Dans un autre terminal :

```bash
java -cp out client.ChatClient
```

Pour tester avec plusieurs clients, ouvrir plusieurs terminaux et lancer plusieurs fois la commande du client.

## Commande pour quitter

Dans le client, taper :

```text
/quit
```

## Principe client-serveur

- Le serveur attend les connexions des clients.
- Chaque client communique avec le serveur par socket TCP.
- Le serveur recoit les messages d'un client et les retransmet aux autres clients.
- Chaque client a deux traitements : l'envoi de messages et la reception de messages.
