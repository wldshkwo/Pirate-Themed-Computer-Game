package game;

import Unit.Cavalry;
import Unit.Melee;
import Unit.Ranged;
import Unit.Unit;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import map.HexTile;

public class GamePlayScene {
	FooFighters game;
	GamePlayScenePopups popups;
	
	// Gameplay Screen
    VBox gameVBox;
    // Top Panel
    HBox topBox;
    HBox topPanelPlayerHBox;
    String gameIdStr;
    Label gameIDLabel;
	String str1; // turnText text
	Text turnText; // Turn: ...
	Button nextTurnButton;	
	String str2; // text1 text
	Text text1; // Player: ...
	Text playerText; // PlayerName
	Button showPlayerBoxButton;
  	Text playerMoneyText;
	HBox topPanelOptionsHBox;
	Button showOptionsButton;
	// Map
    StackPane gameStackPane;
    ScrollPane mapBox;
    Canvas mapCanvas;
    GraphicsContext gc;
    Image spriteSheet;
    Image oceanTexture;
    Image unitSpriteSheet;
    // Scene
    Scene sceneMap;
	
	public GamePlayScene(FooFighters game, GamePlayScenePopups popups, Stage stage, double gameWidth, double gameHeight) {
		this.game = game;
		this.popups = popups;
		initiailizeGameplayScreen(gameWidth, gameHeight);
		setupEventHandlers(stage);
	}
	
	public void initiailizeGameplayScreen(double gameWidth, double gameHeight) {
		// VBox
		gameVBox = new VBox();
		gameVBox.setStyle("-fx-font-size: 18px;"
		+"-fx-background-color: #E7EBF1;");
		gameVBox.setPrefHeight(gameHeight);
		gameVBox.setPrefWidth(gameWidth);
		// Top Panel
		topBox = new HBox();
		topBox.setStyle("-fx-padding: 10px;");
		topPanelPlayerHBox = new HBox(10);
		gameIdStr = "Game ID: " + game.gameID + " ";
		gameIDLabel = new Label(gameIdStr);
		str1 = "Turn ";
		turnText = new Text();
		turnText.setText(str1 + game.turnCount);
		nextTurnButton = new Button("Next Turn");	
		str2 = "Player: ";
		text1 = new Text();
		text1.setText(str2);
		playerText = new Text();
		playerMoneyText = new Text();
		playerText.setFill(Color.BLUE);	
		showPlayerBoxButton = new Button("Units");
		topPanelPlayerHBox.getChildren().addAll(gameIDLabel, turnText, nextTurnButton, text1, playerText, showPlayerBoxButton, playerMoneyText);
		topPanelPlayerHBox.setAlignment(Pos.CENTER_LEFT);
		HBox.setHgrow(topPanelPlayerHBox, Priority.ALWAYS);
		topPanelPlayerHBox.setStyle("-fx-padding-left: 10px;");
		topPanelOptionsHBox = new HBox(10);
		showOptionsButton = new Button("Options");
		topPanelOptionsHBox.getChildren().add(showOptionsButton);
		topPanelOptionsHBox.setAlignment(Pos.CENTER_RIGHT);
		topPanelPlayerHBox.setStyle("-fx-padding-right: 10px;");
		topBox.getChildren().addAll(topPanelPlayerHBox, topPanelOptionsHBox);
			
		// Map Panel
			gameStackPane = new StackPane();
		mapBox = new ScrollPane();	
		mapCanvas = new Canvas();	
		gc = mapCanvas.getGraphicsContext2D();	
		//spriteSheet = new Image("file:images/SpriteSheet.png");
		//System.out.println(spriteSheet.getUrl());
		spriteSheet = new Image("file:" + game.fileLocation + "/images/sprite-sheet-v2.png");
		oceanTexture = new Image("file:" + game.fileLocation + "/images/ocean-texture-v2.png");
		unitSpriteSheet = new Image("file:" + game.fileLocation + "/images/unit-sprites.png");
		//System.out.println(spriteSheet.getUrl());
		mapBox.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
		mapBox.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
		mapBox.setContent(mapCanvas);
			
		// Initialize gameplay stackpane
		gameStackPane.getChildren().addAll(mapBox, popups.playerBox, popups.settingsBox, popups.notEnoughFundsBox, popups.victoryBox, popups.surrenderBox, popups.unitInfoBox, popups.optionsBox, popups.zoomBox, popups.gameSavedBox, popups.saveGameAsBox);
		gameVBox.getChildren().addAll(topBox, gameStackPane);
		sceneMap = new Scene(gameVBox);
	}
	
