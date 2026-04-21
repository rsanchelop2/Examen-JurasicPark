package es.masanz.ut7.jurasicpark.model.impl;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Depredador;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Herbivoro;
import es.masanz.ut7.jurasicpark.model.interfaces.Acuatico;
import es.masanz.ut7.jurasicpark.model.interfaces.Terrestre;
import es.masanz.ut7.jurasicpark.model.interfaces.Volador;

// TODO: realizar los cambios oportunos indicados en el UML
public class TRex extends Depredador implements Terrestre {

    public TRex(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    protected boolean puedeCazar(Dinosaurio presa) {
        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Si la presa es acuatica o voladora, no conseguiremos cazar
        //  - En caso contrario, caminaremos y habremos conseguido realizar la caza
        if (presa instanceof Volador){
            return false;
        } else {
            caminar();
            return true;
        }
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio clone() {
        // TODO: implementa el clonado
        return new TRex(this.nombre, this.apelativo, this.velocidad);
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    public void caminar() {
        System.out.print(", se aproxima con cuidado para no expantar a su victima");
    }

    @Override
    public int compareTo(Dinosaurio o) {
        return 0;
    }
}
