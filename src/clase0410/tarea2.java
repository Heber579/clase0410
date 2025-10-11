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
public class tarea2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        List<Cliente3> listaCliente3 = new ArrayList<>();
        String marca,modelo,pregunta;
        Integer codigo,precio;
        Scanner lector=new Scanner (System.in);
        do {
        System.out.println("Ingrese el codigo");
        codigo=lector.nextInt();
        lector.nextLine();
        System.out.println("Ingrese la marca");
        marca=lector.nextLine();
        System.out.println("Ingrese el modelo");
        modelo=lector.nextLine();
        System.out.println("Ingrese el precio");
        precio=lector.nextInt();
        listaCliente3.add(new Cliente3 (codigo,marca,modelo,precio));
        System.out.println("Desea repetir?");
        pregunta=lector.next();
        }while (pregunta.equals("si"));
        for (Cliente3 cliente3Ver : listaCliente3){
        System.out.println("ID: "+cliente3Ver.getCodigo());
        System.out.println("MARCA: "+cliente3Ver.getMarca());
        System.out.println("MODELO: "+cliente3Ver.getModelo());
        System.out.println("PRECIO: "+cliente3Ver.getPrecio());
        }
    }
    
}
