package game;
import java.util.ArrayList;
import java.util.Map;

import Player.Player;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class BeginScene{
	int gameData;
	
	FooFighters game;
	VBox beginBox;
	Label titleText;
	VBox player1BeginBox;
	VBox player2BeginBox;
	VBox mapSizeBeginBox;
	Label enter1Text;
	Label enter2Text;
	RestrictiveTextField text1Field;
	RestrictiveTextField text2Field;
	Label samePlayerNamesLabel;
	Button advancedMapSettingsButton;
	Button beginButton;
	Button loadGameButton;
	Button gameDataButton;
	Button exitGameButton;
	// Advanced map settings
	Popup advancedMapSettigs;
	VBox advMapSetBox;
	HBox sizeBarHBox;
	Label sizeText;
	Label advMapSetLabel;
	Label sizeBarVal;
	ScrollBar sizeBar;
	VBox mapGapsBeginBox;
	HBox mapGapsHBox;
	Label mapGapsLabel;
	Label mapGapsLabel2;
	ScrollBar mapGapsBar;
	// Load Game
	VBox loadGameBox;
	Text loadGameBoxTitle;
	Label loadGameBoxGameIDLabel;
	Label loadGameBoxGameNameLabel;
	ScrollPane loadGameScrollPane;
	GridPane loadGameGridPane;
	Button closeLoadGameMenu;
	// Game Data
	VBox gameDataVBox;
	Label gameDataLabel;
	HBox gameDataTopBox;
	Button gameDataPlayerButton;
	Button gameDataGameButton;
	Button gameDataCloseButton;
	ScrollPane gameDataScrollPane;
	GridPane gameDataPlayerGridPane;
	Label gameDataPlayerGridPanePlayerID;
	Label gameDataPlayerGridPanePlayerName;
	Label gameDataPlayerGridPaneGamesWon;
	GridPane gameDataGameGridPane;
	Label gameDataGameGridPaneGameID;
	Label gameDataGameGridPaneName;
	Label gameDataGameGridPaneTurns;
	Label gameDataGameGridPanePlayer1;
	Label gameDataGameGridPanePlayer2;
	Label gameDataGameGridPaneWinner;
	
	// Scenes
    Scene sceneMainMenu;
    Scene sceneLoadGame;
    Scene sceneGameData;
    
    EventHandler<KeyEvent> myMouseClickHandler;
	
	public BeginScene(FooFighters game, Stage stage) {	
		this.game = game;
		initializeBeginScene(stage);
		setupEventHandlers(stage);
	}
	
	public void initializeBeginScene(Stage stage) {
		beginBox = new VBox(10);
		beginBox.setAlignment(Pos.CENTER);
		beginBox.setStyle("-fx-font-size: 24px;"
				+"-fx-background-color: #E7EBF1;");
		beginBox.setPrefHeight(game.gameHeight);
		beginBox.setPrefWidth(game.gameWidth);	
		titleText = new Label("Pirate Bay");
		titleText.setStyle("-fx-font-size: 60px;"
						+"-fx-text-fill: #122A42;"
						+ "-fx-font-weight: bold;");
		// Player 1
    	player1BeginBox = new VBox(5);
    	player1BeginBox.maxWidthProperty().bind(beginBox.widthProperty().multiply(0.25));
    	enter1Text = new Label();
    	enter1Text.setText("Left Player Name");
    	//text1Field = new TextField();
    	text1Field = new RestrictiveTextField();
    	text1Field.setText("Player 1");
    	text1Field.setMaxLength(16);
    	player1BeginBox.getChildren().addAll(enter1Text, text1Field);	
    	// Player 2
    	player2BeginBox = new VBox(5);
    	player2BeginBox.maxWidthProperty().bind(beginBox.widthProperty().multiply(0.25));
    	enter2Text = new Label();
    	enter2Text.setText("Right Player Name"); 
    	//text2Field = new TextField();
    	text2Field = new RestrictiveTextField();
    	text2Field.setText("Player 2");
    	text2Field.setMaxLength(16);
    	samePlayerNamesLabel = new Label("Player names can't be the same!");
    	samePlayerNamesLabel.setVisible(false);
    	player2BeginBox.getChildren().addAll(enter2Text, text2Field);
    	// Advanced map settings
    	advancedMapSettingsButton = new Button("Map Settings");
		advMapSetBox = new VBox(10);
		advMapSetBox.setStyle("-fx-font-size: 24px;"
			    +"-fx-border-radius: 10px;"
			    +"-fx-background-radius: 10px;"
				+"-fx-background-color: #E7EBF1;");
		advMapSetLabel = new Label("Advanced Map Settings");
		// Map size
    	mapSizeBeginBox = new VBox(5);
    	advMapSetBox.prefWidthProperty().bind(beginBox.widthProperty().multiply(1.0/3.0));
    	advMapSetBox.maxWidthProperty().bind(beginBox.widthProperty().multiply(1.0/3.0));
    	sizeBarHBox = new HBox(5);
    	sizeText = new Label();
    	sizeText.setText("Select size:");
    	sizeBarVal = new Label("5");
    	sizeBar = new ScrollBar();
    	sizeBar.setMin(5);
    	sizeBar.setMax(10);
    	sizeBar.setValue(5);
    	sizeBar.setUnitIncrement(1); // Scroll by one "step"
    	sizeBar.setBlockIncrement(1);
    	sizeBar.valueProperty().addListener((obs, oldValue, newValue) -> {
			sizeBar.setValue(newValue.intValue());
            sizeBarVal.setText(String.valueOf((newValue.intValue())));
	    });
    	sizeBarHBox.getChildren().addAll(sizeText, sizeBarVal);
    	mapSizeBeginBox.getChildren().addAll(sizeBarHBox, sizeBar);
    	// Map gaps
    	mapGapsBeginBox = new VBox(5);
    	mapGapsHBox = new HBox(5);
		mapGapsLabel = new Label("Fragmentation : ");
		mapGapsLabel2 = new Label("None");
		mapGapsHBox.getChildren().addAll(mapGapsLabel, mapGapsLabel2);
		mapGapsBar = new ScrollBar();
		mapGapsBar.setMin(0);
		mapGapsBar.setMax(0.3);
		mapGapsBar.setValue(0);
		mapGapsBar.setUnitIncrement(0.1); // Scroll by one "step"
		mapGapsBar.setBlockIncrement(0.1);
		mapGapsBar.valueProperty().addListener((obs, oldValue, newValue) -> {
			String tempStr = "";
			double tempVal = newValue.doubleValue();
			mapGapsBar.setValue(((double)((int)(newValue.doubleValue() * 10)))/10);
			// 0
			if(tempVal < 0.1) {
				tempStr = "None";
			}
			// 0.1
			else if(tempVal < 0.2) {
				tempStr = "Low";
			}
			// 0.2
			else if(tempVal < 0.3) {
				tempStr = "Medium";
			}
			// 0.3
			else {
				tempStr = "High";
			}
			mapGapsLabel2.setText(tempStr);
        });
		mapGapsBeginBox.getChildren().addAll(mapGapsHBox, mapGapsBar);
		advMapSetBox.getChildren().addAll(mapSizeBeginBox, mapGapsBeginBox); 
    	beginButton = new Button("Start New Game!");
    	// Load Game
    	loadGameButton = new Button("Load Game");
    	// Game stats
    	gameDataButton = new Button("Game Data");
    	// Exit Game
    	exitGameButton = new Button("Exit Game");
    	// Begin box
    	beginBox.getChildren().addAll(titleText, player1BeginBox, player2BeginBox, advancedMapSettingsButton, beginButton, loadGameButton, gameDataButton, exitGameButton);
    	
    	// Load Game Menu
    	loadGameBox = new VBox(10);
    	loadGameBox.setStyle("-fx-font-size: 24px;"
				+"-fx-background-color: #E7EBF1;");
    	loadGameBox.setAlignment(Pos.CENTER);
    	loadGameBoxTitle = new Text("Saved Games");
    	loadGameBoxGameIDLabel = new Label("Game ID");
    	loadGameBoxGameNameLabel = new Label("Game Name");
    	loadGameScrollPane = new ScrollPane();
    	loadGameScrollPane.setStyle("-fx-background: #F1F4F7;");
    	loadGameScrollPane.setMaxWidth(game.gameWidth * (2.0/3.0));
    	loadGameScrollPane.setPrefHeight(game.gameHeight * 0.75);
    	loadGameScrollPane.setMaxHeight(game.gameHeight * 0.75);
    	loadGameGridPane = new GridPane();
    	loadGameGridPane.setPadding(new Insets(10, 10, 10, 10));
    	loadGameScrollPane.setContent(loadGameGridPane);
    	loadGameGridPane.setHgap(10);
    	loadGameGridPane.setVgap(20);
    	closeLoadGameMenu = new Button("Main Menu");
    	loadGameBox.getChildren().addAll(loadGameBoxTitle, loadGameScrollPane, closeLoadGameMenu);
    	
    	sceneMainMenu = new Scene(beginBox);
    	sceneLoadGame = new Scene(loadGameBox);
    	
    	myMouseClickHandler = event -> {
            // Your logic to hide the node
    		//System.out.println("Scene clicked, hiding node.");
            samePlayerNamesLabel.setVisible(false); // Assuming 'nodeToHide' is your target node
            if (sceneMainMenu != null) {
            	sceneMainMenu.removeEventFilter(KeyEvent.KEY_TYPED, myMouseClickHandler);
                //System.out.println("Mouse click filter removed.");
            } else {
                 System.err.println("Warning: Could not get scene to remove filter.");
            }
        };
        
        // Game Data
    	gameDataVBox = new VBox(10);
    	gameDataVBox.setAlignment(Pos.CENTER);
    	gameDataVBox.setStyle("-fx-font-size: 24px;"
				+"-fx-background-color: #E7EBF1;");
    	gameDataLabel = new Label("Game Data");
    	gameDataTopBox = new HBox(10);
    	gameDataTopBox.setAlignment(Pos.CENTER);
    	gameDataPlayerButton = new Button("Players");
    	gameDataGameButton = new Button("Games");
    	gameDataCloseButton = new Button("Main Menu");
    	gameDataTopBox.getChildren().addAll(gameDataPlayerButton, gameDataGameButton, gameDataCloseButton);
    	gameDataScrollPane = new ScrollPane();
    	gameDataScrollPane.setFitToWidth(true);
    	gameDataScrollPane.setStyle("-fx-background: #F1F4F7;");
    	gameDataScrollPane.setMaxWidth(game.gameWidth * 0.8);
    	gameDataScrollPane.setPrefHeight(game.gameHeight * 0.75);
    	gameDataScrollPane.setMaxHeight(game.gameHeight * 0.75);
    	gameDataPlayerGridPane = new GridPane();
    	gameDataPlayerGridPane.setPadding(new Insets(10, 10, 10, 10));
    	gameDataPlayerGridPane.setHgap(10);
    	gameDataPlayerGridPane.setVgap(5);
    	gameDataPlayerGridPanePlayerID = new Label("Player ID");
    	gameDataPlayerGridPanePlayerName = new Label("Player Name");
    	gameDataPlayerGridPaneGamesWon = new Label("Games Won");
    	gameDataPlayerGridPane.add(gameDataPlayerGridPanePlayerID, 0, 0);
    	gameDataPlayerGridPane.add(gameDataPlayerGridPanePlayerName, 1, 0);
    	gameDataPlayerGridPane.add(gameDataPlayerGridPaneGamesWon, 2, 0);
    	gameDataGameGridPane = new GridPane();
    	gameDataGameGridPane.setPadding(new Insets(10, 10, 10, 10));
    	gameDataGameGridPane.setHgap(10);
    	gameDataGameGridPane.setVgap(5);
    	gameDataGameGridPaneGameID = new Label("Game ID");
    	gameDataGameGridPaneName = new Label("Game Name");
    	gameDataGameGridPaneTurns = new Label("Turns");
    	gameDataGameGridPanePlayer1 = new Label("Player 1");
    	gameDataGameGridPanePlayer2 = new Label ("Player 2");
    	gameDataGameGridPaneWinner = new Label("Winner");
    	gameDataGameGridPane.add(gameDataGameGridPaneGameID, 0, 0);
    	gameDataGameGridPane.add(gameDataGameGridPaneName, 1, 0);
    	gameDataGameGridPane.add(gameDataGameGridPaneTurns, 2, 0);
    	gameDataGameGridPane.add(gameDataGameGridPanePlayer1, 3, 0);
    	gameDataGameGridPane.add(gameDataGameGridPanePlayer2, 4, 0);
    	gameDataGameGridPane.add(gameDataGameGridPaneWinner, 5, 0);
    	gameDataVBox.getChildren().addAll(gameDataLabel, gameDataTopBox, gameDataScrollPane);
    	sceneGameData = new Scene(gameDataVBox);
	}
	
	public void setupEventHandlers(Stage stage) {
		// Show map settings
		advancedMapSettingsButton.setOnAction(event -> {
			if (!(beginBox.getChildren().contains(advMapSetBox))) {
				advancedMapSettingsButton.setText("Close Map Settings");
				beginBox.getChildren().add(beginBox.getChildren().indexOf(advancedMapSettingsButton)+1, advMapSetBox);
			}
			else {
				advancedMapSettingsButton.setText("Map Settings");
				beginBox.getChildren().remove(advMapSetBox);
			}
		});
		// Exit game (Main Menu)
		exitGameButton.setOnAction(event -> {
			stage.close();
		});
		// load game
		loadGameButton.setOnAction(event -> {
			updateLoadGameBox(stage);
			stage.setScene(sceneLoadGame);
			
		});
		closeLoadGameMenu.setOnAction(event -> {
			stage.setScene(sceneMainMenu);
		});
		// game data
		gameDataButton.setOnAction(event -> {
			stage.setScene(sceneGameData);
		});
		gameDataCloseButton.setOnAction(event -> {
    		gameDataPlayerButton.setDisable(false);
    		gameDataGameButton.setDisable(false);
    		gameDataScrollPane.setContent(null);
			stage.setScene(sceneMainMenu);
		});
		gameDataPlayerButton.setOnAction(event -> {
			gameDataPlayerButton.setDisable(true);
			gameDataGameButton.setDisable(false);
			updatePlayerDataBox();
			gameDataScrollPane.setContent(gameDataPlayerGridPane);
		});
		gameDataGameButton.setOnAction(event -> {
			gameDataGameButton.setDisable(true);
			gameDataPlayerButton.setDisable(false);
			updateGameDataBox();
			gameDataScrollPane.setContent(gameDataGameGridPane);
		});
	}
	
	public void updateLoadGameBox(Stage stage) {
		loadGameGridPane.getChildren().removeAll(loadGameGridPane.getChildren());
		loadGameGridPane.add(loadGameBoxGameIDLabel, 0, 0);
		loadGameGridPane.add(loadGameBoxGameNameLabel, 1, 0);
		loadGameGridPane.setAlignment(Pos.CENTER);
		int count = 0;
		Map<Integer,String> savedGames = game.db.getSavedGames();
		for (Integer key: savedGames.keySet()) {
			Label tempLabel1 = new Label(String.valueOf(key));
			loadGameGridPane.add(tempLabel1, count%3, count/3+1);
			count++;
			Label tempLabel2 = new Label(savedGames.get(key));
			loadGameGridPane.add(tempLabel2, count%3, count/3+1);
			count++;
			Button tempButton = new Button("Open Save");
			tempButton.setOnAction(event -> {
				game.zoom = 1;
    			game.selectionAllowed = true;
    			game.showCoordinates = false;
				LoadGame.loadGame(game, key);
				game.players = new Player[2];
		    	game.players[0] = game.player1;
		    	game.players[1] = game.player2;
				game.gameplayScene.setCanvasSize();
				game.canvasCenterX = game.gameplayScene.mapCanvas.getWidth()/2.0-game.spriteSize;
				game.canvasCenterY = game.gameplayScene.mapCanvas.getHeight()/2.0-game.spriteSize;
				game.gameplayScene.gc = game.gameplayScene.mapCanvas.getGraphicsContext2D();
				game.gameplayScene.renderMap();
				game.gameplayScene.renderMap();
				game.gameplayScene.turnText.setText(game.gameplayScene.str1 + game.turnCount);
				game.gameplayScene.playerText.setText(game.currPlayer.getName());
	    		if(game.currPlayer == game.player1) {
	    			game.gameplayScene.playerText.setFill(Color.BLUE);
				}
				else {
					game.gameplayScene.playerText.setFill(Color.ORANGE);
				}
	    		game.gameplayScenePopups.updatePlayerBox(stage);
	    		game.gameplayScenePopups.updateZoomBox();
	    		stage.setScene(game.gameplayScene.sceneMap);
	    		game.gameplayScenePopups.hidePopups();
	    		game.gameplayScene.mapBox.setHvalue(0.5);
	    		game.gameplayScene.mapBox.setVvalue(0.5);
	    		game.gameplayScene.enableTopPanelButtons();
	    		if (beginBox.getChildren().contains(advMapSetBox)) {
				beginBox.getChildren().remove(advMapSetBox);
	    		}
	    		game.gameplayScenePopups.coordinatesButton.setText("Show Coordinates");
	    		game.gameplayScene.gameIdStr = "Game ID: " + game.gameID + " ";
	    		game.gameplayScene.gameIDLabel.setText(game.gameplayScene.gameIdStr);
			});
			loadGameGridPane.add(tempButton, count%3, count/3+1);
			count++;
		}
	}
	
	public void updatePlayerDataBox() {
		gameDataPlayerGridPane.getChildren().removeAll(gameDataPlayerGridPane.getChildren());
		gameDataPlayerGridPane.add(gameDataPlayerGridPanePlayerID, 0, 0);
    	gameDataPlayerGridPane.add(gameDataPlayerGridPanePlayerName, 1, 0);
    	gameDataPlayerGridPane.add(gameDataPlayerGridPaneGamesWon, 2, 0);
		ArrayList<String[]> playerData = game.db.returnPlayersTable();
		for(int i = 0, j = 1; i < playerData.size(); i++, j++) {
	    	gameDataPlayerGridPane.add(new Label(playerData.get(i)[0]), 0, j);
	    	gameDataPlayerGridPane.add(new Label(playerData.get(i)[1]), 1, j);
	    	gameDataPlayerGridPane.add(new Label(playerData.get(i)[2]), 2, j);
		}
	}
	
	public void updateGameDataBox() {
		gameDataGameGridPane.getChildren().removeAll(gameDataGameGridPane.getChildren());
    	gameDataGameGridPane.add(gameDataGameGridPaneGameID, 0, 0);
    	gameDataGameGridPane.add(gameDataGameGridPaneName, 1, 0);
    	gameDataGameGridPane.add(gameDataGameGridPaneTurns, 2, 0);
    	gameDataGameGridPane.add(gameDataGameGridPanePlayer1, 3, 0);
    	gameDataGameGridPane.add(gameDataGameGridPanePlayer2, 4, 0);
    	gameDataGameGridPane.add(gameDataGameGridPaneWinner, 5, 0);
    	ArrayList<String[]> gameData = game.db.returnGamesTable();
		for(int i = 0, j = 1; i < gameData.size(); i++, j++) {
			gameDataGameGridPane.add(new Label(gameData.get(i)[0]), 0, j);
			gameDataGameGridPane.add(new Label(gameData.get(i)[1]), 1, j);
			gameDataGameGridPane.add(new Label(gameData.get(i)[2]), 2, j);
			gameDataGameGridPane.add(new Label(gameData.get(i)[3]), 3, j);
			gameDataGameGridPane.add(new Label(gameData.get(i)[4]), 4, j);
			gameDataGameGridPane.add(new Label(gameData.get(i)[5]), 5, j);
		}
	}
	
	public void resetBeginScene() {
		game.beginScene.text1Field.setText("Player 1");
		game.beginScene.text2Field.setText("Player 2");
		advancedMapSettingsButton.setText("Map Settings");
		sizeBar.setValue(5);
		mapGapsBar.setValue(0);
		if (beginBox.getChildren().contains(advMapSetBox)) {
			beginBox.getChildren().remove(advMapSetBox);
		}
	}
}


