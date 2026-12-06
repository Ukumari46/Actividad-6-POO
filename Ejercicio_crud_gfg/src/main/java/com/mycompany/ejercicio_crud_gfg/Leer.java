
package com.mycompany.ejercicio_crud_gfg;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.NumberFormatException;
import javax.swing.JOptionPane;
import java.util.*;


public class Leer {
    
    public static void Leer() {
        try {
            String nameNumberString;
            String name;
            long number;
            List contactos = new ArrayList();

            
            File file = new File("friendsContact.txt");

            if (!file.exists()) {

                JOptionPane.showMessageDialog(null,"No existe nigún archivo que leer","Archivo", JOptionPane.ERROR_MESSAGE,null);

            }
            
                        RandomAccessFile raf
                = new RandomAccessFile(file, "rw");
            boolean found = false;

            // Traversing the file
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

                // Print the contact data
                
                   contactos.add("Nombre: " + name + "\n" + "Número: " + number + "\n");
                   

            }
            String contactosString = String.join("\n", contactos);
            if (contactosString.isEmpty()) {
                JOptionPane.showMessageDialog(null,"No hay contactos en el archivo","Archivo", JOptionPane.WARNING_MESSAGE,null);
            }
            else {
            JOptionPane.showMessageDialog(null,contactosString,"Archivo", JOptionPane.INFORMATION_MESSAGE,null);
            }
            /*
            String nameNumberString;
            String name;
            long number;
            int index;

            // Using file pointer creating the file.
            File file = new File("friendsContact.txt");

            if (!file.exists()) {

                // Create a new file if not exists.
                file.createNewFile();
            }

            // Opening file in reading and write mode.

            RandomAccessFile raf
                = new RandomAccessFile(file, "rw");
            boolean found = false;

            // Traversing the file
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

                // Print the contact data
                System.out.println(
                    "Friend Name: " + name + "\n"
                    + "Contact Number: " + number + "\n");
            }

                 */
        }
        catch (IOException ioe)
            {

                System.out.println(ioe);
            }
            catch (NumberFormatException nef)
            {

                System.out.println(nef);
            }   
            

    }
    }

