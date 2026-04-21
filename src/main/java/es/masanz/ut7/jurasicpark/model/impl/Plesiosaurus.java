package es.masanz.ut7.jurasicpark.model.impl;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Depredador;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Herbivoro;
import es.masanz.ut7.jurasicpark.model.interfaces.Acuatico;
import es.masanz.ut7.jurasicpark.model.interfaces.Volador;

import java.util.IllegalFormatCodePointException;

// TODO: realizar los cambios oportunos indicados en el UML
public class Plesiosaurus extends Herbivoro implements Acuatico{

    public Plesiosaurus(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    protected boolean huir(Dinosaurio dinosaurio) {
        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Primero invocamos el comportamiento genérico de la clase padre
        //  - Si no consigue huir, entonces evaluar si el dinosaurio es volador
        //   - Si lo es, nadamos y habremos conseguido huir
        //  - En cualquier otro caso, no habremos conseguido huir
        if (!huir(dinosaurio)){
            if (dinosaurio instanceof Volador){
                nadar();
                return true;
            }
            return false;
        }

        return false;
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio clone() {
        // TODO: implementa el clonado
        return new Plesiosaurus(this.nombre, this.apelativo, this.velocidad);
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public void nadar() {
        System.out.print(" consigue evadir al depredador nadando");
    }

    @Override
    public int compareTo(Dinosaurio o) {
        return 0;
    }
}
