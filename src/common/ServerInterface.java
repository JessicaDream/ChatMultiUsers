/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package common;
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author Jessica
 */
public interface ServerInterface extends Remote{
    
    void registerClient(ClientInterface client) throws RemoteException;
    void unregisterClient(ClientInterface client) throws RemoteException;
    void broadcastMessage(String message) throws RemoteException;
}
