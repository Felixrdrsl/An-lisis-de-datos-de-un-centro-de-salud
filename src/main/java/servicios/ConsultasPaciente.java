package servicios;

import modelos.Paciente;

import java.lang.management.MonitorInfo;
import java.security.PublicKey;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

public class ConsultasPaciente {
    private List<Paciente> pacientes;

    public ConsultasPaciente(List<Paciente> pacientes) {
        this.pacientes = pacientes;
    }

    /**
     * 1. Mostrar los pacientes con edad superior a 60 años, ordenados de mayor a menor edad.
     */
    public List<Paciente> mostrarPacienteMayor60(){
        return pacientes.stream()
                .filter(p-> p.getEdad() > 60)
                .sorted(Comparator.comparing(Paciente::getEdad))
                .toList();
    }

    /**
     * 2. Obtener la lista de pacientes que han sido derivados, ordenados alfabéticamente por nombre
     */
    public List<Paciente> listaDerivadoEnAlfabetico(){
            return pacientes.stream()
                    .filter(p-> p.isDerivado() == true)
                    .sorted(Comparator.comparing(Paciente::getNombre))
                    .toList();

    }

    /**
     * 3. Obtener los nombres de los pacientes atendidos en Cardiología , sin repeticiones
     */

    public List<String> pacientesAtendidosCardSinRepetir(){
        return pacientes.stream()
                .filter(p -> p.getEspecialidad().equals("Cardiología"))
                .map(Paciente::getNombre)
                .distinct()
                .toList();
    }

    /**
     * 4. Buscar el primer paciente registrado del municipio Sevilla .
     */
    public Optional<Paciente> primerPacienteSevilla(){
        return pacientes.stream()
                .filter(p-> p.getMunicipio().equals("Sevilla"))
                .findFirst();
    }
    /**
     * 5. Mostrar los 10 pacientes con mayor tiempo de espera, de mayor a menor.
     */
    public List<Paciente> mostrar10PrimerosMayorEspera(){
        return pacientes.stream()
                .sorted(Comparator.comparing(Paciente::getTiempoEsperaMin))
                .limit(10)
                .toList();
    }
    /**
     * 6. Calcular el tiempo de espera medio de todos los pacientes.
     */
    public OptionalDouble tiempoEsperaMediaPacientes(){
        return pacientes.stream()
                .mapToInt(Paciente::getTiempoEsperaMin)
                .average();
    }
    /**
     * 7. Obtener las siguientes estadísticas sobre la edad de los pacientes:
     * Media
     * Edad mínima
     * Edad máxima
     * Total de registros
     */
    public IntSummaryStatistics getEstadisticasPacientesI(){
        return pacientes.stream()
                .mapToInt(p-> p.getEdad())
                .summaryStatistics();
    }

    /**
     *8. Crear un mapa donde la clave sea la especialidad y el valor sea el número de consultas
     * realizadas de esa especialidad.
     */
    public Map<String,Long> getMapaEspecialidades(){
        return pacientes.stream()
                .collect(Collectors.groupingBy(Paciente::getEspecialidad,Collectors.counting()));
    }

    /**
     * 9. Crear un mapa donde la clave sea el municipio y el valor sea el número de pacientes atendidos
     * en ese municipio.
     * collect , groupingBy , counting
     */
    public Map<String,Long> getMapaPacientesPorMunicipio(){
        return pacientes.stream()
                .collect(Collectors.groupingBy(Paciente::getMunicipio, Collectors.counting()));
    }

    /**
     * 10. Obtener el tiempo de espera medio de cada especialidad.
     * Streams a usar: collect , groupingBy , averagingInt
     */
    public Map<String, Double> getMediaDeCadaEspecialidad(){
        return pacientes.stream()
                .collect(Collectors.groupingBy(Paciente::getEspecialidad,
                        Collectors.averagingDouble(Paciente::getTiempoEsperaMin)));
    }

    /**
     * 11. Crear un mapa con el número de pacientes derivados agrupados por especialidad.
     * Streams a usar: filter , collect , groupingBy , counting
     */

    public Map<String, Long> getNumeroPacientesPorEspecialidad(){
        return pacientes.stream()
                .filter(p-> p.isDerivado() == true)
                .collect(Collectors.groupingBy(Paciente:: getEspecialidad, Collectors.counting()));
    }

    /**
     * 12. Crear un mapa donde la clave sea el mes de consulta (valor numérico del 1 al 12) y el valor sea
     * el número de consultas de ese mes.
     * Streams a usar: collect , groupingBy , counting
     */
    public Map<Month, Long> getClaveMesYNumeroConsultas(){
        return pacientes.stream()
                .collect(Collectors.groupingBy(p-> p.getFechaConsulta().getMonth(), Collectors.counting()));
    }
    /**
     * 13. Obtener la especialidad que más pacientes ha derivado.
     * Streams a usar: filter , collect , groupingBy , counting , max
     */

    public Map<String, Long> getEspecialidadMasPacientesDerivados(){
        return pacientes.stream()
                .filter(p-> p.isDerivado() == true)
                .collect(Collectors.groupingBy(Paciente::getEspecialidad, Collectors.counting()));
       // getNumeroPacientesPorEspecialidad().entrySet().stream().max(Map.Entry.comparingByValue());
    }
    /**
     * 14. Verificar si todos los pacientes atendidos en Pediatría tienen menos de 15 años.
     * Streams a usar: filter , allMatch
     */
    public Boolean getPacientesAtendidosPediatria(){
        return pacientes.stream()
                .filter(p-> p.getFechaConsulta().equals("Pediatria"))
                .allMatch(p-> p.getEdad() < 15);
    }
    /**
     * 15.Calcular qué porcentaje del total de pacientes han sido derivados a otro especialista.
     * Streams a usar: filter , count
     */

    public Long getPorcentajeTotalPacientesDerivados(){
        return pacientes.stream()
                .filter(p-> p.isDerivado()== true)
                .count();
    }




}
