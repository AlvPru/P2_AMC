/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Interfaz.Proyecto_P1;
import Modelo.Algoritmo;
import Modelo.Punto;
import java.awt.font.NumericShaper;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.Chart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.CheckBox;

/**
 * Controlador de la vista que muestra la comparación gráfica
 * entre los diferentes algoritmos de búsqueda de puntos más cercanos.
 * 
 * Permite al usuario seleccionar qué algoritmos desea comparar
 * y muestra en una gráfica de líneas el tiempo de ejecución de cada uno
 * según la cantidad de puntos analizados.
 * 
 * @author Juan Rafael Reyes
 */
public class Comparacion_Grafica_Controlador implements Initializable{
    
 // Lista observable que almacena los puntos generados o utilizados en la comparación.
    private static ObservableList<Punto> Puntos = FXCollections.observableList(new ArrayList<>());

    // CheckBoxes que permiten al usuario seleccionar los algoritmos a comparar
    @FXML
    public CheckBox checkBoxExahustiva;
    @FXML
    public CheckBox checkBoxPoda;
    @FXML
    public CheckBox checkBoxDivide;
    @FXML
    public CheckBox checkBoxDivideMejorado;

    // Gráfica de líneas donde se mostrarán los resultados de tiempo de ejecución
    @FXML
    public LineChart chartComparacion;

    /**
     * Método que se ejecuta automáticamente al inicializar la vista.
     * Aquí se llama a la función que genera la gráfica con los algoritmos seleccionados.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        refrescarGrafica();
    }

    /**
     * Permite recibir una lista de puntos desde otra parte del programa
     * (por ejemplo, desde una vista anterior).
     */
    protected static void SetPuntos(List<Punto> puntos) {
        Comparacion_Grafica_Controlador.Puntos.setAll(puntos);
    }

    /**
     * Calcula los tiempos de ejecución de cada algoritmo y los representa gráficamente.
     * Cada algoritmo se evalúa con distintas cantidades de puntos para comparar su eficiencia.
     */
    private void calcularTiempos() {
        // Limpia la gráfica antes de actualizarla
        chartComparacion.getData().clear();
        
        // Generamos listas de puntos de distintos tamaños para las pruebas
        List<Punto> lista200 = Punto.GenerarPuntosAleatorios(200);
        List<Punto> lista500 = Punto.GenerarPuntosAleatorios(500);
        List<Punto> lista1500 = Punto.GenerarPuntosAleatorios(1500);
        List<Punto> lista5000 = Punto.GenerarPuntosAleatorios(5000);

        // Si el usuario selecciona el algoritmo exhaustivo
        if (checkBoxExahustiva.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("Exahustiva"); // Nombre de la línea en la gráfica

                // Añadimos los resultados (tiempos) para distintos tamaños de entrada
                series.getData().add(new XYChart.Data<>(200, Algoritmo.BusquedaExahustiva(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(500, Algoritmo.BusquedaExahustiva(lista500).getTiempo()));
                series.getData().add(new XYChart.Data<>(1500, Algoritmo.BusquedaExahustiva(lista1500).getTiempo()));
                series.getData().add(new XYChart.Data<>(5000, Algoritmo.BusquedaExahustiva(lista5000).getTiempo()));

                // Añadimos la serie al gráfico
                chartComparacion.getData().add(series);
            } catch (Exception e) {
                // Si ocurre un error, simplemente no interrumpe el programa
            }
        }

        // Si el usuario selecciona el algoritmo con poda
        if (checkBoxPoda.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("Poda");

                series.getData().add(new XYChart.Data<>(200, Algoritmo.BusquedaConPoda(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(500, Algoritmo.BusquedaConPoda(lista500).getTiempo()));
                series.getData().add(new XYChart.Data<>(1500, Algoritmo.BusquedaConPoda(lista1500).getTiempo()));
                series.getData().add(new XYChart.Data<>(5000, Algoritmo.BusquedaConPoda(lista5000).getTiempo()));

                chartComparacion.getData().add(series);
            } catch (Exception e) {
            }
        }

        // Si el usuario selecciona el algoritmo Divide y Vencerás
        if (checkBoxDivide.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("Divide");

                series.getData().add(new XYChart.Data<>(200, Algoritmo.BusquedaDivideYVenceras(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(500, Algoritmo.BusquedaDivideYVenceras(lista500).getTiempo()));
                series.getData().add(new XYChart.Data<>(1500, Algoritmo.BusquedaDivideYVenceras(lista1500).getTiempo()));
                series.getData().add(new XYChart.Data<>(5000, Algoritmo.BusquedaDivideYVenceras(lista5000).getTiempo()));

                chartComparacion.getData().add(series);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // Si el usuario selecciona el algoritmo Divide y Vencerás Mejorado
        if (checkBoxDivideMejorado.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("DivideMejorado");

                series.getData().add(new XYChart.Data<>(200, Algoritmo.BusquedaDivideYVencerasMejorado(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(500, Algoritmo.BusquedaDivideYVencerasMejorado(lista500).getTiempo()));
                series.getData().add(new XYChart.Data<>(1500, Algoritmo.BusquedaDivideYVencerasMejorado(lista1500).getTiempo()));
                series.getData().add(new XYChart.Data<>(5000, Algoritmo.BusquedaDivideYVencerasMejorado(lista5000).getTiempo()));

                chartComparacion.getData().add(series);
            } catch (Exception e) {
            }
        }
    }

    /**
     * Refresca la gráfica con base en los algoritmos seleccionados.
     * Se llama al método calcularTiempos() para actualizar los datos.
     */
    @FXML
    public void refrescarGrafica() {
        calcularTiempos();
    }

    /**
     * Permite volver a la vista anterior ("puntos.fxml").
     * Restaura la lista de puntos y cambia la raíz de la escena actual.
     */
    @FXML
    public void atras() throws IOException {
        // Pasamos la lista de puntos al controlador anterior
        PuntosControlador.SetPuntos(Puntos);
        // Cambiamos la vista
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
