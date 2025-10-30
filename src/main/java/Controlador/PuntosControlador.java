/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Interfaz.Proyecto_P1;
import Modelo.Algoritmo;
import Modelo.Par;
import Modelo.Punto;
import Modelo.TSP;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;


/**
 * Controlador encargado de manejar la vista donde se muestran los puntos
 * generados o cargados por el usuario.
 * 
 * Permite:
 *  - Generar nuevos puntos aleatorios.
 *  - Cargar o guardar puntos desde/para un archivo TSP.
 *  - Comparar distintos algoritmos (en tabla o gráfico).
 *  - Visualizar los puntos en el plano y destacar el par más cercano.
 * 
 * @author Juan Rafael Reyes
 */
public class PuntosControlador implements Initializable {
  
    // Panel donde se dibujan los puntos y las líneas en la interfaz
    @FXML
    private AnchorPane puntosPane;

    // Dimensiones del conjunto de puntos (mínimo y máximo en X e Y)
    private static double[] Dimensions;

    // Lista observable de puntos; cada vez que cambie, se actualizará la vista
    private static ObservableList<Punto> Puntos = FXCollections.observableList(new ArrayList<>());

    // Par de puntos más cercanos encontrado por el algoritmo
    private Par parCercano;

    /**
     * Método que se ejecuta automáticamente al inicializar el controlador.
     * 
     * Aquí se añade un "listener" a la lista observable para que cada vez que
     * cambien los puntos (por ejemplo, se generen nuevos), la vista se actualice.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Escucha los cambios en la lista de puntos y actualiza la vista
        Puntos.addListener(new ListChangeListener() {
            @Override
            public void onChanged(ListChangeListener.Change change) {
                refrescarPuntos();
            }
        });

        // Dibuja los puntos si ya existen al iniciar
        refrescarPuntos();
    }

    /**
     * Refresca el área de dibujo y recalcula el par de puntos más cercano.
     */
    private void refrescarPuntos() {
        try {
            // Encuentra los puntos más cercanos utilizando un algoritmo del modelo
            encontrarPuntosCercanos();
        } catch (IOException ex) {
            Logger.getLogger(PuntosControlador.class.getName()).log(Level.SEVERE, null, ex);
        }

        // Redibuja todos los puntos y líneas
        representarPuntos();
    }

    /**
     * Dibuja los puntos en el panel y, si existe, la línea entre los dos puntos más cercanos.
     */
    private void representarPuntos() {
        // Limpiamos el panel antes de redibujar
        puntosPane.getChildren().clear();

        // Calculamos la escala de dibujo según las dimensiones del conjunto de puntos
        double escalaX = (Proyecto_P1.WIDTH - 1) / (Dimensions[1] - Dimensions[0]);
        double escalaY = (Proyecto_P1.HEIGHT - 26) / (Dimensions[3] - Dimensions[2]);

        // Si se ha encontrado un par cercano, dibujamos una línea roja entre ellos
        if (parCercano != null) {
            var line = new Line(
                parCercano.getP1().getXEscalado(Dimensions[0], escalaX),
                parCercano.getP1().getYEscalado(Dimensions[2], escalaY),
                parCercano.getP2().getXEscalado(Dimensions[0], escalaX),
                parCercano.getP2().getYEscalado(Dimensions[2], escalaY)
            );
            line.setStroke(Color.RED);
            puntosPane.getChildren().add(line);
        }

        // Dibuja todos los puntos en el panel
        for (var punto : Puntos) {
            double x = punto.getXEscalado(Dimensions[0], escalaX);
            double y = punto.getYEscalado(Dimensions[2], escalaY);

            // Los puntos del par más cercano se dibujan en rojo, el resto en negro
            if (parCercano != null && 
                (punto.equals(parCercano.getP1()) || punto.equals(parCercano.getP2()))) {
                puntosPane.getChildren().add(new Circle(x, y, 1, Color.RED));
            } else {
                puntosPane.getChildren().add(new Circle(x, y, 1, Color.BLACK));
            }
        }
    }

    /**
     * Asigna los puntos al controlador y actualiza las dimensiones de dibujo.
     */
    protected static void SetPuntos(List<Punto> puntos) {
        PuntosControlador.Dimensions = Punto.GetDimensions(puntos);
        PuntosControlador.Puntos.setAll(puntos);
    }

    /**
     * Genera un nuevo conjunto de puntos aleatorios y los muestra en la vista.
     */
    @FXML
    public void generarAleatorios() throws IOException {
        try {
            var n = Punto.PedirNumeroDePuntos();
            SetPuntos(Punto.GenerarPuntosAleatorios(n));
        } catch (Exception ex) {
            Logger.getLogger(PuntosControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Carga los puntos desde un archivo TSP seleccionado por el usuario.
     */
    @FXML
    public void generarPorFichero() throws IOException {
        try {
            var file = TSP.ChooseTSPFile();
            SetPuntos(TSP.LeerArchivoTSP(file).getPuntos());
        } catch (Exception e) {
            // Si el usuario cancela o hay error, se ignora
        }
    }

    /**
     * Guarda los puntos actuales en un archivo TSP.
     */
    @FXML
    public void guardarFichero() {
        TSP.GuardarPuntosEnTSP(Puntos);
    }

    /**
     * Cambia a la vista de comparación de algoritmos en formato gráfico.
     */
    @FXML
    public void compararAlgoritmosGrafica() throws IOException {
        Comparacion_Grafica_Controlador.SetPuntos(Puntos);
        Proyecto_P1.setRoot("comparacionGrafica");
    }

    /**
     * Cambia a la vista de comparación de algoritmos en formato tabla.
     */
    @FXML
    public void compararAlgoritmosTabla() throws IOException {
        Comparacion_Tabla_Controlador.SetPuntos(Puntos);
        Proyecto_P1.setRoot("comparacionTabla");
    }

    /**
     * Aplica el algoritmo de búsqueda con poda para encontrar el par más cercano.
     */
    @FXML
    public void encontrarPuntosCercanos() throws IOException {
        List<Punto> puntos = new ArrayList<>(Puntos);
        parCercano = Algoritmo.BusquedaConPoda(puntos).getPar();
    }

    /**
     * Regresa a la pantalla inicial.
     */
    @FXML
    public void atras() throws IOException {
        Proyecto_P1.setRoot("inicio");
    }

    /**
     * Cierra completamente la aplicación.
     */
    @FXML
    public void salir() {
        System.exit(0);
    }  
}
