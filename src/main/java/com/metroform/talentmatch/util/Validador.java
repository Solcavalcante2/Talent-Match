package com.metroform.talentmatch.util;

public class Validador {

    public static boolean emailValido(String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,}$");
    }

    public static boolean senhaValida(String senha) {
        return senha != null && senha.length() >= 6;
    }

    public static boolean campoPreenchido(String campo) {
        return campo != null && !campo.trim().isEmpty();
    }
}
