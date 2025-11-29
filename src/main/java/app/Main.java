package app;
import java.util.Scanner;

import com.example.PasswordValidator;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("¡Bienvenido al sistema de creación de cuentas!");

        System.out.print("Ingrese su nombre de usuario (máximo 20 caracteres): ");
        String usuario = scanner.nextLine();
        if (usuario.length() > 20) {
            usuario = usuario.substring(0, 20);
            System.out.println("El nombre de usuario ha sido truncado a 20 caracteres.");
        }

        System.out.print("Ingrese su contraseña: ");
        String contraseña = scanner.nextLine();

        try {
            if (PasswordValidator.isValid(contraseña)) {
                System.out.println("Cuenta creada exitosamente.");
            } else {
                System.out.println("La contraseña no es segura.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
