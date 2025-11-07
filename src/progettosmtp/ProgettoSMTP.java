package progettosmtp;

import java.io.IOException;
import java.util.Scanner;

public class ProgettoSMTP {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String server = "Papercut";

        try {
            SMTPClient client = new SMTPClient("Papercut");
            client.connect();
            client.helo();
            client.from();
            client.to();
            client.data();
            client.closeConnection();

        } catch (IOException e) {
            System.err.println("Errore");
        }
    }
}
