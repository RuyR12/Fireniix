package org.firstinspires.ftc.teamcode.Comandos; //

import org.firstinspires.ftc.teamcode.Subsistemas.Lanzador;
import org.firstinspires.ftc.teamcode.Subsistemas.Recolector;

public class Escupir { //
    private Lanzador lanzador; //
    private Recolector recolector; //

    public Escupir(Lanzador lanzador, Recolector recolector) { //
        this.lanzador = lanzador; //
        this.recolector = recolector; //
    }

    public void ejecutar() { //
        lanzador.setPotencia(-0.5); // Gira en reversa
        recolector.succionar(-0.7); // Expulsa
    }

    public void detener() { //
        lanzador.setPotencia(0); //
        recolector.detener(); //
    }
}
