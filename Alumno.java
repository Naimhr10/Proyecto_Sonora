package Sonora;

public class Alumno extends Usuario {
    private ListaTexto tareas = new ListaTexto();
    private ListaTexto clases = new ListaTexto();
    private int progreso = 0;

    public Alumno(String nombre, String correo, String password) {
        super(nombre, correo, password);
    }

    public int getTipo() {
        return ALUMNO;
    }

    public int getProgreso() {
        return progreso;
    }

    public int getTotalTareas() {
        return tareas.getTotal();
    }

    public int getTotalClases() {
        return clases.getTotal();
    }

    public void mostrarMenu(Sonora sonora) {
        int op = 0;
        while (op != 5) {
            System.out.println("\nBienvenido al apartado de alumno");
            System.out.println("1.Tareas");
            System.out.println("2.Agendar clase");
            System.out.println("3.Progreso");
            System.out.println("4.Ver mi informacion");
            System.out.println("5.Cerrar sesion");
            op = Entrada.leerEntero("Opcion: ");

            switch (op) {
                case 1:
                    tareas.agregarDesdeTeclado("Descripcion de la tarea: ", "Tarea agregada!");
                    break;
                case 2:
                    clases.agregarDesdeTeclado("Fecha y hora de la clase (ej. 18/11 4pm): ", "Clase agendada!");
                    break;
                case 3:
                    actualizarProgreso();
                    break;
                case 4:
                    verInformacion();
                    break;
                case 5:
                    System.out.println("Sesion cerrada");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    private void actualizarProgreso() {
        System.out.println("Tu progreso actual: " + progreso + "%");
        int nuevo = Entrada.leerEntero("Nuevo porcentaje (0-100, -1 para no cambiar): ");
        if (nuevo >= 0 && nuevo <= 100) {
            progreso = nuevo;
            System.out.println("Progreso actualizado: " + progreso + "%");
        } else if (nuevo != -1) {
            System.out.println("Porcentaje no valido");
        }
    }

    private void verInformacion() {
        tareas.mostrar("Tareas:");
        clases.mostrar("Clases agendadas:");
        System.out.println("\nProgreso: " + progreso + "%");
    }
}
