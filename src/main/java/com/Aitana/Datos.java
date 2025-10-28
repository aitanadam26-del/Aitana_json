package com.Aitana;
import com.google.gson.Gson;
public class Datos {

    public static void main(String[] args) {

        Persona persona = new Persona("Aitana", 20, "España");

        Gson gson = new Gson();

        String json = gson.toJson(persona);

        System.out.println("Objeto en formato JSON:");
        System.out.println(json);
    }
}
// Clase auxiliar Persona
class Persona {
    String nombre;
    int edad;
    String pais;

    // Constructor
    Persona(String nombre, int edad, String pais) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
    }

}
