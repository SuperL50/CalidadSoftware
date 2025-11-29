package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PasswordValidatorTest {
    @Test
    void escenario1_contraseñaNula() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> PasswordValidator.isValid(null));
        assertEquals("La contraseña no puede ser nula o vacía", ex.getMessage());
    }
    @Test
    void escenario1_contraseñaVacia() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> PasswordValidator.isValid(""));
        assertEquals("La contraseña no puede ser nula o vacía", ex.getMessage());
    }
    @Test
    void escenario2_contraseñaValida() {
        assertTrue(PasswordValidator.isValid("Secure123!"));
    }
    @Test
    void faltaMayuscula() {
        assertFalse(PasswordValidator.isValid("nosegura1!"));
    }
    @Test
    void faltaMinuscula() {
        assertFalse(PasswordValidator.isValid("NOSEGURA1!"));
    }
    @Test
    void faltaCaracterEspecial() {
        assertFalse(PasswordValidator.isValid("Nosegura1"));
    }
    @Test
    void contraseñaMuyCorta() {
        assertFalse(PasswordValidator.isValid("Ab1!"));
    }
    @Test
    void contraseñaMuyLarga() {
        String larga = "A".repeat(65) + "!a";
        assertFalse(PasswordValidator.isValid(larga));
    }
    @Test
    void contraseñaEmpiezaConEspacio() {
        assertFalse(PasswordValidator.isValid(" Hola123!"));
    }
    @Test
    void contraseñaTerminaConEspacio() {
        assertFalse(PasswordValidator.isValid("Hola123! "));
    }
}