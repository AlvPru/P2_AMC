/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Interfaz.Proyecto_P1;
import Modelo.Algoritmo;
import Modelo.Punto;
import amc2.Algoritmos;
import amc2.ResultadoCamino;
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
    public CheckBox checkBoxExahustivaUnidireccional;
    @FXML
    public CheckBox checkBoxExahustivaBidireccional;
    @FXML
    public CheckBox checkBoxPodaUnidireccional;
    @FXML
    public CheckBox checkBoxPodaBidireccional;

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
        // Números optimizados: suficientemente grandes para registrar tiempos medibles
        // pero sin ser excesivos en tiempo de ejecución
        List<Punto> lista100 = Punto.GenerarPuntosAleatorios(100);
        List<Punto> lista200 = Punto.GenerarPuntosAleatorios(200);
        List<Punto> lista400 = Punto.GenerarPuntosAleatorios(400);
        List<Punto> lista800 = Punto.GenerarPuntosAleatorios(800);

        // Si el usuario selecciona Exahustiva unidireccional
        if (checkBoxExahustivaUnidireccional.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("Exahustiva unidireccional"); // Nombre de la línea en la gráfica

                // Añadimos los resultados (tiempos) para distintos tamaños de entrada
                series.getData().add(new XYChart.Data<>(100, Algoritmos.exhaustivoUnidireccional(lista100).getTiempo()));
                series.getData().add(new XYChart.Data<>(200, Algoritmos.exhaustivoUnidireccional(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(400, Algoritmos.exhaustivoUnidireccional(lista400).getTiempo()));
                series.getData().add(new XYChart.Data<>(800, Algoritmos.exhaustivoUnidireccional(lista800).getTiempo()));

                // Añadimos la serie al gráfico
                chartComparacion.getData().add(series);
            } catch (Exception e) {
                // Si ocurre un error, simplemente no interrumpe el programa
            }
        }

        // Si el usuario selecciona exhaustivo birideccional 
        if (checkBoxExahustivaBidireccional.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("exhaustivo Bidireccional");

                series.getData().add(new XYChart.Data<>(100, Algoritmos.exhaustivoBidireccional(lista100).getTiempo()));
                series.getData().add(new XYChart.Data<>(200, Algoritmos.exhaustivoBidireccional(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(400, Algoritmos.exhaustivoBidireccional(lista400).getTiempo()));
                series.getData().add(new XYChart.Data<>(800, Algoritmos.exhaustivoBidireccional(lista800).getTiempo()));

                chartComparacion.getData().add(series);
            } catch (Exception e) {
            }
        }

        // Si el usuario selecciona poda unicireccional
        if (checkBoxPodaUnidireccional.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("poda Unidireccional");

                series.getData().add(new XYChart.Data<>(100, Algoritmos.podaUnidireccional(lista100).getTiempo()));
                series.getData().add(new XYChart.Data<>(200, Algoritmos.podaUnidireccional(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(400, Algoritmos.podaUnidireccional(lista400).getTiempo()));
                series.getData().add(new XYChart.Data<>(800, Algoritmos.podaUnidireccional(lista800).getTiempo()));

                chartComparacion.getData().add(series);
            } catch (Exception e) {
            }
        }

        // Si el usuario selecciona pode bidireccional
        if (checkBoxPodaBidireccional.isSelected()) {
            try {
                XYChart.Series<Integer, Long> series = new XYChart.Series<>();
                series.setName("poda Bidireccional");

                series.getData().add(new XYChart.Data<>(100, Algoritmos.podaBidireccional(lista100).getTiempo()));
                series.getData().add(new XYChart.Data<>(200, Algoritmos.podaBidireccional(lista200).getTiempo()));
                series.getData().add(new XYChart.Data<>(400, Algoritmos.podaBidireccional(lista400).getTiempo()));
                series.getData().add(new XYChart.Data<>(800, Algoritmos.podaBidireccional(lista800).getTiempo()));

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
