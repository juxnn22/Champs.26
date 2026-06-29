package LOGICA;

import java.util.Random;
import Entidades.Futbolista;
import Red.ControlRed;
import javax.swing.Timer;
import LOGICA.MOTOR.TipoJugada;
import LOGICA.MOTOR.Acciones;


public class MotorJuego {
    private int minuto;
    private int golesMis;
    private int golesRival;
    private boolean enSimu;
    private boolean posesionBalon;
    private ControlRed controlRed;
    private Random random;
    private Timer cuentaRegresiva;
    private final int TIEMPO_MAX = 7;
    private int tiempoRestante;
    
    private Futbolista miAtacante;
    private Futbolista defensaRival;
    private Futbolista porteroRival;
    
    public MotorJuego(ControlRed control, boolean empiezoSacando) {
        if (control != null) {
            this.controlRed = control;
        }
        this.random = new Random();
        this.golesMis = 0;
        this.golesRival = 0;
        this.minuto = 0;
        this.enSimu = false;
        this.posesionBalon = empiezoSacando;
        this.cuentaRegresiva = new Timer(1000, e -> this.procesarTiempo());
    }
    
    
    public void procesarTiempo() {
        this.tiempoRestante--;
        if (this.tiempoRestante > 0) {
            //RECORDAR IMPLEMENTAR CAMBIOS EN LA INTERFAZ AQUI
        } else {
            this.cuentaRegresiva.stop();
            
            if (this.controlRed != null) {
                this.controlRed.enviarMensaje(accion -> accion, "ACCION_PARTIDO:TIEMPO_AGOTADO:false");
            }
            this.reanudarSimulacion(false);
        }
    }
    
    public void momentoClave() {
        this.enSimu = false;
        
        if (this.posesionBalon) {
            this.tiempoRestante = this.TIEMPO_MAX;
            this.cuentaRegresiva.start();
        } else {
            //AQUI VA LA LÓGICA DE CUANDO EL RIVAL TIENE EL BALÓN
        }
    }
    
    public void empezarPartido() {
        if (this.enSimu) return;
        this.enSimu = true;
        
        new Thread(() -> {
            while (this.minuto < 90 && this.enSimu) {
                try {
                    Thread.sleep(1000);
                    this.minuto++;
                    
                    //SUPONGO QUE AQUÍ VA INTERFAZ GRÁFICA
                    
                    if (this.random.nextDouble() < 0.25) {
                        this.momentoClave();
                    } 
                    
                } catch (InterruptedException e) {
                    
                }
            }
        }
        ).start();
    }
    
    
    public void ejecutarJugada(TipoJugada jugada) {
        this.cuentaRegresiva.stop();
        boolean exito = false;
        
        switch (jugada) {
            case PASE -> {
                exito = Acciones.PASE.ejecutar(this.miAtacante, this.defensaRival);
                this.reanudarSimulacion(exito);
            } case REGATE -> {
                exito = Acciones.REGATE.ejecutar(this.miAtacante, this.defensaRival);
                this.reanudarSimulacion(exito);
            } case DISPARO_LEJOS -> {
                exito = Acciones.DISPARO_LEJOS.ejecutar(this.miAtacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.reanudarSimulacion(false);
            } case DISPARO_CERCA -> {
                exito = Acciones.DISPARO_CERCA.ejecutar(this.miAtacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.reanudarSimulacion(false);
            } case DISPARO_MEDIO -> {
                exito = Acciones.DISPARO_MEDIO.ejecutar(this.miAtacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.reanudarSimulacion(false);
            }
        }
        
        if (this.controlRed != null) {
            String comando = "ACCION_PARTIDO:" + jugada.name() + ":" + exito;
            this.controlRed.enviarMensaje(accion -> accion, comando);
        }
    }
    
    
    
    
    
    
    
    public void reanudarSimulacion(boolean tengoBalon) {
        this.posesionBalon = tengoBalon;
        this.empezarPartido();
    }
    
    
    public int getMinuto() {
        return minuto;
    }

    public int getGolesMis() {
        return golesMis;
    }

    public int getGolesRival() {
        return golesRival;
    }

    public void setGolesMis(int golesMis) {
        this.golesMis = golesMis;
    }

    public void setGolesRival(int golesRival) {
        this.golesRival = golesRival;
    }
    
    
}