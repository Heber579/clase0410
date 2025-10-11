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
public class tarea {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        List<Cliente2> listaCliente2 = new ArrayList<>();
        String pregunta;
        Integer codigo,nohabitacion,precio;
        Scanner lector=new Scanner (System.in);
        do {
        System.out.println("Ingrese el codigo");
        codigo=lector.nextInt();
        lector.nextLine();
        System.out.println("Ingrese el numero de habitación");
        nohabitacion=lector.nextInt();
        System.out.println("Ingrese el precio");
        precio=lector.nextInt();
        listaCliente2.add(new Cliente2 (codigo,nohabitacion,precio));
        System.out.println("Desea repetir?");
        pregunta=lector.next();
        }while (pregunta.equals("si"));
        for (Cliente2 cliente2Ver : listaCliente2){
        System.out.println("ID: "+cliente2Ver.getCodigo());
        System.out.println("NO. DE HABITACIÓN: "+cliente2Ver.getNohabitacion());
        System.out.println("PRECIO: "+cliente2Ver.getPrecio());
        }
    }
    
}
