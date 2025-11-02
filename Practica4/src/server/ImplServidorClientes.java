package server;

import gestorReservas.DiaSemana;
import gestorReservas.GestorReservas;
import common.IntServidorClientes;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class ImplServidorClientes extends UnicastRemoteObject implements IntServidorClientes {
	final private GestorReservas gestor;
	
	public ImplServidorClientes() throws RemoteException {
		super();
		this.gestor = new GestorReservas();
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
		// TODO Auto-generated method stub
		return gestor.cancelaReserva(codUsuario, codReserva);
	}
}
