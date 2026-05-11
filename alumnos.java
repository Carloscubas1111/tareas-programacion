import java.util.Scanner;
public class alumnos {

    public static void main(String[] args ) {
        Scanner sc = new Scanner(System.in);
        
        for (int i = 0; i < 3; i++ ) {
        System.out.println("\nUsuario " + i );
        
        System.out.println("Ingrese el nombre del usuario");
        String nombreUsuario = sc.nextLine();
        

        System.out.println("Ingrese la edad del usuario");
        int edadUsuario = sc.nextInt();
        sc.nextLine();

        double calificacionUsuario;
        do {
            System.out.println("La calificacion es (0-100): ");
            calificacionUsuario = sc.nextDouble();

            if (calificacionUsuario < 0 || calificacionUsuario > 100) {
                System.out.println("Error: La nota debe ser entre 0 y 100");
            } 
        } while (calificacionUsuario < 0 || calificacionUsuario > 100); 
        sc.nextLine();

        String clasificacionEdad;
        if (edadUsuario >= 18) {
            clasificacionEdad = "Mayor de edad";
        } else {
            clasificacionEdad = "Menor de edad";
        }

        String resultado;
        if (calificacionUsuario >= 90) {
            resultado = "Excelente";
        } else if (calificacionUsuario >= 80) {
            resultado = "Muy Bueno";
        } else if (calificacionUsuario >= 70) {
            resultado = "Bueno";
        } else if (calificacionUsuario >= 60) {
            resultado = "Regular";
        } else {
            resultado = "Reprobado";
        }
        
        System.out.println("\nUsuario " + i );
        System.out.println("Nombre: " + nombreUsuario);
        System.out.println("Edad: " + edadUsuario + "(" + clasificacionEdad + ")");
        System.out.println("Calificacion: " + calificacionUsuario + "(" + resultado + ")");

        }

        sc.close();
    }
    
    
}
