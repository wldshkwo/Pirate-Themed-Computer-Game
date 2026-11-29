package game;
import Player.Player;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;
import map.HexMap;
import map.HexTile;

public class FooFighters {
	String fileLocation;
	
	// variables
	int gameID;
	int turnCount;
	int mapSize;
	int unitsCreated;
	double screenWidth;
	double screenHeight;
	double gameWidth;
	double gameHeight;
	double canvasWidth;
	double canvasHeight;
	double canvasCenterX;
	double canvasCenterY;
	double spriteSize;
	double zoom;
	double fragmentation;
	double xOffset;
	double yOffset;
	
	// objects
	Player player1;
	Player player2;
	Player[] players;
	Player currPlayer = player1;
	HexMap map;
	HexTile selectedTile = null;
	MovementHandler movementGuy;
	
	// flags
	boolean selectionAllowed;
	boolean textMap;
	boolean showCoordinates;

	// scenes
	BeginScene beginScene;
	GamePlayScene gameplayScene;
	GamePlayScenePopups gameplayScenePopups;
	
	// database
	DatabaseConnector db;
	
	public FooFighters(Stage gameScreen, String fileLocation) {
		this.fileLocation = fileLocation;
    	spriteSize = 49;
    	screenWidth = Screen.getPrimary().getVisualBounds().getWidth();
    	screenHeight = Screen.getPrimary().getVisualBounds().getHeight();
    	gameWidth = screenWidth;
    	gameHeight = screenHeight;
    	gameScreen.setWidth(gameWidth);
    	gameScreen.setHeight(gameHeight);
    	
    	beginScene = new BeginScene(this, gameScreen);
    	gameplayScenePopups = new GamePlayScenePopups(this, gameScreen, gameWidth, gameHeight);
    	gameplayScene = new GamePlayScene(this, gameplayScenePopups, gameScreen, gameWidth, gameHeight);
    	gameplayScenePopups.gameplayScene = gameplayScene;
		
        gameScreen.setScene(beginScene.sceneMainMenu);
        gameScreen.setTitle("Pirate Bay");
        gameScreen.show();
        setOnStandardActions(gameScreen);
        //gameplayScene.setTopPanelButtonEvents(gameScreen);
        gameplayScene.setDefaultMapClickEvent(gameScreen);
        db = new DatabaseConnector(fileLocation);
	}
    
    public void setOnStandardActions(Stage stage) {
    	// Begin game
		beginScene.beginButton.setOnAction(event -> {
			if(beginScene.text1Field.getText().equals(beginScene.text2Field.getText())) {
				beginScene.samePlayerNamesLabel.setVisible(true);
				javafx.application.Platform.runLater(() -> {
		            if (beginScene.samePlayerNamesLabel.isVisible()) {
		                 beginScene.sceneMainMenu.removeEventFilter(KeyEvent.KEY_TYPED, beginScene.myMouseClickHandler);
		                 beginScene.sceneMainMenu.addEventFilter(KeyEvent.KEY_TYPED, beginScene.myMouseClickHandler);
		                 //System.out.println("Hide filter added via Platform.runLater.");
		            }
		        });
			}
			else {
				prepareGame(stage);
			}
    	});
    }
    
