package Sonora;

public class Profesor extends Usuario {
    private ListaTexto diasClase = new ListaTexto();
    private ListaTexto calendario = new ListaTexto();
    private ListaTexto revisiones = new ListaTexto();
    private int horasSemana = 0;

    public Profesor(String nombre, String correo, String password) {
        super(nombre, correo, password);
    }

    public int getTipo() {
        return PROFESOR;
    }

    public int getHorasSemana() {
        return horasSemana;
    }

    public ListaTexto getDiasClase() {
        return diasClase;
    }

    public void mostrarMenu(Sonora sonora) {
        int op = 0;
        while (op != 5) {
            System.out.println("\nBienvenido al apartado de profesor");
            System.out.println("1.Dias de clase");
            System.out.println("2.Calendario");
            System.out.println("3.Revisiones");
            System.out.println("4.Ver mi informacion");
            System.out.println("5.Cerrar sesion");
            op = Entrada.leerEntero("Opcion: ");

            switch (op) {
                case 1:
                    agregarDiaClase();
                    break;
                case 2:
                    calendario.agregarDesdeTeclado("Evento (ej. 20/11 examen): ", "Evento agregado al calendario!");
                    break;
                case 3:
                    revisiones.agregarDesdeTeclado("Revision (alumno y comentario): ", "Revision guardada!");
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

    private void agregarDiaClase() {
        if (diasClase.estaLlena()) {
            System.out.println("Lista llena");
            return;
        }
        String dia = Entrada.leerTexto("Dia y horario de clase (ej. Lunes 5pm): ");
        int horas = Entrada.leerEntero("Duracion de la clase en horas: ");
        if (horas < 1 || horas > 12) {
            System.out.println("Duracion no valida (1 a 12 horas)");
            return;
        }
        diasClase.agregar(dia + " (" + horas + " hr)");
        horasSemana += horas;
        System.out.println("Dia de clase agregado!");
    }

    private void verInformacion() {
        diasClase.mostrar("Dias de clase:");
        System.out.println("Total de horas por semana: " + horasSemana + " hr");
        calendario.mostrar("Calendario:");
        revisiones.mostrar("Revisiones:");
    }
}
