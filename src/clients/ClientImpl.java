/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clients;

import common.ClientInterface;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
/**
 *
 * @author Jessica
 */

public class ClientImpl extends UnicastRemoteObject implements ClientInterface {

    private final String name;
    private ClientUI ui;

    public ClientImpl(String name) throws RemoteException {
        super();
        this.name = name;
    }
    
    public void setUI(ClientUI aThis) {
        this.ui = ui;
    }

    @Override
    public void receiveMessage(String message) throws RemoteException {
        // Affiche les messages reçus dans la console du client
        System.out.println(message);
    }

    public String getName() {
        return name;
    }

    
}

