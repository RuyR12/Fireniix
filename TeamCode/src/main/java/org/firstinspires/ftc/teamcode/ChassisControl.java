package org.firstinspires.ftc.teamcode;

public class ChassisControl {

    // Declaramos dos motores: uno normal y otro invertido
    private Motor motorIzquierdo = new Motor("izquierdo");
    private Motor motorDerecho = new Motor("derecho", true); //este esta invertido
    // Metodo principal
    public static void main(String[] args) {
        ChassisControl robot = new ChassisControl();
        robot.adelante(); // mover hacia adelante
        robot.atras();   // mover hacia atras
    }
    // Constructor
    public ChassisControl() {
        System.out.println("Motores listos para usarse.");
    }
    // Movimiento hacia adelante
    public void adelante() {
        motorIzquierdo.reverse();
        motorDerecho.reverse();
        System.out.println("El robot se mueve hacia atras.");
    }

    // Movimiento hacia atras
      public void atras() {
          motorIzquierdo.reverse();
          motorDerecho.reverse();
          System.out.println("El robot se mueve hacia atras");
      }

    // Clase interna Motor
    class Motor {
        String nombre;
        boolean invertido;

        Motor(String nombre) {
            this(nombre, false);
        }

        Motor(String nombre, boolean invertido) {
            this.nombre = nombre;
            this.invertido = invertido;
        }

        void forward() {
            if (invertido)
                System.out.println("Motor" + nombre + " en REVERSE");
            else
                System.out.println("Motor" + nombre + " en FORWARD");
        }

        void reverse() {
            if (invertido)
                System.out.println("Motor" + nombre + " en FORWARD");
            else
                System.out.println("Motor" + nombre + " en REVERSE");
        }
    }
}