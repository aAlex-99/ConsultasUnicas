package com.ajg.ConsultasUnicas;

import java.util.Collection;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ajg.ConsultasUnicas.models.Persona;
import com.ajg.ConsultasUnicas.service.GuardarResultado;
import com.ajg.ConsultasUnicas.service.ProcesadorCSV;
import com.ajg.ConsultasUnicas.utils.Log;

@SpringBootApplication
public class ConsultasUnicasApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsultasUnicasApplication.class, args);
    }

    @Bean
    CommandLineRunner ejecutarProceso() {
        return args -> {

            long inicio = System.currentTimeMillis();

            Log.info("INICIANDO PROCESO BATCH");

            try {

                ProcesadorCSV procesador =
                        new ProcesadorCSV();

                Collection<Persona> personas =
                        procesador.procesar();

                GuardarResultado escritor =
                        new GuardarResultado();

                escritor.escribir(personas);

                long fin = System.currentTimeMillis();

                Log.info("PROCESO FINALIZADO");
                Log.info("Tiempo total: "
                        + (fin - inicio) + " ms");

            } catch (Exception e) {

                Log.error("Fallo el proceso", e);
            }

        };
    }
}
