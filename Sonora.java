package Sonora;

/**
 * Clase principal del sistema: guarda los usuarios, el inicio de sesion y el registro.
 */
public class Sonora {
    public static final int MAX_USUARIOS = 50;

    private Usuario[] usuarios = new Usuario[MAX_USUARIOS];
    private int totalUsuarios = 0;

    public Sonora() {
        // Administrador por defecto
        usuarios[0] = new Administrador("Admin", "admin@sonora.com", "1234");
        totalUsuarios = 1;
    }

    // ---------- Acceso a los usuarios ----------
    public int getTotalUsuarios() {
        return totalUsuarios;
    }

    public Usuario getUsuario(int indice) {
        return usuarios[indice];
    }

    public int contarPorTipo(int tipo) {
        int cuenta = 0;
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i].getTipo() == tipo) {
                cuenta++;
            }
        }
        return cuenta;
    }

    public void eliminarUsuario(int indice) {
        for (int i = indice; i < totalUsuarios - 1; i++) {
            usuarios[i] = usuarios[i + 1];
        }
        totalUsuarios--;
        usuarios[totalUsuarios] = null;
    }

    private boolean existeCorreo(String correo) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i].getCorreo().equals(correo)) {
                return true;
            }
        }
        return false;
    }

    private boolean correoValido(String correo) {
        return correo.contains("@") && correo.contains(".") && !correo.contains(" ");
    }

    // ---------- Menu principal ----------
    public void iniciar() {
        int opcion = 0;
        while (opcion != 3) {
            System.out.println("\n****Bienvenido a Sonora****");
            System.out.println("1.Iniciar sesion");
            System.out.println("2.Registrar usuario nuevo");
            System.out.println("3.Salir");
            opcion = Entrada.leerEntero("Opcion: ");

            switch (opcion) {
                case 1:
                    iniciarSesion();
                    break;
                case 2:
                    registrarUsuario();
                    break;
                case 3:
                    System.out.println("Hasta pronto!");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    // ---------- Inicio de sesion ----------
    private void iniciarSesion() {
        System.out.println("\nSelecciona el tipo de usuario: ");
        System.out.println("1.Administrador");
        System.out.println("2.Productor musical");
        System.out.println("3.Profesor");
        System.out.println("4.Alumno");
        int tipo = Entrada.leerEntero("Tipo: ");

        String correo = Entrada.leerLinea("Ingresa tu correo: ").trim().toLowerCase();
        String password = Entrada.leerLinea("Ingresa tu contrasena: ");

        Usuario encontrado = null;
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i].getTipo() == tipo && usuarios[i].credencialesCorrectas(correo, password)) {
                encontrado = usuarios[i];
            }
        }

        if (encontrado == null) {
            System.out.println("Correo, contrasena o tipo de usuario incorrectos");
            return;
        }

        System.out.println("Hola, " + encontrado.getNombre() + "!");
        encontrado.mostrarMenu(this);
    }

    // ---------- Registro ----------
    private void registrarUsuario() {
        System.out.println("\n--- Registro de usuario nuevo ---");
        System.out.println("Selecciona el tipo de usuario: ");
        System.out.println("2.Productor musical");
        System.out.println("3.Profesor");
        System.out.println("4.Alumno");
        int tipo = Entrada.leerEntero("Tipo: ");

        // Los administradores solo los puede crear otro administrador
        if (tipo < Usuario.PRODUCTOR || tipo > Usuario.ALUMNO) {
            System.out.println("Tipo de usuario no valido");
            return;
        }
        crearUsuario(tipo);
    }

    /** Pide los datos y crea un usuario del tipo indicado. */
    public void crearUsuario(int tipo) {
        if (totalUsuarios == MAX_USUARIOS) {
            System.out.println("Ya no se pueden registrar mas usuarios");
            return;
        }

        String nombre = Entrada.leerTexto("Nombre: ");
        String correo = Entrada.leerLinea("Correo: ").trim().toLowerCase();

        if (!correoValido(correo)) {
            System.out.println("Correo no valido");
            return;
        }
        if (existeCorreo(correo)) {
            System.out.println("Ese correo ya esta registrado");
            return;
        }

        String password = Entrada.leerLinea("Contrasena (minimo 4 caracteres): ");
        if (password.length() < 4) {
            System.out.println("Contrasena no valida");
            return;
        }

        Usuario nuevo;
        switch (tipo) {
            case Usuario.ADMIN:
                nuevo = new Administrador(nombre, correo, password);
                break;
            case Usuario.PRODUCTOR:
                nuevo = new ProductorMusical(nombre, correo, password);
                break;
            case Usuario.PROFESOR:
                nuevo = new Profesor(nombre, correo, password);
                break;
            default:
                nuevo = new Alumno(nombre, correo, password);
        }

        usuarios[totalUsuarios] = nuevo;
        totalUsuarios++;
        System.out.println("Usuario registrado correctamente!");
    }
}
