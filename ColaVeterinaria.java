/**
 * Estructura de datos lineal tipo Cola (FIFO) acotada a una capacidad máxima de 10 mascotas.
 */
public class ColaVeterinaria {
    public static final int CAPACIDAD_MAXIMA = 10;
    private Mascota[] elementos;
    private int frente;
    private int fin;
    private int cantidad;
    private boolean turnosAsignados;

    public ColaVeterinaria() {
        this.elementos = new Mascota[CAPACIDAD_MAXIMA];
        this.frente = 0;
        this.fin = -1;
        this.cantidad = 0;
        this.turnosAsignados = false;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == CAPACIDAD_MAXIMA;
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean isTurnosAsignados() {
        return turnosAsignados;
    }

    /**
     * Inserta una mascota al final de la cola (operación Enqueue).
     */
    public boolean registrarMascota(Mascota mascota) {
        if (estaLlena() || mascota == null) {
            return false;
        }
        fin = (fin + 1) % CAPACIDAD_MAXIMA;
        elementos[fin] = mascota;
        cantidad++;
        return true;
    }

    /**
     * Asigna los turnos del 1 al 10 en estricto orden de llegada una vez
     * completado el registro de los 10 pacientes diarios.
     */
    public boolean registrarTurnosDiarios() {
        if (!estaLlena()) {
            return false;
        }
        for (int i = 0; i < cantidad; i++) {
            int indiceReal = (frente + i) % CAPACIDAD_MAXIMA;
            elementos[indiceReal].setNumeroTurno(i + 1);
        }
        turnosAsignados = true;
        return true;
    }

    /**
     * Extrae y retorna la mascota ubicada al frente de la cola (operación Dequeue).
     */
    public Mascota atenderSiguiente() {
        if (estaVacia()) {
            return null;
        }
        Mascota atendida = elementos[frente];
        elementos[frente] = null;
        frente = (frente + 1) % CAPACIDAD_MAXIMA;
        cantidad--;
        return atendida;
    }

    /**
     * Consulta la mascota al frente de la cola sin extraerla (operación Peek).
     */
    public Mascota verFrente() {
        if (estaVacia()) {
            return null;
        }
        return elementos[frente];
    }

    /**
     * Retorna un arreglo ordenado desde el frente hasta el final de la cola.
     */
    public Mascota[] obtenerMascotasEnCola() {
        Mascota[] listaOrdenada = new Mascota[cantidad];
        for (int i = 0; i < cantidad; i++) {
            int indiceReal = (frente + i) % CAPACIDAD_MAXIMA;
            listaOrdenada[i] = elementos[indiceReal];
        }
        return listaOrdenada;
    }
}
