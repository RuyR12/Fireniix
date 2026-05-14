package org.firstinspires.ftc.teamcode; 

import com.qualcomm.robotcore.hardware.HardwareMap;

// Importamos tus 5 subsistemas ya terminados
import org.firstinspires.ftc.teamcode.Subsistemas.Chassis;
import org.firstinspires.ftc.teamcode.Subsistemas.Lanzador;
import org.firstinspires.ftc.teamcode.Subsistemas.Recolector;
import org.firstinspires.ftc.teamcode.Subsistemas.VisionFireniix;
import org.firstinspires.ftc.teamcode.Comandos.Escupir;

/**
 * Esta es la clase Maestra del equipo Fireniix.
 * Aquí se centraliza todo el hardware para que tus OpModes sean más limpios.
 */
public class RobotFireniix {

    // 1. Instancias de los Subsistemas
    public Chassis chasis = new Chassis();
    public Lanzador launcher = new Lanzador();
    public Recolector intake = new Recolector();
    public VisionFireniix vision = new VisionFireniix();

    // 2. Acción especial
    public Escupir desatasco;

    // 3. Método de inicialización centralizado
    public void init(HardwareMap hwMap) {
        // Inicializamos cada objeto individualmente
        chasis.init(hwMap);
        launcher.init(hwMap);
        intake.init(hwMap);
        vision.init(hwMap);

        // Creamos la acción de escupir usando los motores ya inicializados
        desatasco = new Escupir(launcher, intake);
    }
}