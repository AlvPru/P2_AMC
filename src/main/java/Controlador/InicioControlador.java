/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Interfaz.Proyecto_P1;
import Modelo.Punto;
import Modelo.TSP;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;


/**
 * Controlador de la pantalla inicial del programa.
 * 
 * Desde esta vista, el usuario puede:
 *  - Generar puntos aleatorios.
 *  - Cargar puntos desde un archivo TSP.
 * 
 * Dependiendo de la opción elegida, el programa genera o carga los puntos
 * y luego cambia a la vista "puntos.fxml" para continuar con el análisis.
 * 
 * @author Juan Rafael Reyes
 */
public class InicioControlador implements Initializable {
    
    // Lista que almacenará los puntos generados o cargados
    private List<Punto> puntos = new ArrayList<>();
    
    /**
     * Método que se ejecuta automáticamente al cargar la vista FXML.
     * Aquí podríamos inicializar variables o preparar el entorno.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Este método queda vacío porque no necesitamos inicialización especial aquí.
        // System.out.println("InicioControlador inicializado correctamente.");
    }
    
    /**
     * Genera un conjunto de puntos aleatorios.
     * 
     * - Pide al usuario cuántos puntos quiere generar.
     * - Limpia la lista anterior.
     * - Crea los puntos de forma aleatoria mediante el método del modelo.
     * - Envía los puntos generados al controlador de la vista "puntos.fxml".
     * - Finalmente, cambia la pantalla a esa vista.
     */
    @FXML
    public void generarAleatorios() throws IOException {
        try {
            // Se solicita al usuario el número de puntos que desea generar
            var n = Punto.PedirNumeroDePuntos();

            // Limpiamos la lista de puntos anteriores
            puntos.clear();

            // Generamos n puntos aleatorios y los añadimos a la lista
            puntos.addAll(Punto.GenerarPuntosAleatorios(n));

            // Enviamos los puntos al siguiente controlador (PuntosControlador)
            PuntosControlador.SetPuntos(puntos);

            // Cambiamos la vista a la pantalla "puntos.fxml"
            Proyecto_P1.setRoot("puntos");
        } catch (Exception ex) {
            // Si ocurre un error, lo registramos en el log
            Logger.getLogger(InicioControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /**
     * Carga los puntos desde un archivo con formato TSP.
     * 
     * - Abre un cuadro de diálogo para seleccionar el archivo.
     * - Lee los puntos del archivo TSP.
     * - Envía la lista de puntos al controlador de la vista "puntos.fxml".
     * - Cambia a dicha vista.
     */
    @FXML
    public void generarPorFichero() throws IOException {
        // Limpiamos cualquier punto previo
        puntos.clear();

        try {
            // Abre un selector de archivo para elegir un fichero TSP
            var file = TSP.ChooseTSPFile();

            // Lee el contenido del archivo TSP y obtiene los puntos
            puntos.addAll(TSP.LeerArchivoTSP(file).getPuntos());

            // Pasamos los puntos al siguiente controlador
            PuntosControlador.SetPuntos(puntos);

            // Cambiamos a la vista "puntos.fxml"
            Proyecto_P1.setRoot("puntos");
        } catch (Exception e) {
            // Si ocurre un error al leer el archivo, se ignora (puedes mejorarlo con un mensaje de error)
        }
    }

    /**
     * Cierra la aplicación completamente.
     * Este método está asociado a un botón "Atrás" o "Salir" en la interfaz.
     * @throws java.io.IOException
     */
    @FXML
    public void atras() throws IOException {
        System.exit(0);
    }

    /**
     * Cierra la aplicación.
     * Duplicado del método anterior, posiblemente usado para otro botón.
     */
    @FXML
    public void salir() {
        System.exit(0);
    }
}