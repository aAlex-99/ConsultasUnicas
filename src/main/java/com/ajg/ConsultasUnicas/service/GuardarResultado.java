package com.ajg.ConsultasUnicas.service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Collection;

import com.ajg.ConsultasUnicas.constants.RutasArchivo;
import com.ajg.ConsultasUnicas.models.Persona;
import com.ajg.ConsultasUnicas.utils.Log;

public class GuardarResultado {

    public void escribir(Collection<Persona> personas)
            throws Exception {

        File dir = new File(RutasArchivo.DIRECTORIO_SALIDA);

        if (!dir.exists()) {

            Log.info("Creando directorio salida...");
            dir.mkdirs();
        }

        File archivo = new File(RutasArchivo.RUTA_SALIDA);

        Log.info("Escribiendo archivo: "
                + archivo.getAbsolutePath());

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(archivo), 65536)) {

            bw.write("RFC,NOMBRE,DIRECCION,FECHA_CONSULTA");
            bw.newLine();

            for (Persona p : personas) {

                bw.write(
                        p.getRfc() + "," +
                        p.getNombre() + "," +
                        p.getDireccion() + "," +
                        p.getFechaConsulta());

                bw.newLine();
            }
        }

        Log.info("Archivo generado correctamente");
        Log.info("Total únicos: " + personas.size());
    }
}
