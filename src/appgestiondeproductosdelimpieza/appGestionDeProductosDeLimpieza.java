

package appgestiondeproductosdelimpieza;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class appGestionDeProductosDeLimpieza extends Application{
    
    @Override
    public void start(Stage stage) throws Exception {
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formularioPrincipal.fxml"));
        
        Scene scene = new Scene(loader.load());
        
        stage.setScene(scene);
        
        stage.setTitle("Sistema de Gestion de Productos de Limpieza - Ana");
        
        stage.show();
        
    }


    public static void main(String[] args) {
        
        Application.launch(args);
        
    }

}
