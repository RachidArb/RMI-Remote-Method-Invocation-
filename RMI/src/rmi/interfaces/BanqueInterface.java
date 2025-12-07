package rmi.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface BanqueInterface extends Remote {
	// crée un compte et retourne l'objet compte distant
	CompteInterface creerCompte(String numero, float soldeInitial) throws RemoteException;

	// récupérer un compte existant (null si non trouvé)
	CompteInterface getCompte(String numero) throws RemoteException;

	// liste des numéros de comptes (utile pour debug)
	List<String> listerNumeros() throws RemoteException;
}
