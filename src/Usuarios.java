public class Usuarios {
    public static boolean validarContrasenia(String clave) {

        boolean tieneMinuscula = false;
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;
        boolean tieneEspecial = false;

        if (clave.length() < 8) {
            return false;
        }

        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);
            if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            }

            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            }

            if (Character.isDigit(c)) {
                tieneNumero = true;
            }

            if (!Character.isLetterOrDigit(c)) {
                tieneEspecial = true;
            }
        }

        if (tieneMinuscula && tieneMayuscula && tieneNumero && tieneEspecial) {
            return true;
        }

        return false;
    }
}
