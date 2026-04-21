package es.masanz.ut7.jurasicpark.model.comparators;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;

import java.util.Comparator;

public class ComparadorPorVelocidad implements Comparator<Dinosaurio> {
    @Override
    public int compare(Dinosaurio o1, Dinosaurio o2) {
        if (o1.getVelocidad() > o2.getVelocidad()){
            return 1;
        }
        return 0;
    }
    //TODO: realizar una comparacion por la velocidad manera DESCENDENTE
}
