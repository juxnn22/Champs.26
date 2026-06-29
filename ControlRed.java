package Red;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import LOGICA.Mercado;
import LOGICA.MotorJuego;

public class ControlRed {
    private Socket socket;
    private PrintWriter salida;
    private BufferedReader entrada;
    private boolean conectado;
    private Mercado mercado;
    private MotorJuego motor;
    
    public ControlRed(Mercado mercado) {
        this.conectado= false;
        this.mercado = mercado;
    }
    
    
    public void configurarRed() throws IOException {
        this.entrada = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        this.salida = new PrintWriter(this.socket.getOutputStream(),  true);
        this.conectado = true;
        
        this.escuchar();
    }
    
    public void iniciarServidor(int puerto) {
        new Thread(() -> {
            try {
                System.out.println("Esperando al jugador 2,   Puerto: " + puerto);
                ServerSocket servidor = new ServerSocket(puerto);
                this.socket = servidor.accept();
                this.configurarRed();
                System.out.println("Jugador 2 Conectado");
            } catch (IOException e) {
                System.err.println("Error del servidor.");
            }
        }
        ).start();
    }
    
    public void conectarCliente(String ip, int puerto) {
        new Thread(() -> {
            try {
                System.out.println("Conectando al servidor: ip:" + ip + " puerto: " + puerto);
                this.socket = new Socket(ip,puerto);
                this.configurarRed();
                System.out.println("Conectado exitosamente");
            } catch (IOException e) {
                System.out.println("Error al conectarse al servidor");
            }
        }
        ).start();
    }
    
    public void ProcesarComando(String comando) {
        if (comando != null) {
            System.out.println("RECIBIENDO POR RED: " + comando);
            String[] partes = comando.split(":");
            String accion = partes[0];
            switch(accion) {
                case ("REGISTRAR_DT") -> {
                    
                } case ("RESERVAR_PAIS") -> {
                    
                } case ("MERCADO_COMPRA") -> {
                    String nombre = partes[1];
                    this.mercado.eliminarNombre(nombre);
                } case ("JUGADOR_LISTO") -> {
                    
                } case ("ENVIAR_ALINEACION") -> {
                    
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
                                this.motor.reanudarSimulacion(true);
                            } else {
                                this.motor.reanudarSimulacion(true);
                            }
                        }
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
        }
        ).start();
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
    
}