package Sonora;

public class Administrador extends Usuario {

    public Administrador(String nombre, String correo, String password) {
        super(nombre, correo, password);
    }

    public int getTipo() {
        return ADMIN;
    }

    public void mostrarMenu(Sonora sonora) {
        int op = 0;
        while (op != 5) {
            System.out.println("\nBienvenido al apartado de administrador");
            System.out.println("Que quieres hacer hoy?");
            System.out.println("1.Ver registros");
            System.out.println("2.Eliminar registros");
            System.out.println("3.Configuracion");
            System.out.println("4.Registrar nuevo administrador");
            System.out.println("5.Cerrar sesion");
            op = Entrada.leerEntero("Opcion: ");

            switch (op) {
                case 1:
                    verRegistros(sonora);
                    break;
                case 2:
                    eliminarUsuario(sonora);
                    break;
                case 3:
                    menuConfiguracion(sonora);
                    break;
                case 4:
                    sonora.crearUsuario(ADMIN);
                    break;
                case 5:
                    System.out.println("Sesion cerrada");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    // ---------- Registros ----------
    private void listarUsuarios(Sonora sonora) {
        System.out.println("\nLista de usuarios:");
        for (int i = 0; i < sonora.getTotalUsuarios(); i++) {
            Usuario u = sonora.getUsuario(i);
            System.out.println((i + 1) + ". " + u.getNombre() + " | " + u.getCorreo() + " | " + u.getNombreTipo());
        }
    }

    private void verRegistros(Sonora sonora) {
        System.out.println("\nTotal de usuarios registrados: " + sonora.getTotalUsuarios());
        System.out.println("Administradores: " + sonora.contarPorTipo(ADMIN));
        System.out.println("Productores: " + sonora.contarPorTipo(PRODUCTOR));
        System.out.println("Profesores: " + sonora.contarPorTipo(PROFESOR));
        System.out.println("Alumnos: " + sonora.contarPorTipo(ALUMNO));
        listarUsuarios(sonora);
    }

    private void eliminarUsuario(Sonora sonora) {
        listarUsuarios(sonora);
        int num = Entrada.leerEntero("Numero del usuario a eliminar (0 para cancelar): ");

        if (num == 0) {
            System.out.println("Cancelado");
        } else if (num == 1) {
            System.out.println("No se puede eliminar al administrador principal");
        } else if (num < 1 || num > sonora.getTotalUsuarios()) {
            System.out.println("Numero no valido");
        } else if (sonora.getUsuario(num - 1) == this) {
            System.out.println("No puedes eliminar tu propia cuenta mientras estas en sesion");
        } else {
            sonora.eliminarUsuario(num - 1);
            System.out.println("Usuario eliminado");
        }
    }

    // ---------- Configuracion ----------
    private void menuConfiguracion(Sonora sonora) {
        int op = 0;
        while (op != 5) {
            System.out.println("\nConfiguracion:");
            System.out.println("1.Estadisticas de uso de la App");
            System.out.println("2.Niveles de Alumnos");
            System.out.println("3.Horario de Profesores");
            System.out.println("4.Productores musicales");
            System.out.println("5.Volver");
            op = Entrada.leerEntero("Opcion: ");

            switch (op) {
                case 1:
                    estadisticasApp(sonora);
                    break;
                case 2:
                    nivelesAlumnos(sonora);
                    break;
                case 3:
                    horarioProfesores(sonora);
                    break;
                case 4:
                    productoresMusicales(sonora);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    private void estadisticasApp(Sonora sonora) {
        System.out.println("\n****Estadisticas de uso de la App****");
        System.out.println("Total de usuarios: " + sonora.getTotalUsuarios());
        System.out.println("Administradores: " + sonora.contarPorTipo(ADMIN));
        System.out.println("Profesores: " + sonora.contarPorTipo(PROFESOR));
        System.out.println("Alumnos: " + sonora.contarPorTipo(ALUMNO));
        System.out.println("Productores musicales: " + sonora.contarPorTipo(PRODUCTOR));
        System.out.println("Cupo disponible: " + (Sonora.MAX_USUARIOS - sonora.getTotalUsuarios()));
    }

    private void nivelesAlumnos(Sonora sonora) {
        System.out.println("\n****Niveles de Alumnos****");
        System.out.println("El nivel va de 0 (mas bajo) a 100 (mas alto)");
        int suma = 0;
        int cuenta = 0;
        for (int i = 0; i < sonora.getTotalUsuarios(); i++) {
            Usuario u = sonora.getUsuario(i);
            if (u.getTipo() == ALUMNO) {
                Alumno a = (Alumno) u;
                System.out.println(a.getNombre() + " | progreso: " + a.getProgreso() + "% | tareas: "
                        + a.getTotalTareas() + " | clases agendadas: " + a.getTotalClases());
                suma += a.getProgreso();
                cuenta++;
            }
        }
        if (cuenta == 0) {
            System.out.println("No hay alumnos registrados");
        } else {
            System.out.println("Promedio general: " + (suma / cuenta) + "%");
        }
    }

    private void horarioProfesores(Sonora sonora) {
        System.out.println("\n****Horario de Profesores****");
        int cuenta = 0;
        for (int i = 0; i < sonora.getTotalUsuarios(); i++) {
            Usuario u = sonora.getUsuario(i);
            if (u.getTipo() == PROFESOR) {
                Profesor p = (Profesor) u;
                cuenta++;
                System.out.println(p.getNombre() + " | horas por semana: " + p.getHorasSemana() + " hr");
                for (int k = 0; k < p.getDiasClase().getTotal(); k++) {
                    System.out.println("   - " + p.getDiasClase().get(k));
                }
            }
        }
        if (cuenta == 0) {
            System.out.println("No hay profesores registrados");
        }
    }

    private void productoresMusicales(Sonora sonora) {
        System.out.println("\n****Productores Musicales****");
        int cuenta = 0;
        int conRegistro = 0;
        for (int i = 0; i < sonora.getTotalUsuarios(); i++) {
            Usuario u = sonora.getUsuario(i);
            if (u.getTipo() == PRODUCTOR) {
                ProductorMusical p = (ProductorMusical) u;
                cuenta++;
                System.out.println(p.getNombre() + " | canciones: " + p.getMusica().getTotal()
                        + " | registradas: " + p.getRegistros().getTotal());
                for (int k = 0; k < p.getMusica().getTotal(); k++) {
                    System.out.println("   - " + p.getMusica().get(k));
                }
                if (p.getRegistros().getTotal() > 0) {
                    conRegistro++;
                }
            }
        }
        if (cuenta == 0) {
            System.out.println("No hay productores registrados");
            return;
        }
        System.out.println("\nProductores que han registrado su musica: " + conRegistro);
        System.out.println("Productores sin registrar su musica: " + (cuenta - conRegistro));
    }
}
