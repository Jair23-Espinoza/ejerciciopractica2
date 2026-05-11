import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nombreUsuario;
        String correo;
        String contrasena;
        int opc;

        final int MAX = 3;
        Usuario usuarios[] = new Usuario[MAX];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < usuarios.length; i++) {
            System.out.print("Ingrese el nombre de usuario: ");
            nombreUsuario = sc.nextLine();
            System.out.print("Ingrese el correo: ");
            correo = sc.nextLine();
            System.out.print("Ingrese la contrasena: ");
            contrasena = sc.nextLine();

            usuarios[i] = new Usuario(nombreUsuario, correo, contrasena);
        }

        for (int i = 0; i < usuarios.length; i++) {
            usuarios[i].mostrarDatos();
        }

        int indice = 0;

        if (indice < MAX) {
            System.out.print("Ingrese el nombre de usuario: ");
            nombreUsuario = sc.nextLine();
            System.out.print("Ingrese el correo: ");
            correo = sc.nextLine();
            System.out.print("Ingrese la contrasena: ");
            contrasena = sc.nextLine();

            usuarios[indice++] = new Usuario(nombreUsuario, correo, contrasena);
        } else {
            System.out.println("No hay más memoria");
        }

        int indice1 = 0;
        int cantidad;

        System.out.print("Cuantos usuarios desea ingresar: ");
        cantidad = Integer.parseInt(sc.nextLine());

        if ((indice1 + cantidad) <= MAX) {
            int contador = 0;

            while (contador < cantidad) {
                System.out.print("Ingrese el nombre de usuario: ");
                nombreUsuario = sc.nextLine();
                System.out.print("Ingrese el correo: ");
                correo = sc.nextLine();
                System.out.print("Ingrese la contrasena: ");
                contrasena = sc.nextLine();

                usuarios[indice++] = new Usuario(nombreUsuario, correo, contrasena);
                contador++;
            }
        } else {
            System.out.println("No hay espacio");
        }
    }
}