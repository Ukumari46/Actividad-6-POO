/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio_crud_gfg;


import javax.swing.*; 
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.NumberFormatException;


public class Crear {
    public static void Crear(String nombre, String número) {
    /*    String[] data = new String[2]; 
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el nombre del contacto");
        data[0] = entrada.nextLine();
        System.out.println("Ingrese el número del contacto");
        data[1] = entrada.nextLine();
        */
        
        if (número.isEmpty()) {
                JOptionPane.showMessageDialog(null,"Ingrese el número del contacto","Archivo", JOptionPane.WARNING_MESSAGE,null);
            }
    
        try {
         
            String newName = nombre;


            long newNumber = Long.parseLong(número);

            String nameNumberString;
            String name;
            long number;

            
            
            
            File file = new File("friendsContact.txt");
                  RandomAccessFile raf = new RandomAccessFile(file, "rw");
            boolean found = false;

            // Checking whether the name
            // of contact already exists.
            // getFilePointer() give the current offset
            // value from start of the file.
            while (raf.getFilePointer() < raf.length()) {

                // reading line from the file.
                nameNumberString = raf.readLine();

                // splitting the string to get name and
                // number
                String[] lineSplit
                    = nameNumberString.split("!");

                // separating name and number.
                name = lineSplit[0];
                number = Long.parseLong(lineSplit[1]);

                // if condition to find existence of record.
                if (name.equals(newName)) {
                    found = true;
                    break;
                }
            }
            
            
            if (found == false) {

                // Enter the if block when a record
                // is not already present in the file.
                nameNumberString
                    = newName + "!"
                      + String.valueOf(newNumber);

                // writeBytes function to write a string
                // as a sequence of bytes.
                raf.writeBytes(nameNumberString);

                // To insert the next record in new line.
                raf.writeBytes(System.lineSeparator());

                // Print the message
                System.out.println(" Friend added. ");
                JOptionPane.showMessageDialog(null,"Contacto agregado","Archivo", JOptionPane.INFORMATION_MESSAGE,null);
                

                // Closing the resources.
                raf.close();
            }
            // The contact to be updated
            // could not be found
            else {

                // Closing the resources.
                raf.close();

                // Print the message
                JOptionPane.showMessageDialog(null,"El contacto ya existe. Utilice el botón actualizar","Archivo", JOptionPane.ERROR_MESSAGE,null);
                System.out.println("El contacto "+ newName + " ya existe");
            }
        }

        catch (IOException ioe) {

            System.out.println(ioe);
        }
        catch (NumberFormatException nef) {

            System.out.println(nef);
        } 
   }
}
