package common;

import java.rmi.Remote;
import java.rmi.RemoteException;

import org.json.simple.JSONObject;

public interface IntCallbackCliente extends Remote {
	public void notifyMe(JSONObject notificacion) throws RemoteException;
}
