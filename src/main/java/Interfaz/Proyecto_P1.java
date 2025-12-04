/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Interfaz;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.stage.Window;

/**
 *
 * @author Juan Rafael Reyes
 *
 * Clase principal de la aplicación JavaFX. Se encarga de iniciar la interfaz
 * gráfica, cargar las vistas FXML y manejar el cambio de escenas dentro de la
 * misma ventana.
 *
 * JavaFX Aplicacion
 */
public class Proyecto_P1 extends Application {

    // Ancho y alto predeterminados de la ventana principal
    public static double WIDTH = 1000;
    public static double HEIGHT = 700;

    // Stage principal (ventana de la aplicación)
    private static Stage stage;
    // Escena actual (contenedor de la interfaz)
    private static Scene scene;

    /**
     * Devuelve la ventana (Stage) actual. Se puede usar desde otras clases para
     * acceder a la ventana principal.
     */
    public static Window GetCurentStage() {
        return stage;
    }

    /**
     * Método principal que se ejecuta al iniciar la aplicación JavaFX.
     *
     * @param stage Ventana principal proporcionada por el sistema.
     * @throws IOException Si ocurre un error al cargar el archivo FXML.
     */
    @Override
    public void start(Stage stage) throws IOException {
        // Guardamos la referencia al Stage principal
        Proyecto_P1.stage = stage;

        // Cargamos la escena inicial desde el archivo "inicio.fxml"
        scene = new Scene(loadFXML("inicio"));

        // Asignamos la escena al Stage
        stage.setScene(scene);
        //stage.setResizable(false); // Descomentar si se desea bloquear el cambio de tamaño
        stage.setTitle("Distancia más cercana"); // Título de la ventana
        stage.show(); // Mostramos la ventana
    }

   /**
     * Cambia la raíz de la escena actual, permitiendo cambiar de vista
     * dentro de la misma ventana sin crear un nuevo Stage.
     * 
     * @param fxml Nombre del archivo FXML (sin extensión) a cargar.
     * @throws IOException Si ocurre un error al cargar el archivo.
     */
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Devuelve el nodo raíz actual de la escena (la vista actualmente mostrada).
     */
    public static Parent getRoot() {
        return scene.getRoot();
    }

    /**
     * Carga un archivo FXML ubicado en la carpeta "Vista".
     * 
     * @param fxml Nombre del archivo FXML (sin extensión).
     * @return El nodo raíz del archivo FXML cargado.
     * @throws IOException Si ocurre un error al leer el archivo.
     */
    private static Parent loadFXML(String fxml) throws IOException {
        // Cargamos el archivo FXML desde la ruta de recursos
        FXMLLoader fxmlLoader = new FXMLLoader(Proyecto_P1.class.getResource("/Vista/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Método principal del programa.
     * Lanza la aplicación JavaFX llamando automáticamente a start().
     */
    public static void main(String[] args) {
        launch();
    }

}
