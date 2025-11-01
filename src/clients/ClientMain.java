/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clients;
 
import common.ServerInterface;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
/**
 *
 * @author Jessica
 */




public class ClientMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Entrez votre pseudo : ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) name = "Utilisateur";

            // Connexion au serveur local
            ServerInterface server = (ServerInterface) Naming.lookup("rmi://localhost/ChatServer");

            ClientImpl client = new ClientImpl(name);

            // Inscription
            server.registerClient(client);
            System.out.println("Connecté au chat en local. Tapez vos messages. /quit pour quitter.");

            // Lire la console et envoyer les messages
            while (true) {
                String line = scanner.nextLine();
                if (line == null) continue;
                line = line.trim();
                if (line.equalsIgnoreCase("/quit")) {
                    try {
                        server.unregisterClient(client);
                    } catch (Exception ex) { /* ignore */ }
                    System.out.println("Déconnecté. Au revoir !");
                    System.exit(0);
                }
                if (!line.isEmpty()) {
                    server.broadcastMessage(name + " : " + line);
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur client :");
            e.printStackTrace();
        } finally {
            // scanner.close();  // On évite de fermer System.in si NetBeans le réutilise
        }
    }
}