	// Event Handlers
	public void setupEventHandlers(Stage stage) {
		// Next turn event
		nextTurnButton.setOnAction(event -> {
			if(game.currPlayer == game.player2) {
				game.turnCount++;
			}
			game.movementGuy.resetMovementPoints();
			game.movementGuy.clearTileMarks();
			//System.out.println("Next Turn!");
			if(game.currPlayer == game.player1) {
				game.currPlayer = game.player2;
				playerText.setFill(Color.ORANGE);
			}
			else {
				game.currPlayer = game.player1;
				playerText.setFill(Color.BLUE);
			}
			playerText.setText(game.currPlayer.getName());
			turnText.setText(str1 + game.turnCount);
			popups.hidePopups();
			renderMap();
			game.selectionAllowed = true;
			popups.updatePlayerBox(stage);
		});	
		// Show unit box (Top panel)
		showPlayerBoxButton.setOnAction(event -> {
			System.out.println("test");
			if(popups.playerBox.isVisible() == false) {
				popups.hidePopups();
				popups.playerBox.setVisible(true);
			}
			else {
				popups.hidePopups();
			}
		});
		// Open options menu (Top panel)
		showOptionsButton.setOnAction(event -> {
			if(popups.optionsBox.isVisible() == false) {
				System.out.println("test");
				game.movementGuy.clearTileMarks();
				game.selectionAllowed = false;
				popups.hidePopups();
				renderMap();
				popups.optionsBox.setVisible(true);
			}
			else {
				popups.optionsBox.setVisible(false);
				game.selectionAllowed = true;
			}
		});
	}
		
	public void disableTopPanelButtons() {
	    	nextTurnButton.setDisable(true);
	    	showPlayerBoxButton.setDisable(true);
	    	showOptionsButton.setDisable(true);
    }
    
    public void enableTopPanelButtons() {
	    	nextTurnButton.setDisable(false);
	    	showPlayerBoxButton.setDisable(false);
	    	showOptionsButton.setDisable(false);
    }
    
