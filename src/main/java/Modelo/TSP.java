/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Modelo;

import Interfaz.Proyecto_P1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.stage.FileChooser;

/**
 * Clase TSP
 * 
 * Representa una instancia del problema del viajante (Travelling Salesman Problem),
 * almacenando un conjunto de puntos y la información básica del archivo TSP 
 * (como nombre, tipo, dimensión y comentarios).
 * 
 * Esta clase permite:
 *  - Guardar una lista de puntos en formato .tsp
 *  - Leer un archivo .tsp existente y reconstruir sus puntos
 * 
 * Extiende la clase base TSP_Base, que contiene los metadatos principales.
 * 
 * @author Juan Rafael Reyes
 */
public class TSP extends TSP_Base {
    
    // Comentario adicional del archivo (campo COMMENT en los archivos TSP)
    private String comment;
    
    // Lista de puntos que pertenecen a esta instancia del problema TSP
    private List<Punto> puntos;

    /**
     * Constructor por defecto.
     * Inicializa la instancia sin datos, con una lista vacía de puntos.
     */
    public TSP() {
        super("", "", 0);
        comment = "";
        puntos = new ArrayList<>();
    }

    /**
     * Constructor con parámetros.
     * 
     * @param name Nombre del archivo o instancia TSP.
     * @param type Tipo de archivo (por ejemplo, "TSP").
     * @param dimension Número de puntos definidos.
     * @param comment Comentario asociado al archivo.
     */
    public TSP(String name, String type, int dimension, String comment) {
        super(name, type, dimension);
        this.comment = comment;
        this.puntos = new ArrayList<>();
    }

    /**
     * Devuelve una copia inmutable de la lista de puntos.
     * Esto evita que la lista interna sea modificada externamente.
     * 
     * @return Lista de puntos del TSP.
     */
    public List<Punto> getPuntos() {
        return List.copyOf(puntos);
    }

    /**
     * Guarda una lista de puntos en un archivo con formato .tsp.
     * 
     * Se abre un diálogo para que el usuario seleccione la ubicación del archivo.
     * Luego, escribe la información básica (nombre, tipo, dimensión)
     * y las coordenadas de los puntos en formato estándar TSP.
     * 
     * @param puntos Lista de puntos a guardar.
     * @return Archivo generado (o null si se cancela la operación).
     */
    public static File GuardarPuntosEnTSP(List<Punto> puntos) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar archivo TSP");

        // Filtro de extensión para mostrar solo archivos .tsp
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Archivo TSP", "*.tsp");
        fileChooser.getExtensionFilters().add(extFilter);

        // Se muestra el diálogo de guardado
        File fichero = fileChooser.showSaveDialog(Proyecto_P1.GetCurentStage());

        if (fichero != null) {
            try (FileWriter writer = new FileWriter(fichero)) {
                // Escribir cabecera del archivo TSP
                writer.write(String.format("NAME: %s\n", fichero.getName()));
                writer.write("TYPE: TSP\n");
                writer.write("DIMENSION: " + puntos.size() + "\n");
                writer.write("EDGE_WEIGHT_TYPE: EUC_2D\n");
                writer.write("NODE_COORD_SECTION\n");

                // Escribir cada punto con su ID y coordenadas
                for (int i = 0; i < puntos.size(); i++) {
                    Punto p = puntos.get(i);
                    writer.write((i + 1) + " " + p.getX() + " " + p.getY() + "\n");
                }

                // Marcar el fin del archivo
                writer.write("EOF\n");
            } catch (IOException e) {
                System.out.println("Error al guardar el archivo TSP: " + e.getMessage());
            }
        }

        return fichero;
    }

    /**
     * Lee un archivo .tsp y crea una instancia de TSP con sus datos.
     * 
     * El método analiza línea por línea:
     *  - Lee los metadatos (NAME, TYPE, COMMENT, DIMENSION)
     *  - Cuando llega a "NODE_COORD_SECTION", empieza a leer los puntos.
     *  - Cada línea posterior contiene: ID X Y
     * 
     * @param file Archivo TSP a leer.
     * @return Objeto TSP con los datos cargados, o null si ocurre un error.
     */
    public static TSP LeerArchivoTSP(File file) {
        TSP tsp = new TSP();
        boolean leerPuntos = false; // Indica cuándo empezar a leer las coordenadas

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;

            // Leer línea por línea
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();

                if (linea.startsWith("NAME: ")) {
                    tsp.name = linea.substring(5).trim();
                    continue;
                }

                if (linea.startsWith("TYPE: ")) {
                    tsp.type = linea.substring(5).trim();
                    continue;
                }

                if (linea.startsWith("COMMENT: ")) {
                    tsp.comment = linea.substring(8).trim();
                    continue;
                }

                if (linea.startsWith("DIMENSION: ")) {
                    try {
                        tsp.dimension = Integer.parseInt(linea.substring(10).trim());
                    } catch (NumberFormatException e) {
                        tsp.dimension = 0;
                    }
                    continue;
                }

                // Cuando se encuentra esta sección, comienzan las coordenadas
                if (linea.equals("NODE_COORD_SECTION")) {
                    leerPuntos = true;
                    continue;
                }

                // Lectura de los puntos
                if (leerPuntos) {
                    if (linea.equals("EOF")) {
                        break; // Fin del archivo
                    }

                    String[] partes = linea.split("\\s+");
                    if (partes.length == 3) {
                        try {
                            int id = Integer.parseInt(partes[0]);
                            double x = Double.parseDouble(partes[1]);
                            double y = Double.parseDouble(partes[2]);
                            tsp.puntos.add(new Punto(id, x, y));
                        } catch (NumberFormatException e) {
                            System.out.println("Error al parsear la línea: " + linea);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return null;
        }

        return tsp;
    }
}
