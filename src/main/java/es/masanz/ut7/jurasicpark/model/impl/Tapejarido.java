package es.masanz.ut7.jurasicpark.model.impl;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Depredador;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Herbivoro;
import es.masanz.ut7.jurasicpark.model.interfaces.Volador;

// TODO: realizar los cambios oportunos indicados en el UML
public class Tapejarido extends Herbivoro implements Volador {

    public Tapejarido(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    protected boolean huir(Dinosaurio dinosaurio) {
        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Primero invocamos el comportamiento genérico de la clase padre
        //  - Si no consigue huir, entonces evaluar si el dinosaurio es volador
        //    - Si lo es, NO habremos conseguido huir
        //    - Si no lo es, entonces salimos volando y habremos conseguido huir
        if (!huir(dinosaurio)){
            if (dinosaurio instanceof Volador){
                return false;
            }
            volar();
            return true;
        }
        return false;
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio clone() {
        // TODO: implementa el clonado
        return new Tapejarido(this.nombre, this.apelativo, this.velocidad);
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    public void volar() {
        System.out.print(", alza el vuelo para evitar problemas");
    }

    @Override
    public int compareTo(Dinosaurio o) {
        return 0;
    }
}
