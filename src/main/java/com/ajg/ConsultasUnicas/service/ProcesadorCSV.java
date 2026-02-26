package com.ajg.ConsultasUnicas.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.ajg.ConsultasUnicas.constants.RutasArchivo;
import com.ajg.ConsultasUnicas.models.Persona;
import com.ajg.ConsultasUnicas.utils.Log;

public class ProcesadorCSV {

    public Collection<Persona> procesar() throws Exception {

        File archivo = new File(RutasArchivo.RUTA_ENTRADA);

        if (!archivo.exists()) {
            throw new Exception("Archivo no encontrado: "
                    + archivo.getAbsolutePath());
        }

        Log.info("Iniciando lectura: " + archivo.getAbsolutePath());

        Map<String, Persona> mapa = new HashMap<>(1_000_000);

        try (BufferedReader br =
                     new BufferedReader(new FileReader(archivo), 65536)) {

            String linea;

            br.readLine();

            long contador = 0;

            while ((linea = br.readLine()) != null) {

                contador++;

                String[] c = linea.split(",");

                if (c.length < 4)
                    continue;

                String rfc = c[0];
                String nombre = c[1];
                String direccion = c[2];
                LocalDate fecha = LocalDate.parse(c[3]);

                Persona nueva = new Persona();
                nueva.setRfc(rfc);
                nueva.setNombre(nombre);
                nueva.setDireccion(direccion);
                nueva.setFechaConsulta(fecha);

                Persona existente = mapa.get(rfc);

                if (existente == null ||
                        fecha.isAfter(existente.getFechaConsulta())) {

                    mapa.put(rfc, nueva);
                }

                if (contador % 100000 == 0)
                    Log.info("Procesados: " + contador);
            }

            Log.info("Total registros leídos: " + contador);
        }

        return mapa.values();
    }
}
