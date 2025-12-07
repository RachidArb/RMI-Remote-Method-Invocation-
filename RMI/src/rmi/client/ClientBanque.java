package rmi.client;

import rmi.interfaces.BanqueInterface;
import rmi.interfaces.CompteInterface;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

public class ClientBanque {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            BanqueInterface banque = (BanqueInterface) registry.lookup("BanqueService");
            System.out.println("Connecté à BanqueService.");

            // exemple d'utilisation interactive simple
            Scanner sc = new Scanner(System.in);
            System.out.println("Commandes: creer NUM SOLDE | verser NUM MT | retirer NUM MT | solde NUM | lister | exit");
            while (true) {
                System.out.print("> ");
                String line = sc.nextLine();
                if (line == null) continue;
                line = line.trim();
                if (line.equalsIgnoreCase("exit")) break;
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");
                try {
                    switch (parts[0].toLowerCase()) {
                        case "creer":
                            String num = parts[1];
                            float s = Float.parseFloat(parts[2]);
                            CompteInterface c = banque.creerCompte(num, s);
                            System.out.println("Compte créé: " + c.getNumero() + " solde=" + c.getSolde());
                            break;
                        case "verser":
                            banque.getCompte(parts[1]).verser(Float.parseFloat(parts[2]));
                            System.out.println("Versement réalisé.");
                            break;
                        case "retirer":
                            banque.getCompte(parts[1]).retirer(Float.parseFloat(parts[2]));
                            System.out.println("Retrait réalisé.");
                            break;
                        case "solde":
                            System.out.println("Solde: " + banque.getCompte(parts[1]).getSolde());
                            break;
                        case "lister":
                            List<String> nums = banque.listerNumeros();
                            System.out.println("Comptes: " + nums);
                            break;
                        default:
                            System.out.println("Commande inconnue.");
                    }
                } catch (Exception e) {
                    System.out.println("Erreur: " + e.getMessage());
                }
            }

            System.out.println("Client terminé.");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
