/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Interfaz.Proyecto_P1;
import Modelo.Punto;
import amc2.Algoritmos;
import amc2.ResultadoCamino; // Usamos la clase ResultadoCamino del paquete amc2
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;


/**
 * Controlador encargado de manejar la vista de comparación en forma de tabla,
 * mostrando la información requerida por la Práctica 2 (Estrategia, Solución, Calculadas y Tiempo).
 * * @author Juan Rafael Reyes
 */
public class Comparacion_Tabla_Controlador implements Initializable {
    
    // Lista observable con los puntos que se usarán en la comparación.
    private static ObservableList<Punto> Puntos = FXCollections.observableList(new ArrayList<>());
    
    // Lista observable con los resultados de los distintos algoritmos.
    private ObservableList<ResultadoCamino> resultados = FXCollections.observableList(new ArrayList<>());

    // Columnas de la tabla (ajustadas al requerimiento de la práctica)
    @FXML
    private TableColumn<ResultadoCamino, String> columnAlgoritmo;     // Nombre de la Estrategia
    @FXML
    private TableColumn<ResultadoCamino, Double> columnSolucion;      // Solución (Costo Total del Circuito)
    @FXML
    private TableColumn<ResultadoCamino, Integer> columnCalculadas;   // Calculadas (Número de distancias calculadas / Iteraciones)
    @FXML
    private TableColumn<ResultadoCamino, Double> columnTiempo;        // Tiempo de ejecución (mseg)
    @FXML
    private TableView<ResultadoCamino> tableViewDatos;                // Tabla completa de resultados
    
    // NOTA: Se eliminan las columnas columnDistancia, columnIteraciones, columnPunto1 y columnPunto2
    // para cumplir con el formato de salida solicitado por la funcionalidad "Comprobar Estrategias".
    
    /**
     * Método que se ejecuta automáticamente al cargar la vista FXML.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        // 1. Mapeo de la Estrategia (Nombre)
        columnAlgoritmo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        
        // 2. Mapeo de la Solución (Costo Total de la Ruta)
        // Usamos getCamino().getDistanciaTotal() de la clase ResultadoCamino.
        columnSolucion.setCellValueFactory(c -> new SimpleObjectProperty((int)c.getValue().getCamino().getDistanciaTotal()));
        
        // 3. Mapeo de las Distancias Calculadas (Iteraciones)
        columnCalculadas.setCellValueFactory(c -> new SimpleObjectProperty(c.getValue().getIteraciones()));
        
        // 4. Mapeo del Tiempo 
        columnTiempo.setCellValueFactory(c -> new SimpleObjectProperty(c.getValue().getTiempo() / 1000.0));
        
        // Ejecutamos los diferentes algoritmos de búsqueda y almacenamos sus resultados
        resultados.add(Algoritmos.exhaustivoUnidireccional(Puntos));
        resultados.add(Algoritmos.exhaustivoBidireccional(Puntos));
        resultados.add(Algoritmos.podaUnidireccional(Puntos));
        resultados.add(Algoritmos.podaBidireccional(Puntos));
        
        // Mostramos los resultados en la tabla
        tableViewDatos.setItems(resultados);
    }    
    
    /**
     * Método utilizado para recibir los puntos desde otra vista.
     */
    protected static void SetPuntos(List<Punto> puntos) {
        Comparacion_Tabla_Controlador.Puntos.setAll(puntos);
    }
    
    /**
     * Regresa a la vista anterior ("puntos.fxml").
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
     */
    @FXML
    public void salir() {
        System.exit(0);
    }
}