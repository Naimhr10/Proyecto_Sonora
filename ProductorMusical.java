package Sonora;

public class ProductorMusical extends Usuario {
    private ListaTexto musica = new ListaTexto();
    private ListaTexto calendario = new ListaTexto();
    private ListaTexto instrumentos = new ListaTexto();
    private ListaTexto registros = new ListaTexto();

    public ProductorMusical(String nombre, String correo, String password) {
        super(nombre, correo, password);
    }

    public int getTipo() {
        return PRODUCTOR;
    }

    public ListaTexto getMusica() {
        return musica;
    }

    public ListaTexto getRegistros() {
        return registros;
    }

    public void mostrarMenu(Sonora sonora) {
        int op = 0;
        while (op != 6) {
            System.out.println("\nBienvenido al apartado de productor musical");
            System.out.println("1.Agregar musica");
            System.out.println("2.Agregar a calendario");
            System.out.println("3.Uso de instrumentos");
            System.out.println("4.Ver mi informacion");
            System.out.println("5.Registrar musica");
            System.out.println("6.Cerrar sesion");
            op = Entrada.leerEntero("Opcion: ");

            switch (op) {
                case 1:
                    musica.agregarDesdeTeclado("Nombre de la cancion/pista: ", "Musica agregada!");
                    break;
                case 2:
                    calendario.agregarDesdeTeclado("Evento (ej. 15/11 grabacion): ", "Evento agregado al calendario!");
                    break;
                case 3:
                    instrumentos.agregarDesdeTeclado("Instrumento utilizado: ", "Uso de instrumento registrado!");
                    break;
                case 4:
                    verInformacion();
                    break;
                case 5:
                    registrarMusicaLegal();
                    break;
                case 6:
                    System.out.println("Sesion cerrada");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    private void verInformacion() {
        musica.mostrar("Musica:");
        calendario.mostrar("Calendario:");
        instrumentos.mostrar("Instrumentos usados:");
        registros.mostrar("Musica registrada:");
    }

    private void registrarMusicaLegal() {
        System.out.println("\n--- Registrar musica ---");
        if (musica.getTotal() == 0) {
            System.out.println("Primero debes agregar musica (opcion 1)");
            return;
        }
        if (registros.estaLlena()) {
            System.out.println("Lista de registros llena");
            return;
        }

        int deseas = Entrada.leerEntero("Deseas registrar tu musica con nuestro sello? 1=si 2=no: ");
        if (deseas != 1) {
            System.out.println("Registro cancelado");
            return;
        }

        musica.mostrar("Tus canciones:");
        int num = Entrada.leerEntero("Numero de la cancion a registrar: ");
        if (num < 1 || num > musica.getTotal()) {
            System.out.println("Numero no valido");
            return;
        }
        String cancion = musica.get(num - 1);

        if (registros.algunoEmpiezaCon(cancion + " |")) {
            System.out.println("Esa cancion ya esta registrada");
            return;
        }

        System.out.println("Gracias por registrar tu musica con nosotros");
        System.out.println("A continuacion se piden los datos legales necesarios");

        int edad = Entrada.leerEntero("1.Edad: ");
        while (edad < 1 || edad > 120) {
            System.out.println("Edad no valida");
            edad = Entrada.leerEntero("1.Edad: ");
        }
        String compositor = Entrada.leerTexto("2.Nombre del compositor: ");
        String cantante = Entrada.leerTexto("3.Nombre del cantante: ");
        String musicos = Entrada.leerTexto("4.Nombre de los musicos: ");
        String creditos = Entrada.leerTexto("5.Creditos de la cancion: ");

        registros.agregar(cancion + " | Edad: " + edad + " | Compositor: " + compositor
                + " | Cantante: " + cantante + " | Musicos: " + musicos + " | Creditos: " + creditos);
        System.out.println("Cancion registrada!");
    }
}
