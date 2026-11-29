package game;
import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;

import javafx.application.Application;
import javafx.stage.Stage;

public class PlayFooFighters extends Application {
    @Override
    public void start(Stage gameScreen) {
    	String fileLocation = null;
    	try {
    		URL url = PlayFooFighters.class.getProtectionDomain().getCodeSource().getLocation();
            File jarFile = new File(url.toURI());
            fileLocation = jarFile.getParent();
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
    	System.out.println(".JAR file directory: " + fileLocation);
    	new FooFighters(gameScreen, fileLocation);
    }
    
    public static void main(String[] args) { 
        launch(args);
    }
}
