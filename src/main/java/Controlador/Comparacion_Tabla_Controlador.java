/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Interfaz.Proyecto_P1;
import Modelo.Algoritmo;
import Modelo.Punto;
import Modelo.Resultado;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;


/**
 * Controlador encargado de manejar la vista de comparación en forma de tabla.
 * 
 * Muestra los resultados de los diferentes algoritmos aplicados a un mismo conjunto de puntos.
 * Cada fila de la tabla representa un algoritmo y sus resultados:
 * distancia mínima encontrada, número de iteraciones, tiempo de ejecución y los puntos hallados.
 * 
 * @author Juan Rafael Reyes
 */
public class Comparacion_Tabla_Controlador implements Initializable {
    
    // Lista observable con los puntos que se usarán en la comparación.
    private static ObservableList<Punto> Puntos = FXCollections.observableList(new ArrayList<>());
    
    // Lista observable con los resultados de los distintos algoritmos.
    private ObservableList<Resultado> resultados = FXCollections.observableList(new ArrayList<>());

    // Columnas de la tabla (vinculadas con el archivo FXML)
    @FXML
    private TableColumn<Resultado, String> columnAlgoritmo;     // Nombre del algoritmo
    @FXML
    private TableColumn<Resultado, Double> columnDistancia;     // Distancia mínima encontrada
    @FXML
    private TableColumn<Resultado, Integer> columnIteraciones;  // Número de iteraciones realizadas
    @FXML
    private TableColumn<Resultado, String> columnPunto1;        // Primer punto del par más cercano
    @FXML
    private TableColumn<Resultado, String> columnPunto2;        // Segundo punto del par más cercano
    @FXML
    private TableColumn<Resultado, Long> columnTiempo;          // Tiempo de ejecución en milisegundos
    @FXML
    private TableView<Resultado> tableViewDatos;                // Tabla completa de resultados
    
    /**
     * Método que se ejecuta automáticamente al cargar la vista FXML.
     * 
     * Configura las columnas de la tabla, ejecuta los algoritmos con los puntos actuales
     * y muestra sus resultados en la tabla.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Asociamos cada columna con el valor correspondiente de la clase Resultado
        columnAlgoritmo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        columnPunto1.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPar().getP1().toString()));
        columnPunto2.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPar().getP2().toString()));
        columnDistancia.setCellValueFactory(c -> new SimpleObjectProperty(c.getValue().getPar().getDistancia()));
        columnIteraciones.setCellValueFactory(c -> new SimpleObjectProperty(c.getValue().getIteraciones()));
        columnTiempo.setCellValueFactory(c -> new SimpleObjectProperty(c.getValue().getTiempo() / 1000000.0)); 
        // El tiempo se divide entre 1,000,000 para convertirlo de nanosegundos a milisegundos.
        
        // Ejecutamos los diferentes algoritmos de búsqueda y almacenamos sus resultados
        resultados.add(Algoritmo.BusquedaExahustiva(Puntos));
        resultados.add(Algoritmo.BusquedaConPoda(Puntos));
        resultados.add(Algoritmo.BusquedaDivideYVenceras(Puntos));
        resultados.add(Algoritmo.BusquedaDivideYVencerasMejorado(Puntos));
        
        // Mostramos los resultados en la tabla
        tableViewDatos.setItems(resultados);
    }   
    
    /**
     * Método utilizado para recibir los puntos desde otra vista (por ejemplo, la vista de puntos).
     * Se actualiza la lista observable de puntos con los nuevos valores.
     */
    protected static void SetPuntos(List<Punto> puntos) {
        Comparacion_Tabla_Controlador.Puntos.setAll(puntos);
    }
    
    /**
     * Regresa a la vista anterior ("puntos.fxml") manteniendo la lista de puntos actual.
     * Este método está vinculado a un botón en la interfaz.
     */
    @FXML
    public void atras() throws IOException {
        // Pasamos los puntos actuales al controlador anterior
        PuntosControlador.SetPuntos(Puntos);
        // Cambiamos la raíz de la escena al archivo "puntos.fxml"
        Proyecto_P1.setRoot("puntos");
    }

    /**
     * Cierra completamente la aplicación.
     * Este método está vinculado a un botón "Salir" en la interfaz.
     */
    @FXML
    public void salir() {
        System.exit(0);
    }
}