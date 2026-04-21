package es.masanz.ut7.jurasicpark.model.comparators;

import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;

import java.util.Comparator;

public class ComparadorPorEspecie implements Comparator<Dinosaurio>{
    @Override
    public int compare(Dinosaurio o1, Dinosaurio o2) {
        if (o1.getClass() == o2.getClass()){
            return 1;
        }
        return 0;
    }


    //TODO: realizar una comparacion por el nombre de la especie de manera ASCENDENTE: Plesiosaurus, Ptordactilo, Spinoraurus, etc.
}
