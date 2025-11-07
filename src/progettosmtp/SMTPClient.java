package progettosmtp;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class SMTPClient {

    private BufferedReader reader;
    private BufferedWriter writer;
    private Socket socket;
    private SMTPResponse lastResponse;
    private String server;

    public SMTPClient(String server) {
        this.server = server;
    }

    public void connect() throws IOException {
        String host = "127.0.0.1";
        int port = 25;

        System.out.println("Connessione al server SMTP su " + host + ":" + port + "...");
        socket = new Socket(host, port);
        reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        String responseLine = reader.readLine();
        System.out.println("Risposta dal server: " + responseLine);
        lastResponse = SMTPResponseParser.parse(responseLine);
    }

    Scanner scanner = new Scanner(System.in);

    public void helo() throws IOException {
        System.out.print("Inserisci nome del client: ");
        String nomeClient = scanner.nextLine();

        sendCommand("HELO " + nomeClient);
    }

    public void from() throws IOException {
        System.out.print("Inserisci indirizzo mittente: ");
        String mittente = scanner.nextLine();

        sendCommand("MAIL FROM:<" + mittente + ">");
    }

    public void to() throws IOException {
        System.out.print("Inserisci indirizzo destinatario: ");
        String destinatario = scanner.nextLine();

        sendCommand("RCPT TO:<" + destinatario + ">");
    }

    public void data() throws IOException {
        sendCommand("DATA");

        System.out.print("Inserisci l'oggetto del messaggio: ");
        String oggetto = scanner.nextLine();
        System.out.println("Scrivi il messaggio (termina con '.'):");

        StringBuilder messaggio = new StringBuilder();
        messaggio.append("Subject: ").append(oggetto).append("\r\n");
        messaggio.append("\r\n");

        while (true) {
            String riga = scanner.nextLine();
            if (riga.equals(".")) {
                break;
            }
            messaggio.append(riga).append("\r\n");
        }

        writer.write(messaggio.toString());
        writer.write(".\r\n");
        writer.flush();

        String responseLine = reader.readLine();
        lastResponse = SMTPResponseParser.parse(responseLine);

        quit();
    }

    public SMTPResponse quit() throws IOException {
        SMTPResponse response = sendCommand("QUIT");
        System.out.println("Connessione terminata dal client.");
        socket.close();
        return response;
    }

    public SMTPResponse getLastResponse() {
        return lastResponse;
    }

    public void closeConnection() throws IOException {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }

    private SMTPResponse sendCommand(String command) throws IOException {
        writer.write(command + "\r\n");
        writer.flush();

        String responseLine = reader.readLine();
        System.out.println(responseLine);

        lastResponse = SMTPResponseParser.parse(responseLine);
        return lastResponse;
    }
}
