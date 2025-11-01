/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clients;

import common.ServerInterface;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.rmi.Naming;
import java.rmi.RemoteException;


/**
 *
 * @author Jessica
 */


public class ClientUI extends JFrame {
    private JTextArea textArea;
    private JTextField inputField;
    private JButton sendButton;
    private ServerInterface server;
    private ClientImpl client;
    private String name;

    public ClientUI(String name, ServerInterface server) throws RemoteException {
        this.name = name;
        this.server = server;
        this.client = new ClientImpl(name);
        initUI();

        try {
            server.registerClient(client);
            client.setUI(this);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur de connexion au serveur : " + e.getMessage());
        }
    }

    private void initUI() {
        setTitle("Chat de " + name);
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Envoyer");
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // Action du bouton "Envoyer"
        sendButton.addActionListener((ActionEvent e) -> sendMessage());
        inputField.addActionListener((ActionEvent e) -> sendMessage());

        setVisible(true);
    }

    private void sendMessage() {
        try {
            String message = inputField.getText().trim();
            if (!message.isEmpty()) {
                server.broadcastMessage(name + " : " + message);
                inputField.setText("");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur d’envoi : " + e.getMessage());
        }
    }

    // Affiche un message reçu (appelé par ChatClientImpl)
    public void displayMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            textArea.append(message + "\n");
        });
    }

    public static void main(String[] args) {
        try {
            String name = JOptionPane.showInputDialog("Entrez votre nom :");
            ServerInterface server = (ServerInterface) Naming.lookup("rmi://localhost/ChatServer");
            new ClientUI(name, server);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Impossible de se connecter au serveur !");
        }
    }
}

