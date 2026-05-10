import java.util.Scanner;
 
public class estudiantesMain {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.print("¿Cuantos estudiantes? ");
        int cantidadEstudiantes = sc.nextInt();
        sc.nextLine(); 
 
  
        Estudiantes[] grupo = new Estudiantes[cantidadEstudiantes];
 
        for (int i = 0; i < cantidadEstudiantes; i++) {
 
            System.out.println("\n-- Estudiante " + (i + 1) + " --");
 
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            double nota1;
            do {
                System.out.print("Nota parcial 1 (0-100): ");
                nota1 = sc.nextDouble();
                if (nota1 < 0 || nota1 > 100) {
                    System.out.println("Error: la nota debe estar entre 0 y 100.");
                }
            } while (nota1 < 0 || nota1 > 100);
 
            double nota2;
            do {
                System.out.print("Nota parcial 2 (0-100): ");
                nota2 = sc.nextDouble();
                if (nota2 < 0 || nota2 > 100) {
                    System.out.println("Error: la nota debe estar entre 0 y 100.");
                }
            } while (nota2 < 0 || nota2 > 100);
 
            double nota3;
            do {
                System.out.print("Nota parcial 3 (0-100): ");
                nota3 = sc.nextDouble();
                if (nota3 < 0 || nota3 > 100) {
                    System.out.println("Error: la nota debe estar entre 0 y 100.");
                }
            } while (nota3 < 0 || nota3 > 100);
 
            double notaProyecto;
            do {
                System.out.print("Nota proyecto  (0-100): ");
                notaProyecto = sc.nextDouble();
                if (notaProyecto < 0 || notaProyecto > 100) {
                    System.out.println("Error: la nota debe estar entre 0 y 100.");
                }
            } while (notaProyecto < 0 || notaProyecto > 100);
 
            sc.nextLine(); 
            grupo[i] = new Estudiantes(nombre, nota1, nota2, nota3, notaProyecto);
        }
 
        System.out.println("\n======= REPORTE INDIVIDUAL =======");
 
        for (int i = 0; i < cantidadEstudiantes; i++) {
            System.out.println(grupo[i]); 
        }
 
        double notaMasAlta  = grupo[0].calcularNotaFinal();
        double notaMasBaja  = grupo[0].calcularNotaFinal();
        String nombreAlto   = grupo[0].getNombre();
        String nombreBajo   = grupo[0].getNombre();
        double sumaDeNotas  = 0;
        int estudiantesAprobados = 0;
 
        for (int i = 0; i < cantidadEstudiantes; i++) {
 
            double notaFinal = grupo[i].calcularNotaFinal();
 
            sumaDeNotas = sumaDeNotas + notaFinal;
 
            if (notaFinal > notaMasAlta) {
                notaMasAlta = notaFinal;
                nombreAlto  = grupo[i].getNombre();
            }
            if (notaFinal < notaMasBaja) {
                notaMasBaja = notaFinal;
                nombreBajo  = grupo[i].getNombre();
            }
            if (notaFinal >= 70) {
                estudiantesAprobados = estudiantesAprobados + 1;
            }
        }
        sc.close();
    }
}