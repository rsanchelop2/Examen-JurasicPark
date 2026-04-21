package es.masanz.ut7.jurasicpark.model.impl;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Depredador;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Herbivoro;
import es.masanz.ut7.jurasicpark.model.interfaces.Terrestre;

// TODO: realizar los cambios oportunos indicados en el UML
public class Triceratops extends Herbivoro implements Terrestre {

    public Triceratops(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    protected boolean huir(Dinosaurio dinosaurio) {
        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Primero invocamos el comportamiento genérico de la clase padre
        //  - Si consigue huir, empieza a caminar
        //  - En cualquier caso, devolvemos el resultado previo obtenido
        if (huir(dinosaurio)){
            caminar();
        }
        return huir(dinosaurio);
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    public void caminar() {
        System.out.print(" se mueve de un matorral a otro");
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio clone() {
        // TODO: implementa el clonado
        return new Triceratops(this.nombre, this.apelativo, this.velocidad);
    }

    @Override
    public int compareTo(Dinosaurio o) {
        return 0;
    }
}
