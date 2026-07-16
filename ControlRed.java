package Red;

import Entidades.Futbolista;
import Interfaces.VentanaRegistro;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import LOGICA.Mercado;
import LOGICA.MotorJuego;
import java.util.List;
import java.util.ArrayList;
import Data.Paises;

public class ControlRed {
    private Socket socket;
    private PrintWriter salida;
    private BufferedReader entrada;
    private boolean conectado;
    private Mercado mercado;
    private MotorJuego motor;
    private List<RedObserver> sujetos = new ArrayList<>();
    private List<Futbolista> equipoRival = new ArrayList<>();
    private Paises paisRival;
    private boolean servidor = false;
    
    public ControlRed() {
        this.conectado = false;
        this.mercado = LOGICA.Mercado.getInstancia();
    }
    
    public void configurarRed() throws IOException {
        this.entrada = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        this.salida = new PrintWriter(this.socket.getOutputStream(), true);
        this.conectado = true;
        this.escuchar();
    }
    
    public void iniciarServidor(int puerto, javax.swing.JFrame ventanaConexion) {
        new Thread(() -> {
            try {
                System.out.println("Esperando al jugador 2,   Puerto: " + puerto);
                ServerSocket servidor = new ServerSocket(puerto);
                this.socket = servidor.accept();
                this.configurarRed();
                System.out.println("Jugador 2 Conectado");
                this.servidor = true;
                java.awt.EventQueue.invokeLater(() -> {
                    ventanaConexion.dispose();
                    new VentanaRegistro(this).setVisible(true);
                });
            } catch (IOException e) {
                System.err.println("Error del servidor.");
            }
        }).start();
    }
    
    public void conectarCliente(String ip, int puerto, javax.swing.JFrame ventanaConexion) {
        new Thread(() -> {
            try {
                System.out.println("Conectando al servidor: ip:" + ip + " puerto: " + puerto);
                this.socket = new Socket(ip, puerto);
                this.configurarRed();
                System.out.println("Conectado exitosamente");
                java.awt.EventQueue.invokeLater(() -> {
                    ventanaConexion.dispose();
                    new VentanaRegistro(this).setVisible(true);
                });
            } catch (IOException e) {
                System.out.println("Error al conectarse al servidor");
            }
        }).start();
    }
    
    public void ProcesarComando(String comando) {
        if (comando != null) {
            System.out.println("RECIBIENDO POR RED: " + comando);
            String[] partes = comando.split(":");
            String accion = partes[0];
            switch(accion) {
                case ("REGISTRAR_DT") -> {
                    this.notificarDtRegistrado();
                } case ("RESERVAR_PAIS") -> {
                    this.paisRival = Paises.valueOf(partes[1]);
                    this.notificarPaisListo();
                } case ("MERCADO_COMPRA") -> {
                    String nombre = partes[1];
                    this.mercado.eliminarNombre(nombre);
                    this.notificarCompra(nombre);
                } case ("JUGADOR_LISTO") -> {
                    this.notificarDtListo();
                } case ("SYNC_ESTADO") -> {
                    if (!this.servidor && this.motor != null) {
                        this.motor.recibirEstadoRed(partes);
                    }
                } case ("ENVIAR_ALINEACION") -> {
                    if (partes.length > 1) {
                        this.equipoRival.clear();
                        String[] bloque = partes[1].split(";");
                        for (String n : bloque) {
                            String[] dato = n.split(",");
                            String pos = dato[0];
                            String nombre = dato[1];
                            Futbolista f = this.mercado.buscarNombre(nombre);
                            if (f != null) {
                                this.equipoRival.add(f);
                            } else {
                                System.err.println("No se encontró en el mercado al jugador rival: " + nombre);
                            }
                        }
                        for (RedObserver r : this.sujetos) {
                            r.notificarAlineacion();
                        }
                    }
                    this.notificarAlineacionLista();
                } case ("ACCION_PARTIDO") -> {
                    String tipoAccion = partes[1];
                    boolean resultado = Boolean.parseBoolean(partes[2]);
                    switch (tipoAccion) {
                        case ("TIEMPO_AGOTADO") -> {
                            this.motor.reanudarSimulacion(true);
                        } case ("PASE") -> {
                            if (resultado) {
                                this.motor.reanudarSimulacion(false);
                            } else {
                                this.motor.reanudarSimulacion(true);
                            }
                        } case ("REGATE") -> {
                            if (resultado) {
                                this.motor.reanudarSimulacion(false);
                            } else {
                                this.motor.reanudarSimulacion(true);
                            } 
                        } case ("DISPARO_LEJOS"),("DISPARO_CERCA"),("DISPARO_MEDIO") -> {
                            if (resultado) {
                                this.motor.setGolesRival(this.motor.getGolesRival()+1);
                                this.motor.notificarCambioEstado();
                                this.motor.reanudarSimulacion(true);
                            } else {
                                this.motor.reanudarSimulacion(true);
                            }
                        } case ("INICIAR_DUELO") -> {
                            String atacante = partes[2];
                            String defensor = partes[3];
                            this.motor.momentoClaveRival(atacante, defensor);
                        }
                    }
                } case ("CONFIGURAR_SAQUE") -> {
                    boolean saqueServidor = Boolean.parseBoolean(partes[1]);
                    boolean empiezoSacando = !saqueServidor;
                    for (RedObserver ob: this.sujetos) {
                        ob.notificarSaque(empiezoSacando);
                    }
                }
            }
        }
    }
    
    public void escuchar() {
        new Thread(() -> {
            try {
                String textoRecibido = this.entrada.readLine();
                while ((this.conectado) && (textoRecibido != null)) {
                    this.ProcesarComando(textoRecibido);
                    textoRecibido = this.entrada.readLine();
                }
            } catch (IOException ex) {
                System.err.println("Error, Jugador desconectado. ");
                this.conectado = false;
            }
        }).start();
    }
    
    public void agregarSujeto(RedObserver ob) {
        if (ob != null) {
            this.sujetos.add(ob);
        }
    }
    
    public void notificarDtListo() {
        if (!this.sujetos.isEmpty()) {
            for (RedObserver ob:this.sujetos) {
                ob.notificarRivalListo();
            }
        }
    }
    
    public void notificarPaisListo() {
        if (!this.sujetos.isEmpty()) {
            for (RedObserver ob:this.sujetos) {
                ob.notificarPaisReservado();
            }
        }
    }
    
    public void notificarAlineacionLista() {
        if (!this.sujetos.isEmpty()) {
            for (RedObserver ob:this.sujetos) {
                ob.notificarAlineacion();
            }
        }
    }
    
    public void notificarCompra(String nombre) {
        if (!this.sujetos.isEmpty()) {
            for(RedObserver ob:this.sujetos) {
                ob.notificarCompra(nombre);
            }
        }
    }
    
    public void notificarDtRegistrado() {
        if(!this.sujetos.isEmpty()) {
            for(RedObserver ob:this.sujetos) {
                ob.notificarDtRegistrado();
            }
        }
    }
    
    public void enviarMensaje(ComandoRed ob, String accion) {
        if (this.conectado && (this.salida != null)) {
            String comando = ob.generarComando(accion);
            this.salida.println(comando);
        } else {
            System.err.println("Error, rival desconectado");
        }
    }

    public void setMotor(MotorJuego motor) {
        this.motor = motor;
    }

    public List<Futbolista> getEquipoRival() {
        return equipoRival;
    }

    public boolean isConectado() {
        return conectado;
    }

    public Paises getPaisRival() {
        return paisRival;
    }

    public boolean isServidor() {
        return servidor;
    }
}