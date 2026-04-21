package es.masanz.ut7.jurasicpark.model.dinosaurios;

// TODO: realizar los cambios oportunos indicados en el UML
public abstract class Herbivoro extends Dinosaurio {

    public Herbivoro(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }


    protected boolean huir(Dinosaurio dinosaurio){
        // TODO: Si el dinosaurio es hervivo, consigue huir, sino no.
        if (dinosaurio instanceof Herbivoro) {
            return true;
        }
        return false;
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio interactuar(Dinosaurio dinosaurio) {

        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Primero invocamos el comportamiento genérico de la clase padre
        //  - Si la interacción del padre tuvo éxito, devolver el nuevo dinosaurio obtenido.
        //  - Sino, mostrar el primer siso e intentar huir del dinosaurio
        //    - Si lo consigue, mostrar el segundo siso y devolver null
        //    - Sino, mostrar el tercer siso y devolverse a si mismo

        if (dinosaurio.clone() != null){
            return dinosaurio.clone();
        } else {
            System.out.print(this+" esta pastando cerca de "+dinosaurio);
        }
        if (huir(this)){
            System.out.println(" y al rato se marcha.");
            return null;
        } else {
            System.out.println(" y ha acabado siendo su comida.");
            return this;
        }
    }
}
