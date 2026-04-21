package es.masanz.ut7.jurasicpark.model.dinosaurios;

// TODO: realizar los cambios oportunos indicados en el UML
public abstract class Depredador extends Dinosaurio{

    public Depredador(String nombre, String apelativo, int velocidad) {
        super(nombre, apelativo, velocidad);
        // TODO: haz lo que debas en el constructor
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    protected abstract boolean puedeCazar(Dinosaurio presa);

    public Dinosaurio acechar(Dinosaurio presa) {
        System.out.print(this + " acecha a " + presa);
        // TODO: Gestiona el intento de caza EN EL SIGUIENTE ORDEN.
        //  - Si no puede cazarla, muestra el primer siso y devuelve null.
        //   -Sino si es mas rapido que su presa, muestra el segundo siso y devuelve la presa.
        //  - Sino si la presa es herbivora, muestra el tercer siso y devuelve null.
        //  - Sino si la presa es depredador, muestra el cuarto siso y se devuelva a si misma.
        //  - Si no se cumple nada, se devuelve null
        if (puedeCazar(presa)){
            System.out.println(" pero "+presa+" consigue escapar.");
            return presa;
        } else if (this.velocidad > presa.velocidad) {
            System.out.println(" y lo devora forazmente.");
        } else if (presa instanceof Herbivoro) {
            System.out.println(" ¡Pero el " + presa + " escapa!");
            return null;
        } else if (presa instanceof Depredador) {
            System.out.println( "pero es devorado por su propia presa.");
            return this;
        }
        return null;
    }

    // TODO: realizar los cambios oportunos indicados en el UML
    @Override
    public Dinosaurio interactuar(Dinosaurio dinosaurio) {
        // TODO: Resolver la interacción siguiendo de la siguiente manera:
        //  - Primero invocamos el comportamiento genérico de la clase padre
        //  - Si la interacción del padre tuvo éxito, devolver el nuevo dinosaurio obtenido.
        //  - Sino proceder a realizar un intento de acecho y devolver el resultado obtenido.

        if (dinosaurio.clone() != null){
            return dinosaurio.clone();
        } else {
            return acechar(dinosaurio);
        }
    }

    @Override
    public Dinosaurio clone() {
        return new Depredador(this.nombre, this.apelativo, this.velocidad) {
            @Override
            protected boolean puedeCazar(Dinosaurio presa) {
                return false;
            }
        };
    }
}