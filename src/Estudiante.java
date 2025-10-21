import java.io.*;
import  java.util.*;


public class Estudiante {
    private String Id;
    private String Nombre;
    private String Apellidos;
    private int edad;
    private double nota;

   public static void main(String[] args) {
       try {

       // Estructura básica para escribir CSV
       BufferedWriter writer = new BufferedWriter(new FileWriter("estudiantes.csv"));

       // Escribir encabezado
       writer.write("ID;Nombre;Apellidos;Edad;Nota");
       writer.newLine();

       // Escribir datos
       writer.write("1;Juan;García López;20;8.5");
       writer.newLine();
       writer.write("2;María;Rodríguez;19;9.2");
       writer.newLine();
       writer.write("3;Pedro;Martínez;21;7.8");
       writer.newLine();
       writer.write("4;Ana;López;20;8.9");
       writer.newLine();
       writer.write("5;Carlos;Sánchez;22;6.5");
       writer.newLine();

       writer.write(" # Nota Media: 8.18");
       writer.newLine();

       writer.close();
   } catch (IOException e) {
           System.out.println("Ocurrió un error al escribir el archivo CSV: " + e.getMessage());
       }
   }

    public Estudiante(String Id, String Nombre, String Apellidos, int edad, double nota) throws IOException {
        this.Id = Id;
        this.Nombre = Nombre;
        this.Apellidos = Apellidos;
        this.edad = edad;
        this.nota = nota;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        this.Id = id;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }

    public String getApellidos() {
        return Apellidos;
    }

    public void setApellidos(String apellidos) {
        this.Apellidos = apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

}