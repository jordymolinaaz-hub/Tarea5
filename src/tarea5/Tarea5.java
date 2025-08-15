
package tarea5;

public class Tarea5 {

    public static void main(String[] args) {
        // Declaración de variables
        
        // Variable entera
        int edad = 20;
        // Variable flotante
        double estatura = 1.65; 
        // Cadena de texto
        String nombre = "Omar Molina"; 
        // Variable booleana
        boolean esEstudiante = true;  

        // Operaciones con variables
        // Suma 5 años a la edad actual
        int nuevaEdad = edad + 5;  
        // Duplica la estatura
        double nuevaEstatura = estatura * 2; 
        // Concatena saludo con el nombre
        String saludo = "Hola " + nombre;  
        // Solo puede ingresar si es mayor de edad Y además es estudiante
        boolean puedeIngresar = edad >= 18 && esEstudiante;  

        // Salida en consola
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Edad dentro de 5 anos: " + nuevaEdad);
        System.out.println("Estatura actual: " + estatura);
        System.out.println("Estatura duplicada: " + nuevaEstatura);
        System.out.println("Saludo: " + saludo);
        System.out.println("Puede ingresar? " + puedeIngresar);
    }
}