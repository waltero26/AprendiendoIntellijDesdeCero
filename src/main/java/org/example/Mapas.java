package org.example;

import java.util.HashMap;
import java.util.HashSet;

public class Mapas {
    public static void main(String[] args) {

        // Declaración y Cración
        HashMap<String, String> names = new HashMap<>();
        var numbers = new HashMap<Integer, String>();

        //Tamaño
        System.out.println(names.size());

        // Añadir Elementos

        names.put("Walter", "waltero26@gmail.com");
        names.put("Oswaldo", "oswaldo170876@gmail.com");
        System.out.println(names.size());
        System.out.println(names);

        // Acceder a los elementos

        System.out.println(names.get("Walter"));
        System.out.println(names.get("Oswaldo"));

        // Verificar Elementos

        System.out.println(names.containsKey("Oswaldo"));
        System.out.println(names.containsKey("170876"));

        System.out.println(names.containsValue("oswaldo170876@gmail.com"));

        // Eliminar Elementos
        System.out.println(names.remove("Oswaldo"));
        System.out.println(names.remove("Oswaldo170876"));
        System.out.println(names);

        // Limpiar HashMap

        names.clear();
        System.out.println(names);

        // Modificar Elementos

        names.put("Walter", "waltero26@gmail.com");
        System.out.println(names);

        names.put("Walter", "waltero2026@gmail.com");
        System.out.println(names);

        names.replace("Walter", "waltero2026@gmail.com");
        System.out.println(names);

        // Insertar un nuevo elemento solo sino existe

        names.putIfAbsent("Walter", "waltero26@gmail.com");
        System.out.println(names);

        // Otras Operaciones

        System.out.println(names.isEmpty());
        var values = names.values();
        System.out.println(names.values());

    }
}
