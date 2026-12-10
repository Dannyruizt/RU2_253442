public class Mascota {
    private String nombre;
    private String especie;
    private String propietario;
    private int numeroTurno;

    public Mascota(String nombre, String especie, String propietario) {
        this.nombre = nombre;
        this.especie = especie;
        this.propietario = propietario;
        this.numeroTurno = 0; // Se asigna al completar los 10 registros diarios
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getPropietario() {
        return propietario;
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public void setNumeroTurno(int numeroTurno) {
        this.numeroTurno = numeroTurno;
    }

    @Override
    public String toString() {
        String estadoTurno = (numeroTurno > 0) ? "Turno #" + numeroTurno : "Sin turno asignado";
        return String.format("[%s] Mascota: %-12s | Especie: %-10s | Dueño: %s",
                estadoTurno, nombre, especie, propietario);
    }
}
