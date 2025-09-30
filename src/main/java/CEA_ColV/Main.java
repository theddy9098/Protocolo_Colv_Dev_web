package CEA_ColV;

import CEA_ColV.Application.UsesCases.ActualizarUsuario;
import CEA_ColV.Application.UsesCases.BuscarUsuario;
import CEA_ColV.Application.UsesCases.CrearUsuario;
import CEA_ColV.Application.UsesCases.ElimarUsuario;
import CEA_ColV.Domain.Entities.Usuario;
import CEA_ColV.Infrastructure.ConfigBD.ConexionBD;
import CEA_ColV.Infrastructure.Persistente.UsuarioRepositoryImp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var connection = ConexionBD.getConnection();
        var repository = new UsuarioRepositoryImp(connection);
        
        // Crear instancias de los casos de uso
        var crearUsuario = new CrearUsuario(repository);
        var buscarUsuario = new BuscarUsuario(repository);
        var actualizarUsuario = new ActualizarUsuario(repository);
        var eliminarUsuario = new ElimarUsuario(repository);
        
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== Menú de Usuario ===");
            System.out.println("1. Crear Usuario");
            System.out.println("2. Buscar Usuario");
            System.out.println("3. Actualizar Usuario");
            System.out.println("4. Eliminar Usuario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("\n-- Crear Usuario --");
                    System.out.print("Ingrese clave: ");
                    String clave = scanner.nextLine();
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese rol: ");
                    String rol = scanner.nextLine();

                    Usuario nuevoUsuario = new Usuario(0, clave, nombre, rol);
                    boolean creado = crearUsuario.ejecutar(nuevoUsuario);
                    System.out.println(creado ? "Usuario creado exitosamente" : "Error al crear usuario");
                    break;

                case 2:
                    System.out.println("\n-- Buscar Usuario --");
                    System.out.print("Ingrese ID del usuario: ");
                    int id = scanner.nextInt();
                    Usuario encontrado = buscarUsuario.ejecutar(id);
                    if (encontrado != null) {
                        System.out.println("Usuario encontrado: " + encontrado.getNombre());
                    } else {
                        System.out.println("Usuario no encontrado");
                    }
                    break;

                case 3:
                    System.out.println("\n-- Actualizar Usuario --");
                    System.out.print("Ingrese ID del usuario a actualizar: ");
                    int idActualizar = scanner.nextInt();
                    scanner.nextLine();

                    Usuario usuarioActualizar = buscarUsuario.ejecutar(idActualizar);
                    if (usuarioActualizar != null) {
                        System.out.print("Nueva clave: ");
                        usuarioActualizar.setClave(scanner.nextLine());
                        System.out.print("Nuevo nombre: ");
                        usuarioActualizar.setNombre(scanner.nextLine());
                        System.out.print("Nuevo rol: ");
                        usuarioActualizar.setRol(scanner.nextLine());

                        boolean actualizado = actualizarUsuario.ejecutar(usuarioActualizar);
                        System.out.println(actualizado ? "Usuario actualizado exitosamente" : "Error al actualizar usuario");
                    } else {
                        System.out.println("Usuario no encontrado");
                    }
                    break;

                case 4:
                    System.out.println("\n-- Eliminar Usuario --");
                    System.out.print("Ingrese ID del usuario a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    Usuario usuarioEliminar = buscarUsuario.ejecutar(idEliminar);
                    if (usuarioEliminar != null) {
                        boolean eliminado = eliminarUsuario.ejecutar(usuarioEliminar);
                        System.out.println(eliminado ? "Usuario eliminado exitosamente" : "Error al eliminar usuario");
                    } else {
                        System.out.println("Usuario no encontrado");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }
}