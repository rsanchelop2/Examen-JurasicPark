package es.masanz.ut7.jurasicpark.model;

import es.masanz.ut7.jurasicpark.model.comparators.ComparadorPorEspecie;
import es.masanz.ut7.jurasicpark.model.comparators.ComparadorPorVelocidad;
import es.masanz.ut7.jurasicpark.model.dinosaurios.Dinosaurio;
import es.masanz.ut7.jurasicpark.model.impl.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Parque {

    private List<Dinosaurio> dinosaurios;

    private static final String[] NOMBRES = {
            "Korg", "Vark", "Zul", "Tyra", "Rha", "Grom", "Brak", "Khan", "Mura", "Drax",
            "Skar", "Zilla", "Fang", "Koda", "Tork", "Xylo", "Bora", "Gantz", "Hulk", "Jaws",
            "Kronk", "Lupo", "Morg", "Nox", "Orok", "Paku", "Riff", "Slog", "Tusk", "Uro",
            "Vora", "Warg", "Xen", "Ymir", "Zark", "Brum", "Dreg", "Flint", "Gnash", "Hark",
            "Iron", "Jark", "Krell", "Lash", "Molt", "Nash", "Pyre", "Quake", "Raze", "Slag"
    };

    private static final String[] APELATIVOS = {
            "el Feroz", "el Voraz", "el Agil", "el Titanico", "el Coloso", "el Blindado", "el Nocturno", "el Veloz", "el Macizo", "el Letal",
            "el Puas", "el Garras", "el Cresta", "el Rugidor", "el Brutal", "el Infatigable", "el Depredador", "el Erguido", "el Pesado", "el Recio",
            "el Astuto", "el Vigilante", "el Dominante", "el Ancestral", "el Coraza", "el Firme", "el Tenaz", "el Saltador", "el Ermitanio", "el Tirano",
            "el Monarca", "el Guardian", "el Temible", "el Errante", "el Nómada", "el Impetuoso", "el Fuerte", "el Arcaico", "el Destructor", "el Magnifico",
            "el Velado", "el Escudo", "el Colmillo", "el Bramador", "el Robusto", "el Silencioso", "el Bravo", "el Altanero", "el Soberano", "el Fiel"
    };

    public Parque() {
        this.dinosaurios = new ArrayList<>();
    }

    public List<Dinosaurio> getDinosaurios() {
        return dinosaurios;
    }

    public void listarDinosaurios() {
        if (dinosaurios.isEmpty()) {
            System.out.println("No hay dinosaurios en el parque.");
            return;
        }
        System.out.println("\nDinosaurios en el parque:");
        for (Dinosaurio dino : dinosaurios) {
            System.out.println("- " + dino.toString());
        }
    }

    public void simularDia() {
        System.out.println("\n--- Simulación de un día en el parque ---");
        if (dinosaurios.size() < 2) {
            System.out.println("No hay suficientes dinosaurios para una simulación.");
            return;
        }
        List<Dinosaurio> dinosMuertos = new ArrayList<>();
        List<Dinosaurio> dinosNacidos = new ArrayList<>();
        Collections.shuffle(dinosaurios);
        for (int i = 0; i < dinosaurios.size()-1; i=i+2) {
            Dinosaurio dino1 = dinosaurios.get(i);
            Dinosaurio dino2 = dinosaurios.get(i+1);
            Dinosaurio dino = dino1.interactuar(dino2);
            if(dino != null){
                if(dinosaurios.contains(dino)){
                    dinosMuertos.add(dino);
                } else {
                    dinosNacidos.add(dino);
                }
            }
        }
        dinosaurios.removeAll(dinosMuertos);
        dinosaurios.addAll(dinosNacidos);
    }

    public void repoblarParque(int cantidad) {
        Random rand = new Random();
        dinosaurios.clear();
        for (int i = 0; i < cantidad; i++) {
            String nombre = NOMBRES[rand.nextInt(NOMBRES.length)];
            String apelativo = APELATIVOS[rand.nextInt(APELATIVOS.length)];
            int Velocidad = rand.nextInt(50) + 10;
            int tipo = rand.nextInt(6);
            Dinosaurio nuevoDino = null;
            // TODO: Una vez aplicada la herencia a los dinosaurios, descomentar este switch para poder poblar el parque

            switch (tipo) {
                case 0:
                    nuevoDino = new TRex(nombre, apelativo, Velocidad);
                    break;
                case 1:
                    nuevoDino = new Plesiosaurus(nombre, apelativo, Velocidad);
                    break;
                case 2:
                    nuevoDino = new Triceratops(nombre, apelativo, Velocidad);
                    break;
                case 3:
                    nuevoDino = new Pterodactilo(nombre, apelativo, Velocidad);
                    break;
                case 4:
                    nuevoDino = new Spinosaurus(nombre, apelativo, Velocidad);
                    break;
                default:
                    nuevoDino = new Tapejarido(nombre, apelativo, Velocidad);
            }

            dinosaurios.add(nuevoDino);
        }
        System.out.println("\nSe han añadido " + cantidad + " nuevos dinosaurios al parque.");
    }

    public void listarDinosauriosPorNombre() {
        // TODO: Ordena los dinosaurios por nombre completo antes de invocar a listarDinosaurios
        listarDinosaurios();
    }

    public void listarDinosauriosPorVelocidad() {
        // TODO: Ordena los dinosaurios por velocidad antes de invocar a listarDinosaurios
        listarDinosaurios();
    }

    public void listarDinosauriosPorEspecie() {
        // TODO: Ordena los dinosaurios por especie antes de invocar a listarDinosaurios
        listarDinosaurios();
    }
}
