/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase0410;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author juanh
 */
public class Clase0410 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
//        Cliente cliente=new Cliente(1,"Jorge",96);
//        Cliente cliente2=new Cliente(2,"Daniel",30);

//comentarizar = ctrl iz + shift iz + c        
//        System.out.println("1."+cliente.getCodigo());
//        System.out.println("2."+cliente.getNombre());
//        System.out.println("3."+cliente.getEdad());
//        System.out.println("+++++++++++++++++++++++");
//        System.out.println("1."+cliente2.getCodigo());
//        System.out.println("2."+cliente2.getNombre());
//        System.out.println("3."+cliente2.getEdad());
//        List<Cliente> listaCliente = new ArrayList<>();
//        
//        listaCliente.add(new Cliente (1,"Maria",33));
//        listaCliente.add(new Cliente (2,"Maria",54));
//        listaCliente.add(new Cliente (3,"Maria",44));
//        
//        for (Cliente clienteVer : listaCliente){
//              System.out.println("ID: "+clienteVer.getCodigo());
//              System.out.println("NOMBRE: "+clienteVer.getNombre());
//              System.out.println("EDAD: "+clienteVer.getEdad());
//          }
List<Cliente> listaCliente = new ArrayList<>();
    String nombre,pregunta;
    Integer codigo,edad;
    Scanner lector=new Scanner (System.in);
    do {
        System.out.println("Ingrese codigo");
        codigo=lector.nextInt();
        lector.nextLine();
        System.out.println("Ingrese nombre");
        nombre=lector.nextLine();
        System.out.println("Ingrese edad");
        edad=lector.nextInt();
        listaCliente.add(new Cliente (codigo,nombre,edad));
        System.out.println("Desea repetir?");
        pregunta=lector.next();
    }while (pregunta.equals("si"));
    for (Cliente clienteVer : listaCliente){
        System.out.println("ID: "+clienteVer.getCodigo());
        System.out.println("NOMBRE: "+clienteVer.getNombre());
        System.out.println("EDAD: "+clienteVer.getEdad());
    }
 }   
}
