package LOGICA;

import java.util.Random;
import Entidades.Futbolista;
import Red.ControlRed;
import javax.swing.Timer;
import LOGICA.MOTOR.TipoJugada;
import LOGICA.MOTOR.Acciones;
import java.util.List;
import java.util.ArrayList;
import Data.Posiciones;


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
    private List<PartidoObserver> listaSujetos = new ArrayList<>();
    
    
    private List<Futbolista> miEquipo;
    private List<Futbolista> equipoRival;
    private Futbolista atacante;
    private Futbolista defensa;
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
    
    public void cargarEquipos(List<Futbolista> equipoMi, List<Futbolista> equipoRival) {
        if ((equipoMi != null) && (equipoRival != null)) {
            this.miEquipo = equipoMi;
            this.equipoRival = equipoRival;
            
            for (Futbolista f:this.equipoRival) {
                if (f.getPosicion() == Posiciones.PORTERO) {
                    this.porteroRival = f;
                    break;
                }
            }
        }
    }
    
    public void elegirJugadoresDuelo() {
        if ((this.equipoRival != null) && (this.miEquipo != null)) {
            
            ArrayList<Futbolista> misFut = new ArrayList<>();
            for (Futbolista f:this.miEquipo) {
                if (f.getPosicion() != Posiciones.PORTERO) {
                    misFut.add(f);
                }
            }
            
            ArrayList<Futbolista> rivalFut = new ArrayList<>();
            for (Futbolista f:this.equipoRival) {
                if (f != this.porteroRival) {
                    rivalFut.add(f);
                }
            }
            
            if (!misFut.isEmpty()) {
                int indice = this.random.nextInt(misFut.size());
                this.atacante = misFut.get(indice);
            }
            
            if (!rivalFut.isEmpty()) {
                int indice = this.random.nextInt(rivalFut.size());
                this.defensa = rivalFut.get(indice);
            }
            
        }
    }
    
    
    public void procesarTiempo() {
        this.tiempoRestante--;
        if (this.tiempoRestante > 0) {
            this.notificarTiempoRestante();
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
            this.elegirJugadoresDuelo();
            this.notificarMomentoClave();
            
            if (this.controlRed != null) {
                String comando = "ACCION_PARTIDO:INICIAR_DUELO:" + this.atacante.getNombre() + ":" + this.defensa.getNombre();
                this.controlRed.enviarMensaje(accion -> accion, comando);
            }
            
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
                    
                    this.notificarMinuto();
                    
                    if ((this.random.nextDouble() < 0.25) && this.posesionBalon) {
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
                exito = Acciones.PASE.ejecutar(this.atacante, this.defensa);
                this.reanudarSimulacion(exito);
            } case REGATE -> {
                exito = Acciones.REGATE.ejecutar(this.atacante, this.defensa);
                this.reanudarSimulacion(exito);
            } case DISPARO_LEJOS -> {
                exito = Acciones.DISPARO_LEJOS.ejecutar(this.atacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.notificarMarcador();
                this.reanudarSimulacion(false);
            } case DISPARO_CERCA -> {
                exito = Acciones.DISPARO_CERCA.ejecutar(this.atacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.notificarMarcador();
                this.reanudarSimulacion(false);
            } case DISPARO_MEDIO -> {
                exito = Acciones.DISPARO_MEDIO.ejecutar(this.atacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.notificarMarcador();
                this.reanudarSimulacion(false);
            }

        }
        
        if (this.controlRed != null) {
            String comando = "ACCION_PARTIDO:" + jugada.name() + ":" + exito;
            this.controlRed.enviarMensaje(accion -> accion, comando);
        }
    }
    
    public void agregarSujeto(PartidoObserver ob) {
        if (ob != null) {
            this.listaSujetos.add(ob);
        }
    }
    
    public void momentoClaveRival(String nombreAtacante, String nombreDefensa) {
        this.enSimu = false;
        if (this.equipoRival != null) {
            for (Futbolista f:this.equipoRival) {
                if (f.getNombre().equalsIgnoreCase(nombreAtacante)) this.atacante = f;
            }
        }
        
        if (this.miEquipo != null) {
            for (Futbolista f:this.miEquipo) {
                if (f.getNombre().equalsIgnoreCase(nombreDefensa)) this.defensa = f;
            }
        }
        this.notificarMomentoClave();
    }
    
    
    
    public void notificarMinuto() {
        if (this.listaSujetos != null) {
            for (PartidoObserver ob: this.listaSujetos) {
                ob.notificarMinuto(this.minuto);
            }
        }
    }
    
    public void notificarMarcador() {
        if (this.listaSujetos != null) {
            for (PartidoObserver ob: this.listaSujetos) {
                ob.notificarMarcador(this.golesMis, this.golesRival);
            }
        }
    }
    
    public void notificarMomentoClave(){
        if (this.listaSujetos != null) {
            for (PartidoObserver ob: this.listaSujetos) {
                ob.notificarMomentoClave(this.posesionBalon);
            }
        }
    }
    
    public void notificarTiempoRestante() {
        if (this.listaSujetos != null) {
            for (PartidoObserver ob: this.listaSujetos) {
                ob.notificarTiempoRestante(this.tiempoRestante);
            }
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

    public void setMiAtacante(Futbolista miAtacante) {
        this.atacante = miAtacante;
    }

    public void setDefensaRival(Futbolista defensaRival) {
        this.defensa = defensaRival;
    }
    
    
    
    
}