package game;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import Unit.Cavalry;
import Unit.Melee;
import Unit.Ranged;
import Unit.Unit;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GamePlayScenePopups {
	FooFighters game;
	GamePlayScene gameplayScene;
	
	 // Other Screens
    String popupStyle;
    
    //Player Box
  	VBox playerBox;
  	ScrollPane playerUnitTextBoxScrollPane;
  	VBox playerUnitTextBox;
  	VBox playerAddUnitVBox;
  	Button closePlayerBoxButton;
	// Add Unit Box
	VBox addUnitButtons;
  	Button addUnitButton;
	Button meleeButton;
	Button rangedButton;
	Button cavalryButton;
	
	// Not Enough Funds Box
	VBox notEnoughFundsBox;
	Text notEnoughText;
	Button closeNotEnoughPopupButton;
	
	// Victory Box
	VBox victoryBox;
	HBox victoryHBox;
	Text victoryText;
	Text victoryText2;
	Text victoryText3;
	Button closeVictory;
	
	// Surrender Popup
	VBox surrenderBox;
	HBox surrenderTextHBox;
	Text surrenderText1; // Player name, ....
	Text surrenderText2; // ..., are you sure you want to surrender?
	HBox surrenderButtonHBox;
	Button surrenderButton1;
	Button surrenderButton2;
	
	// Unit info popup
	VBox unitInfoBox;
	Text unitInfoText1; // Unit type
	Text unitInfoText2; // Unit health
	Text unitInfoText3; // Unit curr mvmt points
	HBox unitInfoTextHBox;
	Text unitInfoText4; // Unit player
	Text unitInfoText5; // Unit player
	Text unitInfoText6; // Unit tile
	
	// Options popup
	VBox optionsBox;
	Text optionsText;
	Button quickSaveGameButton;
	Button openSaveGameAsBoxButton;
	Button surrenderButton;
	Button settingsButton;
	Button regenerateMapButton;
	Button goToMainScreenButton;
	Button exitGameButton2;
	Button closeOptionsButton;
	
    // Settings Popup
    VBox settingsBox;
	Text settingsText;	
	Button coordinatesButton;
	Button playerButton;
	Text mapZoomText;
	ScrollBar mapZoomScrollBar;
	Button closeSettingsButton;
	
	// Game saved Box
	VBox gameSavedBox;
	Text gameSavedText;
	Button closeGameSavedBox;
	
	// Save Game as Box
	VBox saveGameAsBox;
	Text saveGameAsText;
	HBox saveGameAsHBox;
	Text saveGameAsText2;
	RestrictiveTextField saveGameAsTextField;
	Text saveGameAsText1;
	Button saveGameAsButton;
	Button closeSaveGameAsBoxButton;
	
    // Zoom box
    HBox zoomBox;
    Button zoomOutButton;
    Text zoomText;
    Button zoomInButton;
	
	public GamePlayScenePopups(FooFighters game, Stage stage, double gameWidth, double gameHeight) {
		this.game = game;
		initializeGameplayScenePopups(gameWidth, gameHeight);
		setupEventHandlers(stage);
	}	
	
	public void initializeGameplayScenePopups(double gameWidth, double gameHeight) {
		popupStyle = "-fx-font-size: 18px;"
      			+"-fx-border-style: solid;"
      			+"-fx-border-width: 2px;"
      			+"-fx-border-radius: 5px;"
      			+"-fx-background-radius: 5px;"
      			+"-fx-padding: 25px;"
      			+"-fx-background-color: #E7EBF1;";
		
		// Zoom box
		zoomBox = new HBox(10);
		zoomBox.setStyle("-fx-font-size: 18px;"
		  		+"-fx-padding: 5px;"
		  		+"-fx-background-color: #E7EBF1;");
		zoomBox.setAlignment(Pos.CENTER);
		StackPane.setAlignment(zoomBox, Pos.TOP_LEFT);
		StackPane.setMargin(zoomBox, new Insets(10, 0, 0, 10));
	    zoomOutButton = new Button("-");
	    zoomText = new Text();
	    zoomInButton = new Button("+");
	    zoomBox.getChildren().addAll(zoomOutButton, zoomText, zoomInButton);
	    for(Node node: zoomBox.getChildren()) {
	    	double tempWidth = 0;
			double tempHeight = 0;
	    	if(tempWidth < node.getLayoutBounds().getWidth()) {
				tempWidth = node.getLayoutBounds().getWidth();
			}
			if(tempWidth < node.getLayoutBounds().getWidth()) {
				tempWidth = node.getLayoutBounds().getWidth();
			}
			zoomBox.setMaxWidth(tempWidth);
			zoomBox.setMaxHeight(tempHeight);
	    }
        
        //Player Box
        playerBox = new VBox(10);
        playerBox.setStyle("-fx-font-size: 18px;"
      			+"-fx-padding: 25px;"
      			+"-fx-background-color: #E7EBF1;");
        playerBox.setStyle(popupStyle);
  		playerBox.setMaxWidth(gameWidth*0.25);
  		playerBox.setMaxHeight(0);
  		playerUnitTextBoxScrollPane = new ScrollPane();
 		playerUnitTextBox = new VBox(10);
 		playerUnitTextBox.setStyle("-fx-padding: 10px;");
 		playerUnitTextBoxScrollPane.setStyle("-fx-background: #F1F4F7;");
 		playerUnitTextBoxScrollPane.setContent(playerUnitTextBox);
 		playerUnitTextBoxScrollPane.setMinHeight(gameHeight*0.25);
		// Add unit box
  		playerAddUnitVBox = new VBox(10);
  		addUnitButton = new Button("Add Unit");
  		closePlayerBoxButton = new Button("Close");
		playerAddUnitVBox.getChildren().addAll(addUnitButton, closePlayerBoxButton);
		addUnitButtons = new VBox(10);
		meleeButton = new Button("Melee (3 coins)");
		rangedButton = new Button("Ranged (4 coins)");
		cavalryButton = new Button("Cavalry (5 coins)");
		addUnitButtons.getChildren().addAll(meleeButton, rangedButton, cavalryButton);
		playerBox.getChildren().addAll(playerUnitTextBoxScrollPane, playerAddUnitVBox);
		
		// Not enough funds box
		notEnoughFundsBox = new VBox(10);
		notEnoughFundsBox.setStyle(popupStyle);
		notEnoughText = new Text("Not enough funds to purchase the unit :(");
		closeNotEnoughPopupButton = new Button("Ok");
		notEnoughFundsBox.getChildren().addAll(notEnoughText, closeNotEnoughPopupButton);
		notEnoughFundsBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
		
		// Unit info popup
		unitInfoBox = new VBox(5);
		unitInfoBox.setStyle("-fx-font-size: 18px;"
		  		+"-fx-padding: 5px;"
		  		+"-fx-background-color: #E7EBF1;");
		unitInfoText1 = new Text(); // Unit type
		unitInfoText2 = new Text(); // Unit health
		unitInfoText3 = new Text(); // Unit curr mvmt points
		unitInfoTextHBox = new HBox();
		unitInfoText4 = new Text("Player: "); // Unit player
		unitInfoText5 = new Text(); // Unit player
		unitInfoTextHBox.getChildren().addAll(unitInfoText4, unitInfoText5);
		unitInfoText6 = new Text("Tile: "); // Unit tile
		unitInfoBox.getChildren().addAll(unitInfoText1, unitInfoText2, unitInfoText3, unitInfoTextHBox, unitInfoText6);
		for(Node node: unitInfoBox.getChildren()) {
			double tempWidth = 0;
			double tempHeight = 0;
			if(node instanceof Text) {
				if(tempWidth < node.getLayoutBounds().getWidth()) {
					tempWidth = node.getLayoutBounds().getWidth();
				}
				tempHeight += node.getLayoutBounds().getHeight();
			}
			unitInfoBox.setMaxWidth(tempWidth);
			unitInfoBox.setMaxHeight(tempHeight);
		}
		//unitInfoBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
		StackPane.setAlignment(unitInfoBox, Pos.BOTTOM_LEFT);
		
		// Options popup
		optionsBox = new VBox(10);
		optionsBox.setPrefWidth(gameWidth * 0.25);
		optionsBox.setStyle(popupStyle);
		optionsBox.setAlignment(Pos.CENTER);
		optionsText = new Text("Options");
		quickSaveGameButton = new Button("Quick Save");
		openSaveGameAsBoxButton = new Button("Save Game As...");
		surrenderButton = new Button("Surrender");
		regenerateMapButton = new Button("Regenerate Map");
		settingsButton = new Button("Settings");
		goToMainScreenButton = new Button("Main Menu");
		exitGameButton2 = new Button("Exit Game");
		closeOptionsButton = new Button("Close");
		optionsBox.getChildren().addAll(optionsText, quickSaveGameButton, openSaveGameAsBoxButton, surrenderButton, settingsButton, goToMainScreenButton, exitGameButton2, closeOptionsButton);
		for(Node node: optionsBox.getChildren()) {
			if(node instanceof Button) {
				((Button)node).setMinWidth(optionsBox.getLayoutBounds().getWidth());
			}
		}
		optionsBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
		
		// Save Game
		gameSavedBox = new VBox(10);
		gameSavedBox.setStyle(popupStyle);
		gameSavedBox.setAlignment(Pos.CENTER);
		gameSavedText = new Text("Game Saved");
		closeGameSavedBox = new Button("Go Back");
		gameSavedBox.getChildren().addAll(gameSavedText, closeGameSavedBox);
		gameSavedBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
		
		// Save Game as Box
		saveGameAsBox = new VBox(10);
		saveGameAsBox.setStyle(popupStyle);
		saveGameAsBox.setAlignment(Pos.CENTER);
		saveGameAsText = new Text("Save game as");
		saveGameAsHBox = new HBox();
		saveGameAsHBox.setAlignment(Pos.CENTER);
		saveGameAsText2 = new Text("savedgames/");
		//saveGameAsTextField = new TextField("game_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")));
		saveGameAsTextField = new RestrictiveTextField();
		saveGameAsTextField.setMaxLength(47);
		//("game_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")));
		saveGameAsText1 = new Text(".json");
		saveGameAsHBox.getChildren().addAll(saveGameAsTextField);
		saveGameAsButton = new Button("Save Game");
		closeSaveGameAsBoxButton = new Button("Go Back");
		saveGameAsBox.getChildren().addAll(saveGameAsText, saveGameAsHBox, saveGameAsButton, closeSaveGameAsBoxButton);
		saveGameAsBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
		
		// Settings Popup
		settingsBox = new VBox(10);
		settingsBox.setStyle(popupStyle);
		settingsBox.setAlignment(Pos.CENTER);
		settingsText = new Text("Settings");	
		coordinatesButton = new Button("Show Coordinates");
		playerButton = new Button("Hide Player Names");
		closeSettingsButton = new Button("Go Back");
		settingsBox.getChildren().addAll(settingsText, coordinatesButton, /*playerButton,*/ closeSettingsButton);
		settingsBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
		
		// Surrender Popup
		surrenderBox = new VBox(10);
		surrenderBox.setStyle(popupStyle);
		surrenderBox.setAlignment(Pos.CENTER);
		surrenderTextHBox = new HBox();
		surrenderText1 = new Text(); // Player name, ....
		surrenderText2 = new Text(", are you sure you want to surrender?"); // ..., are you sure you want to surrender?
		surrenderTextHBox.getChildren().addAll(surrenderText1, surrenderText2);
		surrenderButtonHBox = new HBox(10);
		surrenderButtonHBox.setAlignment(Pos.CENTER);
		surrenderButton1 = new Button("Surrender");
		surrenderButton2 = new Button("Go back");
		surrenderButtonHBox.getChildren().addAll(surrenderButton1, surrenderButton2);
		surrenderBox.getChildren().addAll(surrenderTextHBox, surrenderButtonHBox);
		surrenderBox.setMinSize(gameWidth*0.25, gameWidth*0.25);
		surrenderBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
		
		// Victory popup
		victoryBox = new VBox(10);
		victoryBox.setStyle(popupStyle);
		victoryBox.setAlignment(Pos.CENTER);
		victoryHBox = new HBox();
		victoryHBox.setAlignment(Pos.CENTER);
		victoryText = new Text("Congratulations!");
		victoryText2 = new Text();
		victoryText3 = new Text(" Has Won!");
		victoryHBox.getChildren().addAll(victoryText2, victoryText3);
		closeVictory = new Button("Go to home screen");
		victoryBox.getChildren().addAll(victoryText, victoryHBox, closeVictory);
		victoryBox.setMaxSize(gameWidth*0.25, gameWidth*0.25);
	}
	
	public void setupEventHandlers(Stage stage) {
		// Hide player popup
		closePlayerBoxButton.setOnAction(event -> {
  			playerBox.setVisible(false);
  		});
    	// Show add unit box
  		addUnitButton.setOnAction(event -> {	
			if (!(playerAddUnitVBox.getChildren().contains(addUnitButtons))) {
				playerAddUnitVBox.getChildren().add(playerBox.getChildren().indexOf(addUnitButton)+2, addUnitButtons);
			}
			else {
				playerAddUnitVBox.getChildren().remove(addUnitButtons);
			}
		});
		// Add melee unit
		meleeButton.setOnAction(event -> {
			hidePopups();
			game.selectedTile = null;
			game.movementGuy.clearTileMarks();
			Melee tempUnit = new Melee();
			if(game.currPlayer.getMoney() >= tempUnit.getCost()) {
				// switch to select unit mode
				game.selectionAllowed = true;
				boolean side;
				if(game.currPlayer == game.player1) {
					side = true;
				}
				else {
					side = false;
				}
				game.movementGuy.markTilesToPlace(game.currPlayer, side);
				gameplayScene.renderMap();
				gameplayScene.setPlaceUnitMapClickEvent(stage, tempUnit, side);		
				gameplayScene.disableTopPanelButtons();
			}
			else {
				game.selectionAllowed = false;			
				gameplayScene.renderMap();
				notEnoughFundsBox.setVisible(true);
			}
		});	
		// Add ranged unit
		rangedButton.setOnAction(event -> {
			hidePopups();
			game.selectedTile = null;
			game.movementGuy.clearTileMarks();
			Ranged tempUnit = new Ranged();
			if(game.currPlayer.getMoney() >= tempUnit.getCost()) {
				hidePopups();
				// switch to select unit mode
				game.selectionAllowed = true;
				boolean side;
				if(game.currPlayer == game.player1) {
					side = true;
				}
				else {
					side = false;
				}
				game.movementGuy.markTilesToPlace(game.currPlayer, side);
				gameplayScene.renderMap();
				game.selectionAllowed = true;
				gameplayScene.setPlaceUnitMapClickEvent(stage, tempUnit, side);
				gameplayScene.disableTopPanelButtons();
			}
			else {
				game.selectionAllowed = false;			
				gameplayScene.renderMap();
				hidePopups();
				notEnoughFundsBox.setVisible(true);
			}
		});
		// Add cavalry unit
		cavalryButton.setOnAction(event -> {
			hidePopups();
			game.selectedTile = null;
			game.movementGuy.clearTileMarks();
			Cavalry tempUnit = new Cavalry();
			if(game.currPlayer.getMoney() >= tempUnit.getCost()) {
				hidePopups();
				// switch to select unit mode
				game.selectionAllowed = true;
				boolean side;
				if(game.currPlayer == game.player1) {
					side = true;
				}
				else {
					side = false;
				}
				game.movementGuy.markTilesToPlace(game.currPlayer, side);
				gameplayScene.renderMap();
				game.selectionAllowed = true;
				gameplayScene.setPlaceUnitMapClickEvent(stage, tempUnit, side);
				gameplayScene.disableTopPanelButtons();
			}
			else {
				game.selectionAllowed = false;			
				gameplayScene.renderMap();
				notEnoughFundsBox.setVisible(true);
			}
		});	
		// Hide not enough funds box -> show add unit box
		closeNotEnoughPopupButton.setOnAction(event -> {
			game.selectedTile = null;
			game.selectionAllowed = true;			
			game.movementGuy.clearTileMarks();
			gameplayScene.renderMap();
			hidePopups();
			playerBox.setVisible(true);
		});
		// Save Game
		quickSaveGameButton.setOnAction(event -> {
			hidePopups();
			gameplayScene.disableTopPanelButtons();
			//gameSavedText.setText("Game saved to " + SaveGame.saveGame(game));
			game.db.updateSavedGame(game.gameID, SaveGame.saveGame(game));
			//System.out.println(game.db.returnSavedGame(game.gameID).toString(4));
			System.out.println(game.db.returnGamesTableTest());
			gameSavedText.setText("Game saved as " + game.db.returnGameName(game.gameID));
			gameSavedBox.setVisible(true);
		});
		// Close Save Game Box -> Go back to options menu
		closeGameSavedBox.setOnAction(event -> {
			game.selectionAllowed = true;
			hidePopups();
			gameplayScene.enableTopPanelButtons();
			optionsBox.setVisible(true);
		});
		// Show settings
		settingsButton.setOnAction(event -> {
			game.selectionAllowed = false;
			game.selectedTile = null;
			game.selectionAllowed = false;			
			game.movementGuy.clearTileMarks();
			gameplayScene.renderMap();
			hidePopups();
			settingsBox.setVisible(true);
		});
		// Hide settings -> show options menu
		closeSettingsButton.setOnAction(event -> {
			game.selectionAllowed = true;
			hidePopups();
			optionsBox.setVisible(true);
		});
		// Show/hide coordinates
		coordinatesButton.setOnAction(event -> {
			if(game.showCoordinates == true) {
				game.showCoordinates = false;
				coordinatesButton.setText("Show Coordinates");
			}
			else if (game.showCoordinates == false){
				game.showCoordinates = true;
				coordinatesButton.setText("Hide Coordinates");
			}
			gameplayScene.renderMap();
		});
		// Show/hide player names
		/*playerButton.setOnAction(event -> {
			if(game.showPlayerNames == true) {
				game.showPlayerNames = false;
				playerButton.setText("Show Player Names");
			}
			else if (game.showPlayerNames == false){
				game.showPlayerNames = true;
				playerButton.setText("Hide Player Names");
			}
			gameplayScene.renderMap();
		});*/
		// Go to main menu (options)
		goToMainScreenButton.setOnAction(event -> {
			hidePopups();
			game.beginScene.resetBeginScene();
			stage.setScene(game.beginScene.sceneMainMenu);
			game.db.removeUnsavedGames();
		});
		// Exit game (Options menu)
		exitGameButton2.setOnAction(event -> {
			stage.close();
		});
		// Close options menu
		closeOptionsButton.setOnAction(event -> {
			game.selectionAllowed = true;
			hidePopups();
		});
		// Close victory popup
		closeVictory.setOnAction(event -> {
			hidePopups();
			game.beginScene.resetBeginScene();
			stage.setScene(game.beginScene.sceneMainMenu);
		});
		// Show Surrender Popup
		surrenderButton.setOnAction(event -> {
			hidePopups();
			String tempStr = "";
	    	if(game.currPlayer == game.player1) {
	    		surrenderText1.setFill(Color.BLUE);
	    	}
	    	else {
	    		surrenderText1.setFill(Color.ORANGE);
	    	}
	    	tempStr = game.currPlayer.getName(); 
	    	surrenderText1.setText(tempStr);
	    	surrenderBox.setVisible(true);
		});
		// Surrender
		surrenderButton1.setOnAction(event -> {
			hidePopups();
			game.surrender(game.currPlayer, stage);
		});
		// Go back to options
		surrenderButton2.setOnAction(event -> {
			hidePopups();
			optionsBox.setVisible(true);
		});
		// Zoom in
		zoomInButton.setOnAction(event -> {
			if(game.zoom < 2) {
				if(game.zoom < 1) {
					game.zoom += 0.25;
				}
				else {
					game.zoom += 0.5;
				}
			}
			gameplayScene.setCanvasSize();
			gameplayScene.renderMap();
			updateZoomBox();
			gameplayScene.mapBox.setHvalue(0.5);
    		gameplayScene.mapBox.setVvalue(0.5);
		});
		// Zoom out
		zoomOutButton.setOnAction(event -> {
			if(game.zoom > 0.5) {
				if(game.zoom <= 1) {
					game.zoom -= 0.25;
				}
				else {
					game.zoom -= 0.5;
				}
			}
			gameplayScene.setCanvasSize();
			gameplayScene.renderMap();
			updateZoomBox();
			gameplayScene.mapBox.setHvalue(0.5);
    		gameplayScene.mapBox.setVvalue(0.5);
		});
		// Open save game as box
		openSaveGameAsBoxButton.setOnAction(event -> {
			hidePopups();
			saveGameAsBox.setVisible(true);
			//saveGameAsTextField.setText(("game_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))));
			saveGameAsTextField.setText(game.db.createGameName(game.player1, game.player2));
		});
		// Save Game as....
		saveGameAsButton.setOnAction(event -> {
			System.out.println(game.gameID);
			hidePopups();
			gameplayScene.disableTopPanelButtons();
			game.db.updateSavedGame2(game.gameID, saveGameAsTextField.getText(), SaveGame.saveGame(game));
			//System.out.println(game.db.returnSavedGame(game.gameID).toString(4));
			//System.out.println(game.db.returnGamesTable());
			gameSavedBox.setVisible(true);	
			gameSavedText.setText("Game saved as " + game.db.returnGameName(game.gameID));
			
		});
		// go back to options menu
		closeSaveGameAsBoxButton.setOnAction(event -> {
			saveGameAsBox.setVisible(false);
			optionsBox.setVisible(true);
		});
	}
	
	public void updateUnitInfoPopup() {
    	if (game.selectedTile != null && game.selectedTile.hasUnit()) {
    		Unit tempUnit = game.selectedTile.getUnit();
    		if(tempUnit instanceof Melee) {
    			unitInfoText1.setText("Melee"); // Unit type
    		}
    		else if(tempUnit instanceof Ranged) {
    			unitInfoText1.setText("Ranged"); // Unit type
    		}
    		else if(tempUnit instanceof Cavalry) {
    			unitInfoText1.setText("Cavalry"); // Unit type
    		}
	    	unitInfoText2.setText("Health: " + String.valueOf(tempUnit.getHealth())); // Unit health
	    	unitInfoText3.setText("Movement Range: " + String.valueOf(tempUnit.getCurrMovementRange())); // Unit curr mvmt points
	    	unitInfoText5.setText(game.currPlayer.getName()); // Unit player
	    	if(game.currPlayer == game.player1) {
	    		unitInfoText5.setFill(Color.BLUE);
	    	}
	    	else {
	    		unitInfoText5.setFill(Color.ORANGE);
	    	}
	    	unitInfoText6.setText("Tile: " + game.selectedTile.toString()); // Unit tile
    	}
    }  
	
	public void updatePlayerBox(Stage stage) {
    	String tempStr2 = "";
    	tempStr2 = "$ " + game.currPlayer.getMoney();
    	gameplayScene.playerMoneyText.setText(tempStr2);
    	playerUnitTextBox.getChildren().removeAll(playerUnitTextBox.getChildren());
    	if(game.currPlayer.getUnits().isEmpty()) {
    		playerUnitTextBox.getChildren().add(new Text("No units"));
    	}
    	else {
	    	for (Unit unit: game.currPlayer.getUnits()) {
	    		Text tempUnitText = new Text(unit.toStringPlayerVBox());
	    		playerUnitTextBox.getChildren().add(tempUnitText);
	    	}
    	}
    }
	
	public void hidePopups() {
		if(playerBox.isVisible()) {
			playerBox.setVisible(false);
		}
		if(notEnoughFundsBox.isVisible()) {
			notEnoughFundsBox.setVisible(false);
		}
		if(victoryBox.isVisible()) {
			victoryBox.setVisible(false);
		}
		if(surrenderBox.isVisible()) {
			surrenderBox.setVisible(false);
		}
		if(unitInfoBox.isVisible()) {
			unitInfoBox.setVisible(false);
		}
		if(optionsBox.isVisible()) {
			optionsBox.setVisible(false);
		}
		if(settingsBox.isVisible()) {
			settingsBox.setVisible(false);
		}
		if(gameSavedBox.isVisible()) {
			gameSavedBox.setVisible(false);
		}
		if(saveGameAsBox.isVisible()) {
			saveGameAsBox.setVisible(false);
		}	
    }
	
	public void updateZoomBox() {
    	zoomText.setText(String.valueOf(game.zoom) + "x");
    }
	
}
