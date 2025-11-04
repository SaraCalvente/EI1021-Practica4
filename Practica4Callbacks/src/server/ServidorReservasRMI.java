package server;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class ServidorReservasRMI {
	public static void main(String[] args) {
		try {
			System.out.println("By default, the RMIregistry port number is 1099.");
	        final int RMIPortNum = 1099;
	        arrancarRegistro(RMIPortNum);

	        ImplServidorClientes exportedObj = new ImplServidorClientes(); // Instanciar y Exportar objeto remoto
	        String url = "rmi://localhost:1099/reservas";
		   	
	        Naming.rebind(url, exportedObj); // Registrar objeto remoto
	            
	        System.out.println("Remote object server working ...");
		} catch (Exception e) {e.printStackTrace();}
	}
		  
	private static void arrancarRegistro(int RMIPortNum) throws RemoteException {
		try {
			Registry registro = LocateRegistry.getRegistry(RMIPortNum);
		    registro.list();
		} catch (RemoteException e) {
			System.out.println("El registro no se pudo localizar en el puerto indicado");
		   	LocateRegistry.createRegistry(RMIPortNum);
		   	System.out.println("Registro recién creado en el puerto indicado");
		}
	}
}
