package app;

import modelos.Paciente;
import servicios.ConsultasPaciente;
import utilidades.CsvLoader;

import javax.swing.*;
import java.io.IOException;
import java.util.List;

public class Main {

    static void main() throws IOException {

        List<Paciente> pacientes = CsvLoader.cargarPacientes("src/main/resources/pacientes.csv");

        ConsultasPaciente consPaciente = new ConsultasPaciente(pacientes);

        IO.println("=== 1. Pacientes mayores de 60 años ===");
        //consPaciente.mostrarPacienteMayor60().stream().forEach(IO::println);

        IO.println("=== 2. lista de pacientes que han sido derivados, ordenados alfabéticamente por nombre ===");
        //consPaciente.listaDerivadoEnAlfabetico().forEach(IO::println);

        IO.println("=== 3. Obtener los nombres de los pacientes atendidos en Cardiología , sin repeticiones===");
        //consPaciente.pacientesAtendidosCardSinRepetir().forEach(IO::println);

        IO.println("=== 4. Buscar el primer paciente registrado del municipio Sevilla===");
        //consPaciente.primerPacienteSevilla().stream().forEach(IO::println);

        IO.println("=== 5. Mostrar los 10 pacientes con mayor tiempo de espera, de mayor a menor. ===");
        //consPaciente.mostrar10PrimerosMayorEspera().forEach(IO::println);

        IO.println("=== 6. Calcular el tiempo de espera medio de todos los pacientes. ===");
        //consPaciente.tiempoEsperaMediaPacientes().stream().forEach(IO::println);

        IO.println("=== 7. Calcular el tiempo de espera medio de todos los pacientes. ===");
        consPaciente.getEstadisticasPacientesI();

        IO.println("=== 8. Crear un mapa donde la clave sea la especialidad y el valor sea el número de consultas " +
                "realizadas de esa especialidad. ===");
        consPaciente.getMapaEspecialidades().forEach(IO::println);










    }
}
