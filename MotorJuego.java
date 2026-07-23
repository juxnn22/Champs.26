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
import Interfaces.VentanaPartido;



/**
 * El "cerebro" del simulador de fútbol.
 * Esta clase maneja toda la lógica independiente de la interfaz visual:
 * físicas de movimiento, el bucle principal del juego (a 40ms), el cronómetro, 
 * y la detección de "momentos clave" (duelos de atacante vs defensor).
 * Funciona bajo el patrón Observer para avisarle a la pantalla cuándo dibujar los cambios.
 */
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
    
    private VentanaPartido ventana;
    
    private Timer timerSimulacion;
    
    private Coord posMiPortero;
    private Coord posMiDefI;
    private Coord posMiDefD;
    private Coord posMiDelI;
    private Coord posMiDelD;
    
    private Coord posRivalPortero;
    private Coord posRivalDefI;
    private Coord posRivalDefD;
    private Coord posRivalDelI;
    private Coord posRivalDelD;
    
    private Coord posBalon;
    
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
    
    public void setVentana(VentanaPartido ventana) {
        this.ventana = ventana;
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
            this.notificarTiempoRestante(this.tiempoRestante);
        } else {
            this.cuentaRegresiva.stop();
            if (this.controlRed != null) {
                this.controlRed.enviarMensaje(accion -> accion, "ACCION_PARTIDO:TIEMPO_AGOTADO:false");
            }
            this.reanudarSimulacion(false);
        }
    }
    
    /**
     * Pausa la simulación de la cancha porque alguien tiene una oportunidad de
     * gol. Selecciona aleatoriamente qué jugador ataca y quién defiende. Si
     * nosotros tenemos el balón, empieza nuestra cuenta regresiva (TIEMPO_MAX)
     * para elegir jugada; si lo tiene el rival, le mandamos un aviso por red
     * (TURNO_RIVAL) para que él decida.
     */
    public void momentoClave() {
        
        this.enSimu = false;
        if (this.timerSimulacion != null) {
            this.timerSimulacion.stop();
        }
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
            if (this.controlRed != null && this.controlRed.isServidor()) {
                this.controlRed.enviarMensaje(accion -> accion, "ACCION_PARTIDO:TURNO_RIVAL:false");
            }
        }
    }
    
    /**
     * Arranca el Game Loop (el bucle principal del partido). Funciona con un
     * Timer que se dispara cada 40 milisegundos. En cada "tick": 1. Mueve a los
     * jugadores en la cancha. 2. Le avisa a la vista que redibuje. 3. Si somos
     * el servidor, manda las posiciones por red. Además, cada 25 ticks (1
     * minuto en el juego), tira unos dados virtuales (15% de chance) para ver
     * si salta un momento clave aleatorio.
     */
    public void empezarPartido() {
        if (this.controlRed != null && !this.controlRed.isServidor()) {
            this.enSimu = true;
            return;
        }
        if (this.enSimu) {
            return;
        }
        this.enSimu = true;

        if (this.timerSimulacion != null && this.timerSimulacion.isRunning()) {
            this.timerSimulacion.stop();
        }

        int ticksParaUnMinuto = 25;
        final int[] contadorTicks = {0};

        this.timerSimulacion = new Timer(40, e -> {
            if (!this.enSimu) {
                this.timerSimulacion.stop();
                return;
            } else if (this.minuto > 90) {
                this.enviarEstadoRed();
                
                this.timerSimulacion.stop();
                this.ventana.finalizarPartido(miEquipo);
                return;
            }
            this.simularMovimientoCancha();
            this.notificarCambioEstado();
            this.enviarEstadoRed();
            contadorTicks[0]++;
            if (contadorTicks[0] >= ticksParaUnMinuto) {
                this.minuto++;
                contadorTicks[0] = 0;
                
                if (this.random.nextInt(100) < 15) {
                    this.momentoClave();
                }
                
            }
        });
        this.timerSimulacion.start();
    }
    
    /**
     * Procesa la decisión que tomamos en un momento clave (Pase, Regate o
     * Disparos). Detiene el reloj de la cuenta regresiva, calcula
     * matemáticamente si la acción tuvo éxito usando los stats de los
     * futbolistas, actualiza el marcador si hubo gol, avisa al rival por la red
     * y finalmente reanuda el partido.
     *
     * @param jugada La acción que el usuario eligió apretando el botón en la
     * interfaz.
     */
    public void ejecutarJugada(TipoJugada jugada) {
        this.cuentaRegresiva.stop();
        boolean exito = false;
        switch (jugada) {
            case PASE -> {
                exito = Acciones.PASE.ejecutar(this.atacante, this.defensa);
                this.reanudarSimulacion(exito);
                this.ventana.mostrarMensajeAccion(exito ? "Excelente Pase!" : "Pase Interceptado!");
            } case REGATE -> {
                exito = Acciones.REGATE.ejecutar(this.atacante, this.defensa);
                this.reanudarSimulacion(exito);
                this.ventana.mostrarMensajeAccion(exito ? "Regate exitoso!" : "Balón robado!");
            } case DISPARO_LEJOS -> {
                exito = Acciones.DISPARO_LEJOS.ejecutar(this.atacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.notificarCambioEstado();
                this.reanudarSimulacion(false);
                this.ventana.mostrarMensajeAccion(exito ? "Golazoooo!" : "Atajadón del portero!");
            } case DISPARO_CERCA -> {
                exito = Acciones.DISPARO_CERCA.ejecutar(this.atacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.notificarCambioEstado();
                this.reanudarSimulacion(false);
                this.ventana.mostrarMensajeAccion(exito ? "GOOOOOOOOL!" : "Que tremenda atajada!");
            } case DISPARO_MEDIO -> {
                exito = Acciones.DISPARO_MEDIO.ejecutar(this.atacante, this.porteroRival);
                if (exito) this.golesMis++;
                this.notificarCambioEstado();
                this.reanudarSimulacion(false);
                this.ventana.mostrarMensajeAccion(exito ? "Que golazoooooo!" : "Tapada del porteroooo!");
            }
        }
        if (this.controlRed != null) {
            String comando = "ACCION_PARTIDO:" + jugada.name() + ":" + exito;
            this.controlRed.enviarMensaje(accion -> accion, comando);
        }
    }
    
    public void mostrarMensajeVisual(String mensaje) {
        if (this.ventana != null) {
            this.ventana.mostrarMensajeAccion(mensaje);
        }
    }
    
    public void agregarSujeto(PartidoObserver ob) {
        if (ob != null) {
            this.listaSujetos.add(ob);
        }
    }
    
    public void momentoClaveRival(String nombreAtacante, String nombreDefensa) {
        this.enSimu = false;
        
        if (this.timerSimulacion != null) {
            this.timerSimulacion.stop();
        }
        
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
        
        this.tiempoRestante = this.TIEMPO_MAX;
        this.cuentaRegresiva.start();
    }
    
    public void notificarCambioEstado() {
        if (this.listaSujetos.isEmpty()) {
            return;
        }
        EstadoPartido estado = new EstadoPartido();
        estado.setMinuto(this.minuto);
        estado.setGolesMis(this.golesMis);
        estado.setGolesRival(this.golesRival);
        estado.setMiPortero(new Coord(this.posMiPortero.getX(),this.posMiPortero.getY()));
        estado.setMiDefensaDer(new Coord(this.posMiDefD.getX(),this.posMiDefD.getY()));
        estado.setMiDefensaIzq(new Coord(this.posMiDefI.getX(), this.posMiDefI.getY()));
        estado.setMiDelanteroIzq(new Coord(this.posMiDelI.getX(), this.posMiDelI.getY()));
        estado.setMiDelanteroDer(new Coord(this.posMiDelD.getX(), this.posMiDelD.getY()));
        estado.setRivalPortero(new Coord(this.posRivalPortero.getX(), this.posRivalPortero.getY()));
        estado.setRivalDefensaIzq(new Coord(this.posRivalDefI.getX(), this.posRivalDefI.getY()));
        estado.setRivalDefensaDer(new Coord(this.posRivalDefD.getX(), this.posRivalDefD.getY()));
        estado.setRivalDelanteroIzq(new Coord(this.posRivalDelI.getX(), this.posRivalDelI.getY()));
        estado.setRivalDelanteroDer(new Coord(this.posRivalDelD.getX(), this.posRivalDelD.getY()));
        estado.setBalon(new Coord(this.posBalon.getX(), this.posBalon.getY()));
        for (PartidoObserver ob:this.listaSujetos) {
            ob.notificarCambioEstado(estado);
        }
    }
    
    public void setPosicionesInicialesMiEquipo(Coord por, Coord dfi, Coord dfd, Coord dli, Coord dld) {
        this.posMiPortero = por;
        this.posMiDefI = dfi;
        this.posMiDefD = dfd;
        this.posMiDelI = dli;
        this.posMiDelD = dld;
    }

    public void setPosicionesInicialesRival(Coord por, Coord dfi, Coord dfd, Coord dli, Coord dld) {
        this.posRivalPortero = por;
        this.posRivalDefI = dfi;
        this.posRivalDefD = dfd;
        this.posRivalDelI = dli;
        this.posRivalDelD = dld;
    }

    public void setPosicionInicialBalon(Coord balon) {
        this.posBalon = balon;
    }
    
    private void moverHacia(Coord actual, int targetX, int targetY, double velocidad) {
        double dx = targetX - actual.getX();
        double dy = targetY - actual.getY();
        double distancia = Math.sqrt(dx * dx + dy * dy);
        if (distancia > velocidad) {
            actual.setX(actual.getX() + (int)Math.round((dx / distancia) * velocidad));
            actual.setY(actual.getY() + (int)Math.round((dy / distancia) * velocidad));
        } else {
            actual.setX(targetX);
            actual.setY(targetY);
        }
    }
    
    
    /**
     * Es el motor de inteligencia artificial básica. Calcula hacia dónde deben
     * correr los 10 jugadores y el balón en cada frame. Si tenemos la posesión,
     * nuestros jugadores avanzan hacia la portería rival; si no, retroceden a
     * defender sus zonas.
     */
    private void simularMovimientoCancha() {
        double velJugador = 4.0;
        double velBalon = 6.0;

        if (this.posesionBalon) {
            moverHacia(this.posMiPortero, 30, 150, velJugador);
            moverHacia(this.posMiDefI, 180, 80, velJugador);
            moverHacia(this.posMiDefD, 180, 220, velJugador);
            moverHacia(this.posMiDelI, 440, 100, velJugador);
            moverHacia(this.posMiDelD, 440, 200, velJugador);

            moverHacia(this.posRivalPortero, 510, 150, velJugador);
            moverHacia(this.posRivalDefI, 440, 120, velJugador);
            moverHacia(this.posRivalDefD, 440, 180, velJugador);
            moverHacia(this.posRivalDelI, 320, 90, velJugador);
            moverHacia(this.posRivalDelD, 320, 210, velJugador);

            moverHacia(this.posBalon, this.posMiDelD.getX() + 12, this.posMiDelD.getY() + 4, velBalon);
        } else {
            moverHacia(this.posMiPortero, 30, 150, velJugador);
            moverHacia(this.posMiDefI, 100, 120, velJugador);
            moverHacia(this.posMiDefD, 100, 180, velJugador);
            moverHacia(this.posMiDelI, 220, 90, velJugador);
            moverHacia(this.posMiDelD, 220, 210, velJugador);

            moverHacia(this.posRivalPortero, 510, 150, velJugador);
            moverHacia(this.posRivalDefI, 360, 80, velJugador);
            moverHacia(this.posRivalDefD, 360, 220, velJugador);
            moverHacia(this.posRivalDelI, 100, 100, velJugador);
            moverHacia(this.posRivalDelD, 100, 200, velJugador);

            moverHacia(this.posBalon, this.posRivalDelI.getX() - 12, this.posRivalDelI.getY() + 4, velBalon);
        }

        if (this.posBalon.getX() >= 450) {
            this.posesionBalon = false;
        } else if (this.posBalon.getX() <= 90) {
            this.posesionBalon = true;
        }

        if (this.posBalon.getX() < 30) {
            this.posBalon.setX(30);
        }
        if (this.posBalon.getX() > 510) {
            this.posBalon.setX(510);
        }
    }   
    
    private void enviarEstadoRed() {
        if (this.controlRed != null && this.controlRed.isServidor()) {
            String cmd = "SYNC_ESTADO:" + minuto + ":" + golesMis + ":" + golesRival + ":" + posesionBalon + ":"
                    + posMiPortero.getX() + "," + posMiPortero.getY() + ":"
                    + posMiDefI.getX() + "," + posMiDefI.getY() + ":"
                    + posMiDefD.getX() + "," + posMiDefD.getY() + ":"
                    + posMiDelI.getX() + "," + posMiDelI.getY() + ":"
                    + posMiDelD.getX() + "," + posMiDelD.getY() + ":"
                    + posRivalPortero.getX() + "," + posRivalPortero.getY() + ":"
                    + posRivalDefI.getX() + "," + posRivalDefI.getY() + ":"
                    + posRivalDefD.getX() + "," + posRivalDefD.getY() + ":"
                    + posRivalDelI.getX() + "," + posRivalDelI.getY() + ":"
                    + posRivalDelD.getX() + "," + posRivalDelD.getY() + ":"
                    + posBalon.getX() + "," + posBalon.getY();
            this.controlRed.enviarMensaje(accion -> accion, cmd);
        }
    }
    
    /**
     * Sincroniza la partida del Cliente leyendo el paquete de datos del
     * Servidor. Aquí ocurre el "efecto espejo": como el servidor siempre ataca
     * hacia la derecha, el cliente toma las coordenadas (X) y se las resta al
     * ancho total de la cancha (W = 540). Así logramos que cada jugador se vea
     * a sí mismo atacando de izquierda a derecha en su pantalla.
     *
     * @param partes El mensaje de red ya dividido, que contiene el minuto,
     * goles y posiciones.
     */
    public void recibirEstadoRed(String[] partes) {
        this.minuto = Integer.parseInt(partes[1]);
        this.golesMis = Integer.parseInt(partes[3]); 
        this.golesRival = Integer.parseInt(partes[2]); 
        this.posesionBalon = !Boolean.parseBoolean(partes[4]); 

        int W = 540;

        Coord sMiPortero = parseCoord(partes[5]);
        Coord sMiDefI = parseCoord(partes[6]);
        Coord sMiDefD = parseCoord(partes[7]);
        Coord sMiDelI = parseCoord(partes[8]);
        Coord sMiDelD = parseCoord(partes[9]);

        Coord sRivalPortero = parseCoord(partes[10]);
        Coord sRivalDefI = parseCoord(partes[11]);
        Coord sRivalDefD = parseCoord(partes[12]);
        Coord sRivalDelI = parseCoord(partes[13]);
        Coord sRivalDelD = parseCoord(partes[14]);

        Coord sBalon = parseCoord(partes[15]);

        this.posRivalPortero = new Coord(W - sMiPortero.getX(), sMiPortero.getY());
        this.posRivalDefI = new Coord(W - sMiDefD.getX(), sMiDefD.getY()); 
        this.posRivalDefD = new Coord(W - sMiDefI.getX(), sMiDefI.getY()); 
        this.posRivalDelI = new Coord(W - sMiDelD.getX(), sMiDelD.getY()); 
        this.posRivalDelD = new Coord(W - sMiDelI.getX(), sMiDelI.getY()); 

        this.posMiPortero = new Coord(W - sRivalPortero.getX(), sRivalPortero.getY());
        this.posMiDefI = new Coord(W - sRivalDefD.getX(), sRivalDefD.getY()); 
        this.posMiDefD = new Coord(W - sRivalDefI.getX(), sRivalDefI.getY()); 
        this.posMiDelI = new Coord(W - sRivalDelD.getX(), sRivalDelD.getY()); 
        this.posMiDelD = new Coord(W - sRivalDelI.getX(), sRivalDelI.getY()); 

        this.posBalon = new Coord(W - sBalon.getX(), sBalon.getY());

        this.notificarCambioEstado();
        
        if (this.minuto > 90) {
            this.ventana.finalizarPartido(miEquipo);
        }
    }
    
    private Coord parseCoord(String str) {
        String[] xy = str.split(",");
        return new Coord(Integer.parseInt(xy[0]), Integer.parseInt(xy[1]));
    }

    public void notificarMomentoClave(){
        if (this.listaSujetos != null) {
            for (PartidoObserver ob: this.listaSujetos) {
                ob.notificarMomentoClave(this.posesionBalon);
            }
        }
    }
    
    public void notificarTiempoRestante(int tiempo) {
        if (this.listaSujetos != null) {
            for (PartidoObserver ob: this.listaSujetos) {
                ob.notificarTiempoRestante(this.tiempoRestante);
            }
        }
    }
    
    
    
    /**
     * Limpia el estado de "momento clave" y vuelve a encender el motor físico.
     * Se asegura de apagar cualquier cuenta regresiva que haya quedado
     * corriendo para evitar bugs visuales con la barra de progreso, y reinicia
     * el bucle de 40ms.
     *
     * @param tengoBalon true si logramos conservar la pelota tras la jugada,
     * false si la perdimos.
     */
    public void reanudarSimulacion(boolean tengoBalon) {
        if (this.cuentaRegresiva != null && this.cuentaRegresiva.isRunning()) {
            this.cuentaRegresiva.stop();
        }
        
        this.posesionBalon = tengoBalon;
        this.enSimu = false;
        if (this.timerSimulacion != null) {
            this.timerSimulacion.stop();
        }
        
        this.notificarTiempoRestante(0);
        this.ventana.ocultarBarra();
        this.empezarPartido();
    }
    
    /**
     * Ayudante que decide qué tipo de tiro a puerta se va a hacer basándose
     * exclusivamente en la coordenada X (distancia) en la que está el balón.
     * Evita que se pueda hacer un "Disparo Cerca" desde la mitad de la cancha.
     *
     * @return El tipo de jugada (LEJOS, MEDIO o CERCA) correspondiente a la
     * zona.
     */
    public TipoJugada calcularDisparoPorDistancia() {
        if (this.posBalon == null) {
            return TipoJugada.DISPARO_LEJOS;
        }
        
        int xBalon = this.posBalon.getX();
        
        if (xBalon >= 350) {
            return TipoJugada.DISPARO_CERCA;
        } else if (xBalon >= 200) {
            return TipoJugada.DISPARO_MEDIO;
        } else {
            return TipoJugada.DISPARO_LEJOS;
        }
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

    public boolean isPosesionBalon() {
        return posesionBalon;
    }
    
    
}