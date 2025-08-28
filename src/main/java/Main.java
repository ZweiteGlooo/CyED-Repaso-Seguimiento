import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main{

    static Scanner reader;
    Set<String> estudiantesApo = new TreeSet<String>();;
    Set<String> estudiantesCyED = new TreeSet<String>();;

    public static void main(String[] args){
        reader = new Scanner(System.in);
        new Main().menu();
    }

    public void menu(){
        int option;
        while(true) {
            System.out.println("Bienvenid@");
            System.out.println("1. Registrar cursos");
            System.out.println("2. Lista de todos los estudiantes");
            System.out.println("3. Lista de estudiantes que están en ambos cursos");
            System.out.println("4. Lista de estudiantes que solo cursan en CyED");
            System.out.println("5. Lista de estudiantes que solo cursan en APO");
            System.out.println("0. Salir");
            System.out.print("> ");
            option = reader.nextInt();

            switch (option) {
                case 1:
                    addToCourses();
                    break;

                case 2:
                    System.out.println("Todos los estudiantes: \n" + getAllStudents());
                    break;

                case 3:
                    System.out.println("Estudiantes que cursan en ambos cursos: \n" + getStudentsFromBothCourses());
                    break;

                case 4:
                    System.out.println("Estudiantes que solamente cursan en CyED: \n" + getEstudiantesOnlyCyED());
                    break;

                case 5:
                    System.out.println("Estudiantes que solamente cursan en APO: \n" + getEstudiantesOnlyApo());
                    break;

                case 0:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Opción inválida intenta de nuevo");
            }
        }
    }

    public void addToCourses(){
        System.out.println("Ingrese la cantidad de estudiantes para el curso de APO");
        System.out.print("> ");
        int cantidadApo = reader.nextInt();
        reader.nextLine();

        for(int i = 0; i < cantidadApo; i++){
            System.out.println("Ingrese el nombre del estudiante (" + (i+1) + ")");
            System.out.print("> ");
            String estudiante = reader.nextLine();
            estudiantesApo.add(estudiante);
        }

        System.out.println("Ingrese la cantidad de estudiantes para el curso de CyED");
        System.out.print("> ");
        int cantidadCyED = reader.nextInt();
        reader.nextLine();

        for(int j = 0; j < cantidadCyED; j++){
            System.out.println("Ingrese el nombre del estudiante (" + (j+1) + ")");
            System.out.print("> ");
            String estudiante = reader.nextLine();
            estudiantesCyED.add(estudiante);
        }
    }

    public Set<String> getAllStudents(){
        Set<String> union =  new TreeSet<String>(estudiantesApo);
        union.addAll(estudiantesCyED);

        return union;
    }

    public Set<String> getStudentsFromBothCourses(){
        Set<String> intersection =  new TreeSet<String>(estudiantesApo);
        intersection.retainAll(estudiantesCyED);

        return intersection;
    }

    public Set<String> getEstudiantesOnlyCyED() {
        Set<String> onlyCyED =  new TreeSet<String>(estudiantesCyED);
        onlyCyED.removeAll(estudiantesApo);

        return onlyCyED;
    }

    public Set<String> getEstudiantesOnlyApo() {
        Set<String> onlyApo =  new TreeSet<String>(estudiantesApo);
        onlyApo.removeAll(estudiantesCyED);

        return onlyApo;
    }
}