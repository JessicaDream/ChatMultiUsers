 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import common.ServerInterface;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

/**
 *
 * @author Jessica
 */

public class ServerMain {
    public static void main(String[] args) {
        try {
            // Lancer un registre RMI local sur le port 1099 (pas besoin d'exécuter rmiregistry séparément)
            LocateRegistry.createRegistry(1099);
            ServerInterface server = new ServerImpl();

            // Enregistrer le stub dans le registry sous le nom "ChatServer"
            Naming.rebind("rmi://localhost/ChatServer", server);
            System.out.println("Serveur RMI prêt sur rmi://localhost/ChatServer (port 1099)");
            System.out.println("Attente des clients...");
        } catch (Exception e) {
            System.err.println("Erreur serveur :");
            e.printStackTrace();
        }
    }
}




