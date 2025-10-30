/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Interfaz.Proyecto_P1;
import javafx.stage.FileChooser;
import java.io.File;

/**
 * Clase base TSP_Base
 * 
 * Representa la estructura básica de un archivo del tipo TSP 
 * (Travelling Salesman Problem). 
 * 
 * Contiene los metadatos principales de un archivo TSP:
 *  - NAME: nombre del archivo o de la instancia
 *  - TYPE: tipo de archivo (por ejemplo, "TSP")
 *  - DIMENSION: cantidad de puntos (nodos) definidos
 * 
 * Además, proporciona un método estático para seleccionar un archivo .tsp
 * desde una interfaz gráfica mediante un cuadro de diálogo.
 * 
 * Esta clase sirve como clase padre de {@link Modelo.TSP}, 
 * que amplía su funcionalidad para leer y guardar puntos.
 * 
 * @author Juan Rafael Reyes
 */
public class TSP_Base {
    
    // Nombre del archivo o de la instancia del problema
    protected String name;
    
    // Tipo de archivo (por ejemplo, "TSP")
    protected String type;
    
    // Número de puntos o nodos definidos en el archivo
    protected int dimension;

    /**
     * Constructor con parámetros.
     * 
     * Inicializa los metadatos principales de un archivo TSP.
     * 
     * @param name Nombre del archivo o de la instancia.
     * @param type Tipo de archivo (por ejemplo, "TSP").
     * @param dimension Número de puntos o nodos del archivo.
     */
    public TSP_Base(String name, String type, int dimension) {
        this.name = name;
        this.type = type;
        this.dimension = dimension;
    }

    /**
     * Muestra un cuadro de diálogo para que el usuario seleccione 
     * un archivo TSP desde su sistema.
     * 
     * Se utiliza la clase {@link javafx.stage.FileChooser} de JavaFX, 
     * filtrando los archivos con extensión ".tsp".
     * 
     * Si el usuario selecciona un archivo, se devuelve como objeto {@link File}.
     * Si no selecciona ninguno, se lanza una excepción.
     * 
     * @return Archivo TSP seleccionado.
     * @throws Exception Si no se selecciona ningún archivo.
     */
    public static File ChooseTSPFile() throws Exception {
        // Se crea un cuadro de diálogo para seleccionar el archivo .tsp
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Abrir archivo TSP");
        
        // Se limita la búsqueda a archivos con extensión .tsp
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Archivo TSP", "*.tsp");
        fileChooser.getExtensionFilters().add(extFilter);

        // Mostrar el cuadro de diálogo sobre la ventana principal de la aplicación
        File file = fileChooser.showOpenDialog(Proyecto_P1.GetCurentStage());
        
        // Validar que el usuario haya seleccionado un archivo
        if (file != null) {
            return file;
        }

        // Si el usuario cierra el diálogo sin seleccionar nada
        throw new Exception("No se ha seleccionado un fichero");
    }
}
