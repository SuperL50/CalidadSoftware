package com.example;
public class PasswordValidator {
    public static boolean isValid(String contraseña) {
        if (contraseña == null || contraseña.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede ser nula o vacía");
        }

        if (contraseña.length() < 8 || contraseña.length() > 64) {
            System.out.println("Motivo: La longitud debe estar entre 8 y 64 caracteres.");
            return false;
        }

        if (contraseña.startsWith(" ") || contraseña.endsWith(" ")) {
            System.out.println("Motivo: La contraseña no debe comenzar ni terminar con espacios.");
            return false;
        }

        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;
        boolean tieneEspecial = false;

        for (char c : contraseña.toCharArray()) {
            if (Character.isUpperCase(c)) tieneMayuscula = true;
            else if (Character.isLowerCase(c)) tieneMinuscula = true;
            else if (Character.isDigit(c)) tieneNumero = true;
            else if ("!@#$%^&*".indexOf(c) >= 0) tieneEspecial = true;
        }

        if (!tieneMayuscula || !tieneMinuscula || !tieneEspecial) {
            System.out.println("Motivo: La contraseña debe contener al menos una letra mayúscula, una minúscula y un carácter especial.");
            return false;
        }

        return true;
    }
}