    public void renderMap() {
		//System.out.println("render map");
		gc.clearRect(0, 0, mapCanvas.getWidth(), mapCanvas.getHeight());
		for (double y = 0; y < mapCanvas.getHeight(); y += oceanTexture.getHeight()/5*game.zoom) {
            for (double x = 0; x < mapCanvas.getWidth(); x += oceanTexture.getWidth()/5*game.zoom) {
            	/* 
    		     * spriteSheetPosX, spriteSheetPosY - position on sprite sheet
    		     * 170, 196 - width and height on sprite sheet
    		     * posX, posY - position on canvas
    		     * 85, 98 - width and height on canvas
    		     * */
    			//gc.drawImage(spriteSheet, spriteSheetPosX, spriteSheetPosY, 170-3, 196-3, posX, posY, 85*game.zoom, 98*game.zoom);
                gc.drawImage(oceanTexture, 0, 0, oceanTexture.getWidth(), oceanTexture.getHeight(), x, y, oceanTexture.getWidth()/5*game.zoom, oceanTexture.getHeight()/5*game.zoom);
            }
        }
		double tempSpriteSize = game.spriteSize * game.zoom;
		for(HexTile tile : game.map.getMap().values()) {
			double x;
			x = tile.getQ() * Math.sqrt(3) + tile.getR() * Math.sqrt(3) / 2;
			double posX; // = game.canvasCenterX + game.spriteSize * x;
			posX = game.canvasCenterX + tempSpriteSize * x;
			double y;
			y = tile.getR() * (double) 3 / (double) 2;
			double posY; // = game.canvasCenterY + game.spriteSize * y;
			posY = game.canvasCenterY + tempSpriteSize * y;
			double spriteSheetPosX = 0;
			double spriteSheetPosY = 0;
			// width 425
			// height 490
			// 0 - empty, 1 - blue, 2 - orange, 3 - selected, 4 - available, 5 - enemy
			if(((tile.getR() < 0 && tile.getR() <= -game.mapSize/2) || (tile.getR() > 0 && tile.getR() >= game.mapSize/2)
			|| (tile.getQ() < 0 && tile.getQ() <= -game.mapSize+1) || (tile.getQ() > 0 && tile.getQ() >= game.mapSize-1)
			|| ((tile.getS() < 0 && tile.getS() <= -game.mapSize+1) || (tile.getS() > 0 && tile.getS() >= game.mapSize-1)))
			&& game.map.getNeighbors(tile).size() <= 5) 
			{	
				spriteSheetPosY = 490;
			}
			if (tile.isSelected()) {
				//spriteSheetPosX = 340;
				spriteSheetPosX = 1275;
			}
			else {
				if (tile.isAvailable()) {
					//spriteSheetPosX = 170;
					spriteSheetPosX = 1700;
				}
				else if (tile.isAttack()) {
					//spriteSheetPosX = 680;
					spriteSheetPosX = 2125;
				}
				else if (tile.hasUnit() && tile.getUnit().getPlayer() == game.player1) {
					//spriteSheetPosX = 510;
					spriteSheetPosX = 425;
				}
				else if (tile.hasUnit() && tile.getUnit().getPlayer() == game.player2) {
					//spriteSheetPosY = 196;
					spriteSheetPosX = 850;
				}
				else {
					spriteSheetPosX = 0;
				}
			}
		    /* 
		     * spriteSheetPosX, spriteSheetPosY - position on sprite sheet
		     * 170, 196 - width and height on sprite sheet
		     * posX, posY - position on canvas
		     * 85, 98 - width and height on canvas
		     * */
			//gc.drawImage(spriteSheet, spriteSheetPosX, spriteSheetPosY, 170-3, 196-3, posX, posY, 85*game.zoom, 98*game.zoom);
			gc.drawImage(spriteSheet, spriteSheetPosX, spriteSheetPosY, 425, 490, posX, posY, 85*game.zoom, 98*game.zoom);
		}
		for(HexTile tile : game.map.getMap().values()) {
			double unitSpriteHeight = 86;
			double unitSpriteWidth = 0;
			double unitSpriteSheetPosX = 0;
			double unitSpriteSheetPosY = 0;
			String text;
			double x;
			x = tile.getQ() * Math.sqrt(3) + tile.getR() * Math.sqrt(3) / 2;
			double posX = game.canvasCenterX + tempSpriteSize * x; // game.spriteSize * x;
			double y;
			y = tile.getR() * (double) 3 / (double) 2;
			double posY = game.canvasCenterY + + tempSpriteSize * y;
			if (tile.hasUnit()) {
				if(tile.getUnit().getPlayer().equals(game.player1)) {
					if(tile.getUnit() instanceof Melee) {
						unitSpriteWidth = 51;
						unitSpriteSheetPosX = 0; 
					}
					else if (tile.getUnit() instanceof Ranged) {
						unitSpriteWidth = 43;
						unitSpriteSheetPosX = 53;
					}
					else if (tile.getUnit() instanceof Cavalry) {
						unitSpriteWidth = 72;
						unitSpriteSheetPosX = 95;
					}	
				}
				else if (tile.getUnit().getPlayer().equals(game.player2)) {
					if(tile.getUnit() instanceof Melee) {
						unitSpriteWidth = 51;
						unitSpriteSheetPosX = 285;
					}
					else if (tile.getUnit() instanceof Ranged) {
						unitSpriteWidth = 43;
						unitSpriteSheetPosX = 240;
					}
					else if (tile.getUnit() instanceof Cavalry) {
						unitSpriteWidth = 72;
						unitSpriteSheetPosX = 168;
					}
				}
				 // game.spriteSize * y;			
				 /* 
			     * spriteSheetPosX, spriteSheetPosY - position on sprite sheet
			     * 170, 196 - width and height on sprite sheet
			     * posX, posY - position on canvas
			     * 85, 98 - width and height on canvas
			     * */
				//gc.drawImage(spriteSheet, spriteSheetPosX, spriteSheetPosY, 170-3, 196-3, posX, posY, 85*game.zoom, 98*game.zoom);
				//gc.drawImage(unitSpriteSheet, unitSpriteSheetPosX, unitSpriteSheetPosY, unitSpriteWidth, unitSpriteHeight, posX + ((85.0*game.zoom)/2.0) - ((unitSpriteWidth*(2.0/3.0)*game.zoom)/2.0), posY + ((96*game.zoom)/2.0) - ((unitSpriteHeight*(2.0/3.0)*game.zoom)/2.0), unitSpriteWidth*(2.0/3.0)*game.zoom, unitSpriteHeight*(2.0/3.0)*game.zoom);
				double unitWidth = unitSpriteWidth*(0.5)*game.zoom;
				double unitHeight = unitSpriteHeight*(0.5)*game.zoom;
				double unitPosX = posX + ((85.0*game.zoom)/2.0) - (unitWidth/2.0);
				double unitPosY = posY + ((96.0*game.zoom)/2.0) - (unitHeight/2.0);
				gc.setTextAlign(TextAlignment.CENTER);
				gc.setTextBaseline(VPos.CENTER);
				gc.setFont(new Font(12 * game.zoom));
				Text getTextHeight = new Text();
				getTextHeight.setFont(new Font(12 * game.zoom));
				text = tile.getUnit().toStringHealth();
				if (game.showCoordinates == true) {
					//text += "\n" + tile.toKey();
					text += ", [" +tile.toKey() + "]";
				}
				getTextHeight.setText(tile.getUnit().toStringHealth() + ", [" + tile.toKey() + "]");
				//System.out.println(getTextHeight.getLayoutBounds().getHeight());
				unitPosY -= ((getTextHeight.getLayoutBounds().getHeight())/2.0);
				gc.drawImage(unitSpriteSheet, unitSpriteSheetPosX, unitSpriteSheetPosY, unitSpriteWidth, unitSpriteHeight, unitPosX, unitPosY, unitWidth, unitHeight);
				gc.fillText(text, posX + (42.5 * game.zoom), unitPosY + ((getTextHeight.getLayoutBounds().getHeight())/2.0) + unitHeight);
			}
			else {
				if (game.showCoordinates == true) {		
					text = tile.toKey();
					gc.fillText(text, posX + ((85.0*game.zoom)/2.0), posY + (96*game.zoom)/2.0);
				}
			}
		}
	}
    
