import dao.*;
import modelos.Usuario;
import modelos.Nota; // Aunque no se use directo en Main, el PDF lo pide
import java.util.Scanner;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        UsuarioDAO usuarios = new UsuarioDAO();

        while (true) {
            System.out.println("\n--- INSTITUTO ---");
            System.out.println("1. Iniciar sesion | 2. Salir");
            String opcion = teclado.nextLine();

            if (opcion.equals("2")) {
                break;
            }
            if (!opcion.equals("1")) {
                continue;
            }

            System.out.print("Usuario: ");
            String nombre = teclado.nextLine();
            System.out.print("Contrasena: ");
            String clave = teclado.nextLine();

            try {
                Usuario actual = usuarios.login(nombre, clave);
                if (actual == null) {
                    System.out.println("Credenciales incorrectas");
                } else if (actual.getPerfil().equals("ESTUDIANTE")) {
                    menuEstudiante(teclado, actual);
                } else if (actual.getPerfil().equals("PROFESOR")) {
                    menuProfesor(teclado, actual); // OJO: Falta implementar este método
                }
            } catch (SQLException e) {
                System.out.println("Error de base de datos: " + e.getMessage());
            }
        }
        teclado.close();
    }

    public static void menuEstudiante(Scanner t, Usuario u) {
        NotaDAO notas = new NotaDAO();
        while (true) {
            System.out.println("\nESTUDIANTE: " + u.getUsuario());
            System.out.println("1. Mis notas | 2. Cerrar sesión");
            String op = t.nextLine();

            if (op.equals("2")) {
                return;
            }
            try {
                if (op.equals("1")) {
                    notas.consultarMisNotas(u);
                } else {
                    System.out.println("Opcion incorrecta");
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // ⚠️ IMPORTANTE: El PDF se salta la creación de este método en el texto,
    // pero lo necesitas para que el profesor pueda hacer cosas.
    public static void menuProfesor(Scanner t, Usuario u) {
        NotaDAO notas = new NotaDAO();
        while (true) {
            System.out.println("\nPROFESOR: " + u.getUsuario());
            System.out.println("1. Registrar nota");
            System.out.println("2. Ver todas las notas");
            System.out.println("3. Cerrar sesión");
            String op = t.nextLine();

            if (op.equals("3")) { return; }

            try {
                if (op.equals("1")) {
                    // Aquí debes pedir los datos para crear una Nota
                    System.out.print("ID Estudiante: ");
                    int estId = Integer.parseInt(t.nextLine()); // Cuidado con entradas no numéricas
                    System.out.print("ID Asignatura: ");
                    int asigId = Integer.parseInt(t.nextLine());
                    System.out.print("Calificación (0-10): ");
                    double cal = Double.parseDouble(t.nextLine());

                    Nota nuevaNota = new Nota(estId, asigId, cal);
                    notas.insertarNota(nuevaNota, u);

                } else if (op.equals("2")) {
                    notas.consultarTodasNotas(u);
                } else {
                    System.out.println("Opcion incorrecta");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese solo números.");
            } catch (SQLException e) {
                System.out.println("Error DB: " + e.getMessage());
            }
        }
    }
}