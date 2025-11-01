/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import common.ServerInterface;
import common.ClientInterface;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/**
 *
 * @author Jessica
 */


import common.ServerInterface;
import common.ClientInterface;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ServerImpl extends UnicastRemoteObject implements ServerInterface {

    // Use a thread-safe list to avoid ConcurrentModificationException
    private final List<ClientInterface> clients;

    protected ServerImpl() throws RemoteException {
        clients = new CopyOnWriteArrayList<>();
    }

    @Override
    public synchronized void registerClient(ClientInterface client) throws RemoteException {
        if (!clients.contains(client)) {
            clients.add(client);
            System.out.println("Client enregistré. Total clients = " + clients.size());
            broadcastMessage("[Serveur] Un nouveau participant a rejoint le chat. (" + clients.size() + ")");
        }
    }

    @Override
    public synchronized void unregisterClient(ClientInterface client) throws RemoteException {
        clients.remove(client);
        System.out.println("Client désinscrit. Total clients = " + clients.size());
        broadcastMessage("[Serveur] Un participant a quitté le chat. (" + clients.size() + ")");
    }

    @Override
    public void broadcastMessage(String message) throws RemoteException {
        System.out.println("Diffusion: " + message);
        // CopyOnWriteArrayList allows safe iteration while removing clients on failure
        for (ClientInterface c : clients) {
            try {
                c.receiveMessage(message);
            } catch (RemoteException e) {
                // si un client est mort, on le supprime
                System.out.println("Impossible d'envoyer à un client — suppression.");
                clients.remove(c);
            }
        }
    }
}

