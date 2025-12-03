package Controlador;

import Interfaz.Proyecto_P1;
import Modelo.Punto;
import amc2.Algoritmos;
import amc2.ResultadoCamino;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.CheckBox;

public class Comparacion_Grafica_Controlador implements Initializable{
    
    // Constantes UNIFICADAS para las cantidades de puntos
    private static final int N1 = 100;
    private static final int N2 = 200;
    private static final int N3 = 300;
    private static final int N4 = 400; 
    
    // Número de ejecuciones para el cálculo del promedio
    private static final int REPETICIONES = 5; 

    private static ObservableList<Punto> Puntos = FXCollections.observableList(new ArrayList<>());

    @FXML
    public CheckBox checkBoxExahustivaUnidireccional;
    @FXML
    public CheckBox checkBoxExahustivaBidireccional;
    @FXML
    public CheckBox checkBoxPodaUnidireccional;
    @FXML
    public CheckBox checkBoxPodaBidireccional;

    @FXML
    public LineChart chartComparacion;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        refrescarGrafica();
    }

    protected static void SetPuntos(List<Punto> puntos) {
        Comparacion_Grafica_Controlador.Puntos.setAll(puntos);
    }

    /**
     * Función auxiliar que ejecuta un algoritmo varias veces y devuelve el tiempo promedio.
     * @param puntos La lista de puntos a usar.
     * @param algoritmo El algoritmo a ejecutar (función lambda que toma una lista y devuelve ResultadoCamino).
     * @return El tiempo promedio de ejecución en el mismo formato que getTiempo().
     */
    private long calcularTiempoPromedio(List<Punto> puntos, java.util.function.Function<List<Punto>, ResultadoCamino> algoritmo) {
        long sumaTiempos = 0;
        
        // Ejecuta el algoritmo varias veces
        for (int i = 0; i < REPETICIONES; i++) {
            try {
                // Suma el tiempo de la ejecución actual
                sumaTiempos += algoritmo.apply(puntos).getTiempo();
            } catch (Exception e) {
                // Si falla una ejecución, la ignoramos o manejamos el error según sea necesario
                return 0; 
            }
        }
        // Devuelve el tiempo promedio
        return sumaTiempos / REPETICIONES;
    }

    private void calcularTiempos() {
        chartComparacion.getData().clear();
        
        // Generación de listas de puntos (Único conjunto de tamaños)
        List<Punto> listaN1 = Punto.GenerarPuntosAleatorios(N1);
        List<Punto> listaN2 = Punto.GenerarPuntosAleatorios(N2);
        List<Punto> listaN3 = Punto.GenerarPuntosAleatorios(N3);
        List<Punto> listaN4 = Punto.GenerarPuntosAleatorios(N4);

        // ====================================================================
        //  1. Exhaustiva unidireccional
        // ====================================================================
        if (checkBoxExahustivaUnidireccional.isSelected()) {
            XYChart.Series<Integer, Long> series = new XYChart.Series<>();
            series.setName("Exahustiva unidireccional");
            series.getData().add(new XYChart.Data<>(N1, calcularTiempoPromedio(listaN1, Algoritmos::exhaustivoUnidireccional)));
            series.getData().add(new XYChart.Data<>(N2, calcularTiempoPromedio(listaN2, Algoritmos::exhaustivoUnidireccional)));
            series.getData().add(new XYChart.Data<>(N3, calcularTiempoPromedio(listaN3, Algoritmos::exhaustivoUnidireccional)));
            series.getData().add(new XYChart.Data<>(N4, calcularTiempoPromedio(listaN4, Algoritmos::exhaustivoUnidireccional)));
            chartComparacion.getData().add(series);
        }

        // ====================================================================
        //  2. Exhaustiva bidireccional
        // ====================================================================
        if (checkBoxExahustivaBidireccional.isSelected()) {
            XYChart.Series<Integer, Long> series = new XYChart.Series<>();
            series.setName("Exahustiva Bidireccional");
            series.getData().add(new XYChart.Data<>(N1, calcularTiempoPromedio(listaN1, Algoritmos::exhaustivoBidireccional)));
            series.getData().add(new XYChart.Data<>(N2, calcularTiempoPromedio(listaN2, Algoritmos::exhaustivoBidireccional)));
            series.getData().add(new XYChart.Data<>(N3, calcularTiempoPromedio(listaN3, Algoritmos::exhaustivoBidireccional)));
            series.getData().add(new XYChart.Data<>(N4, calcularTiempoPromedio(listaN4, Algoritmos::exhaustivoBidireccional)));
            chartComparacion.getData().add(series);
        }

        // ====================================================================
        //  3. Poda unidireccional
        // ====================================================================
        if (checkBoxPodaUnidireccional.isSelected()) {
            XYChart.Series<Integer, Long> series = new XYChart.Series<>();
            series.setName("Poda Unidireccional");
            series.getData().add(new XYChart.Data<>(N1, calcularTiempoPromedio(listaN1, Algoritmos::podaUnidireccional)));
            series.getData().add(new XYChart.Data<>(N2, calcularTiempoPromedio(listaN2, Algoritmos::podaUnidireccional)));
            series.getData().add(new XYChart.Data<>(N3, calcularTiempoPromedio(listaN3, Algoritmos::podaUnidireccional)));
            series.getData().add(new XYChart.Data<>(N4, calcularTiempoPromedio(listaN4, Algoritmos::podaUnidireccional)));
            chartComparacion.getData().add(series);
        }

        // ====================================================================
        //  4. Poda bidireccional
        // ====================================================================
        if (checkBoxPodaBidireccional.isSelected()) {
            XYChart.Series<Integer, Long> series = new XYChart.Series<>();
            series.setName("Poda Bidireccional");
            series.getData().add(new XYChart.Data<>(N1, calcularTiempoPromedio(listaN1, Algoritmos::podaBidireccional)));
            series.getData().add(new XYChart.Data<>(N2, calcularTiempoPromedio(listaN2, Algoritmos::podaBidireccional)));
            series.getData().add(new XYChart.Data<>(N3, calcularTiempoPromedio(listaN3, Algoritmos::podaBidireccional)));
            series.getData().add(new XYChart.Data<>(N4, calcularTiempoPromedio(listaN4, Algoritmos::podaBidireccional)));
            chartComparacion.getData().add(series);
        }
    }

    @FXML
    public void refrescarGrafica() {
        calcularTiempos();
    }

    // Métodos 'atras()' y 'salir()' (sin cambios)
    @FXML
    public void atras() throws IOException {
        PuntosControlador.SetPuntos(Puntos);
        Proyecto_P1.setRoot("puntos");
    }

    @FXML
    public void salir() {
        System.exit(0);
    }
}