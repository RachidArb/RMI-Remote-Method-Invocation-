package rmi.server;

import rmi.interfaces.BanqueInterface;
import rmi.interfaces.CompteInterface;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class BanqueImpl extends UnicastRemoteObject implements BanqueInterface {

    // mémoire simple des comptes : numéro -> CompteImpl
    private final Map<String, CompteImpl> comptes = new ConcurrentHashMap<>();

    protected BanqueImpl() throws RemoteException {
        super();
    }

    @Override
    public synchronized CompteInterface creerCompte(String numero, float soldeInitial) throws RemoteException {
        if (numero == null || numero.trim().isEmpty()) throw new IllegalArgumentException("numero invalide");
        if (comptes.containsKey(numero)) throw new IllegalArgumentException("Compte existe déjà");
        CompteImpl c = new CompteImpl(numero, soldeInitial);
        comptes.put(numero, c);
        return c;
    }

    @Override
    public CompteInterface getCompte(String numero) throws RemoteException {
        return comptes.get(numero);
    }

    @Override
    public List<String> listerNumeros() throws RemoteException {
        return new ArrayList<>(comptes.keySet());
    }
}
