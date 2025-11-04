package server;

import gestorReservas.DiaSemana;
import gestorReservas.GestorReservas;
import common.IntCallbackCliente;
import common.IntServidorClientes;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class ImplServidorClientes extends UnicastRemoteObject implements IntServidorClientes {
	final private GestorReservas gestor;
	private final Vector<IntCallbackCliente> clientList = new Vector<>();

	
    private HashMap<String, Vector<IntCallbackCliente>> callbacksClientes;
	
	public ImplServidorClientes() throws RemoteException {
		super();
		this.gestor = new GestorReservas();
		// Inicializamos el diccionario
        this.callbacksClientes = new HashMap<>();
	}

	@Override
	public void guardaDatos() throws RemoteException {
		// TODO Auto-generated method stub
		gestor.guardaDatos();
	}
	
	@Override
	public JSONArray listaReservasUsuario(String codUsuario) throws RemoteException {
		// TODO Auto-generated method stub
		return gestor.listaReservasUsuario(codUsuario);
	}

	@Override
	public JSONArray listaPlazasDisponibles(String actividad) throws RemoteException {
		// TODO Auto-generated method stub
		return gestor.listaPlazasDisponibles(actividad);
	}

	@Override
	public JSONObject hazReserva(String codUsuario, String actividad, DiaSemana dia, long hora) throws RemoteException {
		// TODO Auto-generated method stub
		return gestor.hazReserva(codUsuario, actividad, dia, hora);
	}

	@Override
	public JSONObject modificaReserva(String codUsuario, long codReserva, DiaSemana nuevoDia, long nuevaHora)
			throws RemoteException {
		// TODO Auto-generated method stub
		return gestor.modificaReserva(codUsuario, codReserva, nuevoDia, nuevaHora);
	}

	
	@Override
	public JSONObject cancelaReserva(String codUsuario, long codReserva) throws RemoteException {
	    JSONObject reservaCancelada = gestor.cancelaReserva(codUsuario, codReserva);
	    if (reservaCancelada.isEmpty()) return reservaCancelada;

	    boolean notificar = reservaCancelada.get("notificar") != null && (boolean) reservaCancelada.get("notificar");
	    if (notificar) {
	        notifyClients(reservaCancelada);
	    }

	    // Quitamos el campo extra antes de devolverlo al cliente
	    reservaCancelada.remove("notificar");
	    return reservaCancelada;
	}

	/*
	 * @Override public boolean registerForCallbacks(IntCallbackCliente
	 * callbackClientObject) throws RemoteException { // TODO Auto-generated method
	 * stub return false; }
	 * 
	 * @Override public boolean unregisterForCallbacks(IntCallbackCliente
	 * callbackClientObject) throws RemoteException { // TODO Auto-generated method
	 * stub return false; }
	 */
	
	@Override
	public synchronized boolean registerForCallbacks(IntCallbackCliente callbackClientObject) throws RemoteException {
	    if (!clientList.contains(callbackClientObject)) {
	        clientList.add(callbackClientObject);
	        System.out.println("Registered new client for callbacks.");
	        return true;
	    } else {
	        System.out.println("register: client already registered.");
	        return false;
	    }
	}

	@Override
	public synchronized boolean unregisterForCallbacks(IntCallbackCliente callbackClientObject) throws RemoteException {
	    if (clientList.remove(callbackClientObject)) {
	        System.out.println("Unregistered client from callbacks.");
	        return true;
	    } else {
	        System.out.println("unregister: client wasn't registered.");
	        return false;
	    }
	}
	public void notifyClients(JSONObject reservaCancelada) throws RemoteException {
	    if (reservaCancelada == null) return;

	    // Extraemos los datos de la reserva cancelada
	    String actividad = (String) reservaCancelada.get("actividad");
	    String dia = (String) reservaCancelada.get("dia");
	    long hora = (long) reservaCancelada.get("hora");

	    // Creamos un objeto JSON de notificación
	    Map<String, Object> dataNotif = new HashMap<>();
	    dataNotif.put("actividad", actividad);
	    dataNotif.put("dia", dia);
	    dataNotif.put("hora", hora);

	    JSONObject jsonNotif = new JSONObject(dataNotif);

	    // Iteramos sobre todos los clientes registrados
	    Iterator<IntCallbackCliente> it = clientList.iterator();
	    while (it.hasNext()) {
	        IntCallbackCliente cliente = it.next();
	        try {
	            cliente.notifyMe(jsonNotif);
	            System.out.println("Notificación enviada a un cliente registrado.");
	        } catch (RemoteException e) {
	            System.out.println("Cliente no disponible, se elimina de la lista de callbacks.");
	            it.remove(); // eliminar cliente no disponible
	        }
	    }
	}
	

}
