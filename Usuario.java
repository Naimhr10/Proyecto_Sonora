package Sonora;

public abstract class Usuario {
    public static final int ADMIN = 1;
    public static final int PRODUCTOR = 2;
    public static final int PROFESOR = 3;
    public static final int ALUMNO = 4;

    private String nombre;
    private String correo;
    private String password;

    public Usuario(String nombre, String correo, String password) {
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean credencialesCorrectas(String correo, String password) {
        return this.correo.equals(correo) && this.password.equals(password);
    }

    /** Cada subclase devuelve su tipo (1 a 4). */
    public abstract int getTipo();

    /** Cada subclase muestra su propio menu. */
    public abstract void mostrarMenu(Sonora sonora);

    public String getNombreTipo() {
        switch (getTipo()) {
            case ADMIN:
                return "Administrador";
            case PRODUCTOR:
                return "Productor";
            case PROFESOR:
                return "Profesor";
            case ALUMNO:
                return "Alumno";
            default:
                return "Desconocido";
        }
    }
}
