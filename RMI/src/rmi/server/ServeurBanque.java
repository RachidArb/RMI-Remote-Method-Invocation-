package rmi.server;

import rmi.interfaces.BanqueInterface;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurBanque {

    public static void main(String[] args) {
        try {
            // démarrer un registry local sur le port 1099 (si non déjà en cours)
            Registry registry = null;
            try {
                registry = LocateRegistry.createRegistry(1099);
                System.out.println("RMI registry démarré sur le port 1099");
            } catch (Exception e) {
                registry = LocateRegistry.getRegistry(1099);
                System.out.println("RMI registry déjà présent, récupération.");
            }

            // créer et binder le service banque
            BanqueInterface banque = new BanqueImpl();

            // bind sous le nom "BanqueService"
            registry.rebind("BanqueService", banque);
            System.out.println("BanqueService lié dans le registry. Serveur prêt.");

            // Le serveur attend (ne termine pas)
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
