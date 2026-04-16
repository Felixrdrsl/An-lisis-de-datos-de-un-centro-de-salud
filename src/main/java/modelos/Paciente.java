package modelos;

import java.time.LocalDate;

public class Paciente {


    private long id = 0;
    private String nombre;
    private int edad;
    private String sexo;
    private String municipio;
    private String especialidad;
    private LocalDate fechaConsulta;
    private int tiempoEsperaMin;
    private boolean derivado;

    public Paciente(long id, String nombre, int edad, String sexo, String municipio,
                    String especialidad, LocalDate fechaConsulta, int tiempoEsperaMin, boolean derivado) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.municipio = municipio;
        this.especialidad = especialidad;
        this.fechaConsulta = fechaConsulta;
        this.tiempoEsperaMin = tiempoEsperaMin;
        this.derivado = derivado;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public LocalDate getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(LocalDate fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public int getTiempoEsperaMin() {
        return tiempoEsperaMin;
    }

    public void setTiempoEsperaMin(int tiempoEsperaMin) {
        this.tiempoEsperaMin = tiempoEsperaMin;
    }

    public boolean isDerivado() {
        return derivado;
    }

    public void setDerivado(boolean derivado) {
        this.derivado = derivado;
    }




    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("ID: ");
        sb.append(id);
        sb.append(" | ").append(nombre);
        sb.append(" | ").append(edad);
        sb.append(" | ").append(sexo);
        sb.append(" | ").append(municipio);
        sb.append(" | ").append(especialidad);
        sb.append(" | ").append(fechaConsulta);
        sb.append(" | ").append(" Espera: ").append(tiempoEsperaMin);
        sb.append(" | ").append(" Derivado: ").append(derivado);
        return sb.toString();
    }



}
