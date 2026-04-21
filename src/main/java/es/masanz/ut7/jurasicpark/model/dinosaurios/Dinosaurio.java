package es.masanz.ut7.jurasicpark.model.dinosaurios;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// TODO: realizar los cambios oportunos indicados en el UML
public abstract class Dinosaurio implements Comparable<Dinosaurio> {

    protected String nombre;
    protected String apelativo;
    protected int velocidad;
    protected List<Dinosaurio> ascendencia;

    public Dinosaurio(String nombre, String apelativo, int velocidad) {
        this.nombre = nombre;
        this.apelativo = apelativo;
        this.velocidad = velocidad;
        this.ascendencia = new ArrayList<>();
    }

    public Dinosaurio interactuar(Dinosaurio dinosaurio){
        if(dinosaurio.getClass().getSimpleName().equalsIgnoreCase(this.getClass().getSimpleName())){
            System.out.print(nombreCompleto()+" se ha encontrado con otro "+dinosaurio.getClass().getSimpleName()+" y surge el amor.");
            return reproducir(dinosaurio);
        }
        return null;
    }

    private Dinosaurio reproducir(Dinosaurio otroProgenitor){
        // TODO: para reproducir debes:
        //  - clonar este dinosaurio
        //  - heredar el apelativo del otro progenitor
        //  - incluir ambos dinos a la ascendencia del nuevo dino
        Dinosaurio d = clone();
        d.setApelativo(otroProgenitor.apelativo);
        ascendencia.add(d);
        ascendencia.add(otroProgenitor);
        return null;
    }

    public String nombreCompleto() {
        return nombre + " " + apelativo;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] (se desplaza a %d km/h)", nombreCompleto(), this.getClass().getSimpleName(), velocidad);
    }

    // TODO: realizar los cambios oportunos indicados en el UML

    @Override
    public int compareTo(Dinosaurio otro) {
        // TODO: Compara el nombre completo de esti dinosaurio con el otro de manera ASCENDENTE
        return this.nombre.compareTo(otro.nombre);
    }

    @Override
    public boolean equals(Object otro) {
        // TODO: Dos dinosaurios seran iguales si
        //  - tienen la misma velocidad, nombre, apelativo y ascendencia
        //  - asegurate de que la comparacion se realiza con otro dinosario
        //  - puedes valerte del IDE para generar este metodo
        Dinosaurio d2 = (Dinosaurio) otro;
        return velocidad == d2.velocidad &&
               Objects.equals(nombre, d2.nombre) &&
               Objects.equals(apelativo, d2.apelativo) &&
               Objects.equals(ascendencia, d2.ascendencia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(velocidad, nombre, apelativo, ascendencia);
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public abstract Dinosaurio clone();

    public int getVelocidad() {
        return velocidad;
    }

    public void setApelativo(String apelativo) {
        this.apelativo = apelativo;
    }
}
