package scopes.paquete2;

// Miembros estaticos de una clase
import scopes.paquete1.Clase1;

public class Clase3 {

    private String frase = "Primera frase";
    private static String frase2 ="Frase static";


    // Metodos estaticos
    public static int sumar(int n1, int n2){
        int suma = n1 + n2;
        return suma;
    }

    public static void main(String[] args) {

        Clase1 objeto1 = new Clase1();

        // Accedemos al atributo publico de Clase1
        objeto1.atributo2 = 15;
// ----------------------------------------------------------
        // Objetos estativos
        Clase3 ob1 = new Clase3();
        Clase3 ob2 = new Clase3();

        ob2.frase = "Segunda frase";

        System.out.println(Clase3.frase2);

        // Nuevo valor para el atributo static
        Clase3.frase2 = "frase estatica modificada";

        System.out.println(ob1.frase);
        System.out.println(ob2.frase);
        System.out.println(Clase3.frase2);
        System.out.println("La suma es "+ Clase3.sumar(3, 4));
    }
}