    public void setDefaultMapClickEvent(Stage stage) {
		mapCanvas.setOnMouseClicked(event2 -> {
			double tempSpriteSize = game.spriteSize * game.zoom;
			if(game.selectionAllowed == true) {
				if (event2.getButton() == MouseButton.PRIMARY) {	
					game.selectedTile = null;
					game.movementGuy.clearTileMarks();				
					double x = event2.getX();
		            double y = event2.getY();
		            double canvasX = mapCanvas.getWidth();
		            double canvasY = mapCanvas.getHeight();
		            double q;
		            double r;
					String key = "";							
		            q = ((Math.sqrt(3.0)/3.0)*(x-(canvasX/2))-((1.0/3.0)*(y-(canvasY/2)))) / tempSpriteSize; //game.spriteSize;
		            r = (2.0/3.0 * (y-(canvasY/2))) / tempSpriteSize; //game.spriteSize;
		            q = Math.round(q);
		            r = Math.round(r);     
		            int s = Math.negateExact((int)q) - (int)r;			            
		            key += String.valueOf((int)q) + "," + String.valueOf((int)r) + "," + String.valueOf(s);
	
		            // if clicked on a map
		            if(game.map.getMap().containsKey(key)) {
		            	// if clicked on current player's unit
		            	if (game.map.getTile(key).hasUnit() && game.map.getTile(key).getUnit().getPlayer().equals(game.currPlayer)) {
		            		game.selectedTile = game.map.getTile(key);
		            		game.selectedTile.setSelected(true);
		            		game.movementGuy.markTilesInMovementRange(game.selectedTile);
		            		game.movementGuy.markTilesInAttackRange(game.selectedTile);
		            		popups.updateUnitInfoPopup();
		            		popups.unitInfoBox.setVisible(true);
		            	} 
		            	else {
		            		popups.unitInfoBox.setVisible(false);
		            	}
		            }	
		            else {
		            	popups.unitInfoBox.setVisible(false);
		            }
		            renderMap();
				}						
				if (event2.getButton() == MouseButton.SECONDARY) {			
					double x = event2.getX();
					double y = event2.getY();
					double canvasX = mapCanvas.getWidth();
					double canvasY = mapCanvas.getHeight();
					double q;
					double r;
					String key = "";						
					q = ((Math.sqrt(3.0)/3.0)*(x-(canvasX/2))-((1.0/3.0)*(y-(canvasY/2))))/tempSpriteSize; //game.spriteSize;
					r = (2.0/3.0 * (y-(canvasY/2))) / tempSpriteSize; // game.spriteSize;
					q = Math.round(q);
					r = Math.round(r);     
					int s = Math.negateExact((int)q) - (int)r;				            
					key += String.valueOf((int)q) + "," + String.valueOf((int)r) + "," + String.valueOf(s);
					if(game.map.getMap().containsKey(key) && game.selectedTile != null) {
						game.movementGuy.moveUnit(game.selectedTile.getUnit(), game.map.getTile(key));           
						popups. updatePlayerBox(stage);
						game.victory(stage);
						
					}
					game.movementGuy.clearTileMarks();
					renderMap();
					game.selectedTile = null;	
					popups.unitInfoBox.setVisible(false);
				}
			}
		});
    }
    
