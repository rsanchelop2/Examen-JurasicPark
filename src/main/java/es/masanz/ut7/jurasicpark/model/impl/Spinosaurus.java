package es.masanz.ut7.jurasicpark.model.impl;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Depredador;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Herbivoro;
import es.masanz.ut7.jurasicpark.model.interfaces.Acuatico;
import es.masanz.ut7.jurasicpark.model.interfaces.Volador;

// TODO: realizar los cambios oportunos indicados en el UML
public class Spinosaurus extends Depredador implements Acuatico{

    public Spinosaurus(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    protected boolean puedeCazar(Dinosaurio presa) {
        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Si la presa es volador, no conseguiremos cazar
        //  - Si no lo es, nadaremos y habremos conseguido realizar la caza
        if (presa instanceof Volador){
            return false;
        } else {
            nadar();
            return true;
        }
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio clone() {
        // TODO: implementa el clonado
        return new Spinosaurus(this.nombre, this.apelativo, this.velocidad);
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    public void nadar() {
        System.out.print(", se mueve por las aguas de manera cautelosa");
    }

    @Override
    public int compareTo(Dinosaurio o) {
        return 0;
    }
}