    public void prepareGame(Stage stage) {
    	// reset variables
    	gameID = 0;
		zoom = 1;
		turnCount = 1;
		unitsCreated = 0;
		selectionAllowed = true;
		textMap = false;
		showCoordinates = false;
		
		// objects
		player1 = new Player();
		player2 = new Player();
		map = new HexMap();
		movementGuy = new MovementHandler(player1, player2, map);
    	players = new Player[2];
    	players[0] = player1;
    	players[1] = player2;
		currPlayer = players[0];
		mapSize = (int)(beginScene.sizeBar.getValue());
		fragmentation = ((double)((int)(beginScene.mapGapsBar.getValue()*10))/10.0);
 		map.generateMap(mapSize, fragmentation); 
		player1.setName(beginScene.text1Field.getText());
		player2.setName(beginScene.text2Field.getText());
		player1.setMoney(mapSize*4);
		player2.setMoney(mapSize*4);
		
		// javafx
		gameplayScene.setCanvasSize();
		canvasCenterX = gameplayScene.mapCanvas.getWidth()/2.0-spriteSize;
		canvasCenterY = gameplayScene.mapCanvas.getHeight()/2.0-spriteSize;
		gameplayScene.gc = gameplayScene.mapCanvas.getGraphicsContext2D();
		gameplayScene.renderMap();
		gameplayScene.renderMap();
		gameplayScene.mapBox.setHvalue(0.5);
		gameplayScene.mapBox.setVvalue(0.5);
		gameplayScenePopups.updateZoomBox();
		gameplayScene.turnText.setText(gameplayScene.str1 + turnCount);
		gameplayScene.playerText.setText(currPlayer.getName());
		if(currPlayer == player1) {
			gameplayScene.playerText.setFill(Color.BLUE);
		}
		else if (currPlayer == player2) {
			gameplayScene.playerText.setFill(Color.ORANGE);
		}
		gameplayScene.enableTopPanelButtons();
		gameplayScenePopups.hidePopups();
		gameplayScenePopups.updatePlayerBox(stage);
		stage.setScene(gameplayScene.sceneMap);
		if (beginScene.beginBox.getChildren().contains(beginScene.advMapSetBox)) {
			beginScene.beginBox.getChildren().remove(beginScene.advMapSetBox);
		}
		gameplayScenePopups.coordinatesButton.setText("Show Coordinates");
		
		// database
		db.addPlayer(player1);
		db.addPlayer(player2);
		db.addGame(this);
        gameID = db.returnGameID();
		gameplayScene.gameIdStr = "Game ID: " + gameID + " ";
		gameplayScene.gameIDLabel.setText(gameplayScene.gameIdStr);
    }
    
    public void victory(Stage stage) {
    	if(!(player1.hasUnits())) {
    		db.updateWinner(gameID, turnCount, player2);
			db.incrementGamesWon(player2.getName());
    		selectionAllowed = false;	
    		gameplayScenePopups.victoryText2.setText(player2.getName());
    		gameplayScenePopups.victoryText2.setFill(Color.ORANGE);
    		gameplayScenePopups.victoryBox.setVisible(true);
    		gameplayScene.disableTopPanelButtons();
        	//System.out.println(db.returnGamesTableTest());
        	//System.out.println(db.returnPlayersTableTest());
    		
    	}
    	else if(!(player2.hasUnits())) {
    		db.updateWinner(gameID, turnCount, player1);
    		db.incrementGamesWon(player1.getName());
    		selectionAllowed = false;
    		gameplayScenePopups.victoryText2.setText(player1.getName());
    		gameplayScenePopups.victoryText2.setFill(Color.BLUE);
    		gameplayScenePopups.victoryBox.setVisible(true);
    		gameplayScene.disableTopPanelButtons();
        	//System.out.println(db.returnGamesTableTest());
        	//System.out.println(db.returnPlayersTableTest());
    	}
    }

    public void surrender(Player player, Stage stage) {
		if(player.equals(players[0])) {
			db.updateWinner(gameID, turnCount, player2);
			db.incrementGamesWon(player2.getName());
			gameplayScenePopups.victoryText2.setText(player2.getName());
			gameplayScenePopups.victoryText2.setFill(Color.ORANGE);
		}
		else if(player.equals(players[1])) {
			db.updateWinner(gameID, turnCount, player1);
			db.incrementGamesWon(player2.getName());
			gameplayScenePopups.victoryText2.setText(player1.getName());
			gameplayScenePopups.victoryText2.setFill(Color.BLUE);
		}
		selectionAllowed = false;	
		gameplayScenePopups.victoryBox.setVisible(true);
		gameplayScene.disableTopPanelButtons();	
	}
}
