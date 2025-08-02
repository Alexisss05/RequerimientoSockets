import java.net.*;
import java.util.*;
import java.io.*;

class Cliente {
	public Cliente() {
		System.out.println("Cliente Corriendo...");

		try {
			Scanner sc=new Scanner(System.in);
			ServerSocket ss=new ServerSocket(8000);
			Socket miSocket=new Socket("localhost",8001);

			Socket miSocket2=ss.accept();
			InputStream is=miSocket2.getInputStream();
			DataInputStream dis=new DataInputStream(is);

			OutputStream os=miSocket.getOutputStream();
			DataOutputStream dos=new DataOutputStream(os);

			String opc="0";

			do{

			System.out.println(dis.readUTF());
			opc=sc.next();		
			dos.writeUTF(opc);

			switch(opc){
			case "1":
			System.out.println(dis.readUTF());
			String cantidad=sc.next();
			dos.writeUTF(cantidad);	
			System.out.println(dis.readUTF());				

			for(int x=0;x<Integer.parseInt(cantidad);x++){
			int num=sc.nextInt();
			dos.writeUTF(String.valueOf(num));	
			}
			System.out.println(dis.readUTF());				
			break;

			case "2":
			System.out.println(dis.readUTF());
			String numSen=sc.next();
			dos.writeUTF(numSen);		
			System.out.println(dis.readUTF());	
			break;

			case "3":
			System.out.println(dis.readUTF());
			String numCos=sc.next();
			dos.writeUTF(numCos);		
			System.out.println(dis.readUTF());										
			break;
			case "4":
			System.out.println(dis.readUTF());
			String numRaiz=sc.next();
			dos.writeUTF(numRaiz);		
			System.out.println(dis.readUTF());											
			break;
			case "5":
			System.out.println(dis.readUTF());
			String numBase=sc.next();
			dos.writeUTF(numBase);
			System.out.println(dis.readUTF());
			String numPot=sc.next();
			dos.writeUTF(numPot);		
			System.out.println(dis.readUTF());										
			break;
			case "6":
			System.out.println("\nSaliendo del programa...");
			System.exit(0);																	
			break;
				}
			}
			while(opc!="6");
			System.out.println(dis.readUTF());
			System.out.println(dis.readUTF());
			System.out.println(dis.readUTF());

			miSocket.close();
			miSocket2.close();
			dis.close();
		}catch(Exception e) {System.err.println("Error de conexión "+e.getMessage());}
	}
	
	public static void main(String[] args) {
		new Cliente();
	}

}