package es.masanz.ut7.jurasicpark.model.impl;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Depredador;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Herbivoro;
import es.masanz.ut7.jurasicpark.model.interfaces.Acuatico;
import es.masanz.ut7.jurasicpark.model.interfaces.Volador;

// TODO: realizar los cambios oportunos indicados en el UML
public class Pterodactilo extends Depredador implements Volador {

    public Pterodactilo(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    protected boolean puedeCazar(Dinosaurio presa) {
        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Si la presa es acuatica, no conseguiremos cazar
        //  - Si no lo es, volaremos y habremos conseguido realizar la caza
        if (presa instanceof Acuatico){
            return false;
        } else {
            volar();
            return true;
        }
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio clone() {
        // TODO: implementa el clonado
        return new Pterodactilo(this.nombre, this.apelativo, this.velocidad);
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    public void volar() {
        System.out.print(", se lanza en picado desde el aire");
    }

    @Override
    public int compareTo(Dinosaurio o) {
        return 0;
    }
}
