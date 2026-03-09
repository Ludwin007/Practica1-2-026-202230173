/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.practica1_2026.util;
import javax.swing.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author ludwi
 */

public class ExportadorCSV {

    public static void exportar(String[] encabezados, List<Object[]> filas, JFrame parent, String nombreArchivo) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(nombreArchivo + ".csv"));
        int resultado = chooser.showSaveDialog(parent);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
                writer.write(String.join(",", encabezados));
                writer.newLine();

                for (Object[] fila : filas) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < fila.length; i++) {
                        if (i > 0) sb.append(",");
                        String valor = fila[i] != null ? fila[i].toString() : "";

                        if (valor.contains(",")) {
                            sb.append("\"").append(valor).append("\"");
                        } else {
                            sb.append(valor);
                        }
                    }
                    writer.write(sb.toString());
                    writer.newLine();
                }

                JOptionPane.showMessageDialog(parent, "Archivo exportado exitosamente:\n" + archivo.getAbsolutePath(),
                    "Exportacion exitosa", JOptionPane.INFORMATION_MESSAGE);

            } catch (IOException e) {
                JOptionPane.showMessageDialog(parent, "Error al exportar: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}