    public void setPlaceUnitMapClickEvent(Stage stage, Unit unit, boolean side) {
    		mapCanvas.setOnMouseClicked(event1 -> {
    			double tempSpriteSize = game.spriteSize * game.zoom;
			if(game.selectionAllowed == true) {
				if (event1.getButton() == MouseButton.PRIMARY) {
					double x = event1.getX();
		            double y = event1.getY();
		            double canvasX = mapCanvas.getWidth();
		            double canvasY = mapCanvas.getHeight();
		            double q;
		            double r;
					String key = "";						
		            q = ((Math.sqrt(3.0)/3.0)*(x-(canvasX/2))-((1.0/3.0)*(y-(canvasY/2))))/ tempSpriteSize; // game.spriteSize;
		            r = (2.0/3.0 * (y-(canvasY/2)))/ tempSpriteSize; // game.spriteSize;
		            q = Math.round(q);
		            r = Math.round(r);     
		            int s = Math.negateExact((int)q) - (int)r;			            
		            key += String.valueOf((int)q) + "," + String.valueOf((int)r) + "," + String.valueOf(s);
		            // if clicked on a map
		            if(game.map.getMap().containsKey(key) && game.movementGuy.getTilesToPlace(game.currPlayer, side).contains(game.map.getTile(key))) {  
		            	game.currPlayer.addUnit(unit);
		            	unit.setPlayer(game.currPlayer);
		            	game.selectedTile = game.map.getTile(key);
		            	game.movementGuy.putUnit(unit, game.selectedTile);
		            	game.unitsCreated++;
		            	unit.setUnitId(game.unitsCreated);
		            	unit.setCurrMovementRange(0);
		            } 
		            game. movementGuy.clearTileMarks();
		            popups.updatePlayerBox(stage);      
		            renderMap();           
				}
			}
			// switch back to regular selection	
			//setDefaultMapClickEvent(stage);	
			// go back to add unit box
			game.selectedTile = null;
			game.selectionAllowed = true;			
			game.movementGuy.clearTileMarks();
			renderMap();
			setDefaultMapClickEvent(stage);	
			popups.playerBox.setVisible(true);
			enableTopPanelButtons();
			
		});
    }
    
    public void setCanvasSize() {
    		game.canvasWidth = game.zoom*(double)(game.mapSize*2*85*1.1+85);
    		game.canvasHeight = game.zoom*(double)((game.mapSize/2+1)*2*0.75*98*1.1+98);
			mapCanvas.setWidth(Math.max(game.gameWidth, game.canvasWidth));
			mapCanvas.setHeight(Math.max(game.canvasHeight, game.gameHeight-topBox.getLayoutBounds().getHeight()-20));
			game.canvasCenterX = mapCanvas.getWidth()/2.0-game.spriteSize*game.zoom;
			game.canvasCenterY = mapCanvas.getHeight()/2.0-game.spriteSize*game.zoom;
			gc = mapCanvas.getGraphicsContext2D();
    }
    
    /*public void setTopPanelButtonEvents(Stage stage) {
    	// Next turn event
		nextTurnButton.setOnAction(event -> {
			if(game.currPlayer == game.player2) {
				game.turnCount++;
			}
			game.movementGuy.resetMovementPoints();
			game.movementGuy.clearTileMarks();
			//System.out.println("Next Turn!");
			if(game.currPlayer == game.player1) {
				game.currPlayer = game.player2;
				playerText.setFill(Color.ORANGE);
			}
			else {
				game.currPlayer = game.player1;
				playerText.setFill(Color.BLUE);
			}
			playerText.setText(game.currPlayer.getName());
			turnText.setText(str1 + game.turnCount);
			popups.hidePopups();
			renderMap();
			game.selectionAllowed = true;
			popups.updatePlayerBox(stage);
		});	
 		// Show unit box (Top panel)
		showPlayerBoxButton.setOnAction(event -> {
			if(popups.playerBox.isVisible() == false) {
				popups.playerBox.setVisible(true);
			}
			else {
				popups.playerBox.setVisible(false);
			}
  		});
		// Open options menu (Top panel)
		showOptionsButton.setOnAction(event -> {
			if(popups.optionsBox.isVisible() == false) {
				game.movementGuy.clearTileMarks();
				game.selectionAllowed = false;
				popups.hidePopups();
				renderMap();
				popups.optionsBox.setVisible(true);
			}
			else {
				popups.optionsBox.setVisible(false);
				game.selectionAllowed = true;
			}
		});
    }*/
    
    
}
