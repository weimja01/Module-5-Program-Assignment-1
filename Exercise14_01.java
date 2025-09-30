/*Jeff Weimer
 * SDEV 200
 * 9/30/2025
 */
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Exercise14_01 extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Create a GridPane
        GridPane pane = new GridPane();
        
        // Create ImageViews for the four flags
        ImageView germanyFlag = new ImageView(new Image("https://flagcdn.com/w320/de.png"));
        ImageView chinaFlag = new ImageView(new Image("https://flagcdn.com/w320/cn.png"));
        ImageView franceFlag = new ImageView(new Image("https://flagcdn.com/w320/fr.png"));
        ImageView usaFlag = new ImageView(new Image("https://flagcdn.com/w320/us.png"));
        
        // Set preferred size for images
        germanyFlag.setFitWidth(250);
        germanyFlag.setFitHeight(167);
        chinaFlag.setFitWidth(250);
        chinaFlag.setFitHeight(167);
        franceFlag.setFitWidth(250);
        franceFlag.setFitHeight(167);
        usaFlag.setFitWidth(250);
        usaFlag.setFitHeight(167);
        
        // Preserve aspect ratio
        germanyFlag.setPreserveRatio(true);
        chinaFlag.setPreserveRatio(true);
        franceFlag.setPreserveRatio(true);
        usaFlag.setPreserveRatio(true);
        
        // Add images to grid pane (column, row)
        pane.add(germanyFlag, 0, 0); 
        pane.add(chinaFlag, 1, 0); 
        pane.add(franceFlag, 0, 1);   
        pane.add(usaFlag, 1, 1);     
        
        // Set gaps between images
        pane.setHgap(5);
        pane.setVgap(5);
        
        // Create a scene and place it in the stage
        Scene scene = new Scene(pane);
        primaryStage.setTitle("Exercise14_01");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}