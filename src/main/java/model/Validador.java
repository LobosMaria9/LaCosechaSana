package model;

public class Validador {
    //Creamos los métodos estaticos para validar texto obligatorio ,
    // correo basico y formato de codigo de caja
    public static boolean esTextoObligatorioValido(String valor){
        return valor != null && !valor.trim().isEmpty();
    }
    public static boolean esCorreoValido(String correo){
        if (!esTextoObligatorioValido((correo))){
            return false;
        }
        String limpio = correo.trim();
        int arroba = limpio.indexOf('@');
        int punto = limpio.lastIndexOf('.');
        return arroba > 0 && punto > arroba + 1 && punto < limpio.length() - 1;
    }
    public static boolean esCodigoCajaValido(String codigo){
        if(!esTextoObligatorioValido(codigo)){
            return false;
        }
        return codigo.trim().matches("^[A-Z]{3}-\\d{3}$");
        // Esto valida que el codigo de caja
        //cumpla con el formato de los 7 caracteres
        //Explicacion: ^ y $ --> Indica que el texto debe empezar y finalizar exactamente de esta manera (sin caracteres extras ni al inicio ni el final)
        // [A-Z]{3} --> Excatmente 3 letras mayusculas  de la A a la Z
        // - --> El guion obligatorio
        //\d{3} --> Exactamente 3 digitos numericos del 0 al 9 (como: 001 - 010)
    }
}
