
package com.sia.seguridad;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERACIONES = 600000;
    private static final int LONGITUD_CLAVE = 256;
    private static final int LONGITUD_SALT = 16;

    public static String hashPassword(String password) {

        try {
            byte[] salt = new byte[LONGITUD_SALT];
            new SecureRandom().nextBytes(salt);

            KeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    ITERACIONES,
                    LONGITUD_CLAVE
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return ITERACIONES + ":"
                    + Base64.getEncoder().encodeToString(salt) + ":"
                    + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "No se pudo proteger la contraseña.", e);
        }
    }

    public static boolean verificarPassword(
            String password, String passwordGuardada) {

        try {
            String[] partes = passwordGuardada.split(":");

            int iteraciones = Integer.parseInt(partes[0]);
            byte[] salt = Base64.getDecoder().decode(partes[1]);
            byte[] hashGuardado =
                    Base64.getDecoder().decode(partes[2]);

            KeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    iteraciones,
                    hashGuardado.length * 8
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hashIngresado = factory.generateSecret(spec).getEncoded();

            return java.security.MessageDigest.isEqual(
                    hashGuardado, hashIngresado);

        } catch (Exception e) {
            return false;
        }
    }
}
