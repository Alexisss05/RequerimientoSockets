import java.net.*;
import java.util.*;
import java.io.*;

class Servidor{
public Servidor(){
	System.out.println("Servidor Corriendo...");
	System.out.println("Mandando menu...");

	try {
	Scanner sc=new Scanner(System.in);
	ServerSocket ss=new ServerSocket(8001);
	Socket miSocket=ss.accept();

	InputStream is=miSocket.getInputStream();
	DataInputStream dis=new DataInputStream(is);

	Socket miSocket2=new Socket("localhost",8000);
	OutputStream os=miSocket2.getOutputStream();
	DataOutputStream dos=new DataOutputStream(os);

	String menu =
	"\nMENU DE OPERACIONES:"+
	"\n1.-Suma de números"+
	"\n2.-Calcular Seno"+
	"\n3.-Calcular Coseno"+
	"\n4.-Raíz Cuadrada"+
	"\n5.-Elevar número a potencia"+
	"\n6.-Salir"+
	"\n\nIngrese una opción:";

	String opc="0";

	do{
			dos.writeUTF(menu);
			opc = dis.readUTF();	 
			System.out.println("\nSe escogió la opción "+opc);

			switch(opc){
			case "1":
			dos.writeUTF("\nCuántos números quiere sumar?");
			int cantidad = Integer.parseInt(dis.readUTF());	
			int suma = 0;
			dos.writeUTF("\nIngrese los números: ");
			for(int x=0;x<cantidad;x++){
			double num = Integer.parseInt(dis.readUTF());
			suma+=num;
			}

			dos.writeUTF("\nEl resultado de la suma es: "+suma);

			System.out.println("Pidiendo cantidad de números...");
			System.out.println("Recibiendo números...");
			System.out.println("Sumando números...");
			System.out.println("Devolviendo resultado...");				
			break;

			case "2":
			dos.writeUTF("\nIngrese el número: ");
			double numSen = Integer.parseInt(dis.readUTF());	
			double sen=Math.sin(numSen); 
			dos.writeUTF("\nEl Seno es: "+sen);

			System.out.println("Recibiendo número...");
			System.out.println("Calculando Seno con Math.sin...");
			System.out.println("Devolviendo resultado...");
			break;

			case "3":
			dos.writeUTF("\nIngrese el número: ");
			double numCos = Integer.parseInt(dis.readUTF());	
			double cos=Math.cos(numCos); 
			dos.writeUTF("\nEl Coseno es: "+cos);

			System.out.println("Recibiendo número...");
			System.out.println("Calculando Coseno con Math.cos...");
			System.out.println("Devolviendo resultado...");										
			break;

			case "4":
			dos.writeUTF("\nIngrese el número: ");
			double numRaiz = Integer.parseInt(dis.readUTF());	
			double raiz=Math.sqrt(numRaiz); 
			dos.writeUTF("\nLa raíz es: "+raiz);

			System.out.println("Recibiendo número...");
			System.out.println("Calculando Raíz Cuadrada con Math.sqrt...");
			System.out.println("Devolviendo resultado...");	
			break;

			case "5":
			dos.writeUTF("\nIngrese el número: ");
			double numBase = Integer.parseInt(dis.readUTF());
			dos.writeUTF("\nIngrese la potencia: ");
			double numPot = Integer.parseInt(dis.readUTF());

			double res=Math.pow(numBase,numPot); 
			dos.writeUTF("\nEl resultado es: "+res);

			System.out.println("Recibiendo número...");
			System.out.println("Calculando Potencia con Math.pow...");
			System.out.println("Devolviendo resultado...");									
			break;
			case "6":
			System.out.println("\nSaliendo del programa...");	
			System.exit(0);												
			break;
			}
		
	}
	while(opc!="6");

	miSocket.close();
	dis.close();
	miSocket2.close();
	dos.close();
    ss.close();
	} catch(Exception e) {System.err.println("Error de conexión "+e.getMessage());}
}
public static void main(String[] args) {
	new Servidor();
}
}