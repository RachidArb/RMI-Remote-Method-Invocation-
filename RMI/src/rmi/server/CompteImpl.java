package rmi.server;

import rmi.interfaces.CompteInterface;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CompteImpl extends UnicastRemoteObject implements CompteInterface {

    private final String numero;
    private float solde;
    private float decouvert;

    protected CompteImpl(String numero, float soldeInitial) throws RemoteException {
        super(); // exporte l'objet distant
        this.numero = numero;
        this.solde = soldeInitial;
        this.decouvert = 0.0f;
    }

    @Override
    public synchronized float getSolde() throws RemoteException {
        return solde;
    }

    @Override
    public synchronized void verser(float mt) throws RemoteException {
        if (mt <= 0) throw new IllegalArgumentException("Montant positif requis");
        solde += mt;
    }

    @Override
    public synchronized void retirer(float mt) throws RemoteException {
        if (mt <= 0) throw new IllegalArgumentException("Montant positif requis");
        if (solde - mt < -decouvert) throw new IllegalArgumentException("Découvert dépassé");
        solde -= mt;
    }

    @Override
    public synchronized void setDecouvert(float mt) throws RemoteException {
        if (mt < 0) throw new IllegalArgumentException("Découvert doit être >= 0");
        this.decouvert = mt;
    }

    @Override
    public synchronized float getDecouvert() throws RemoteException {
        return decouvert;
    }

    @Override
    public String getNumero() throws RemoteException {
        return numero;
    }
}
