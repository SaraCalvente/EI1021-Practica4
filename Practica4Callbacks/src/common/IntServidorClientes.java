package common;

import gestorReservas.DiaSemana;
import java.rmi.Remote;
import java.rmi.RemoteException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public interface IntServidorClientes extends Remote {
	public void guardaDatos() throws RemoteException;
	public JSONArray listaReservasUsuario(String codUsuario) throws RemoteException;
	public JSONArray listaPlazasDisponibles(String actividad) throws RemoteException;
	public JSONObject hazReserva(String codUsuario, String actividad, DiaSemana dia, long hora) throws RemoteException;
	public JSONObject modificaReserva(String codUsuario, long codReserva, DiaSemana nuevoDia, long nuevaHora) throws RemoteException;
	public JSONObject cancelaReserva(String codUsuario, long codReserva) throws RemoteException;
	public boolean registerForCallbacks(IntCallbackCliente callbackClientObject) throws RemoteException;
	public boolean unregisterForCallbacks(IntCallbackCliente callbackClientObject) throws RemoteException;
}
