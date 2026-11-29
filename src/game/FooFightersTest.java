package game;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import Player.Player;
import Unit.Unit;
import Unit.Cavalry;
import Unit.Melee;
import Unit.Ranged;
import map.HexMap;
import map.HexTile;

public class FooFightersTest {
	
	public static void main(String[] args) {
		HexMap map = new HexMap();
		/*System.out.println("15, 0");
		map.generateMap(15, 0);
		System.out.println("15, 0.1");
		map.generateMap(15, 0.1);
		System.out.println("15, 0.25");
		map.generateMap(15, 0.25);*/
		System.out.println(Math.round((double)9*1.2));
		//System.out.println("10, 0.5");
		//System.out.println(true || false);
		//System.out.println(true && false);
		map.generateMap(10, 0);
		//System.out.println(map.getNeighbors(map.getTile("0,0,0")).size());
		//map.generateMap(10, 0.5);
		/*if (map.isContinuous()) {
			System.out.println("Continuous");
		}
		else {
			System.out.println("Not continuous");
		}*/
		//System.out.println(map.toString());
		Player player1 = new Player("Vlad", 20);		
		Player player2 = new Player("Marta", 20);
		
		MovementHandler movementGuy = new MovementHandler(player1, player2, map);
		
		// Test movementHandler.findPath
		/*player1.addUnit(new Melee(player1));

		player2.addUnit(new Cavalry(player2));
		player2.addUnit(new Cavalry(player2));
		player2.addUnit(new Cavalry(player2));
		player2.addUnit(new Cavalry(player2));
		
		movementGuy.putUnit(player1.getUnits().get(0), map.getTile("-1,0,1"));
		
		movementGuy.putUnit(player2.getUnits().get(0), map.getTile("0,0,0"));
		movementGuy.putUnit(player2.getUnits().get(1), map.getTile("-1,1,0"));
		movementGuy.putUnit(player2.getUnits().get(2), map.getTile("0,-1,1"));	
		movementGuy.putUnit(player2.getUnits().get(3), map.getTile("0,1,-1"));*/
		
		player1.addUnit(new Ranged(player1));
		//player1.addUnit(new Melee(player1));
		//player1.addUnit(new Melee(player1));
		//player1.addUnit(new Melee(player1));

		player2.addUnit(new Melee(player2));
		player2.addUnit(new Melee(player2));
		player2.addUnit(new Melee(player2));
		player2.addUnit(new Melee(player2));
		
		movementGuy.putUnit(player1.getUnits().get(0), map.getTile("0,0,0"));
		//movementGuy.putUnit(player1.getUnits().get(1), map.getTile("-1,0,1"));
		//movementGuy.putUnit(player1.getUnits().get(2), map.getTile("0,0,0"));	
		//movementGuy.putUnit(player1.getUnits().get(3), map.getTile("-1,1,0"));
		
		movementGuy.putUnit(player2.getUnits().get(0), map.getTile("1,0,-1"));
		movementGuy.putUnit(player2.getUnits().get(1), map.getTile("-1,0,1"));
		movementGuy.putUnit(player2.getUnits().get(2), map.getTile("-1,1,0"));	
		movementGuy.putUnit(player2.getUnits().get(3), map.getTile("0,2,-2"));
		
		//System.out.println(SaveGame.saveGameTest2(5, 5, map.getSize(), player2, player1, player2, map).toString(4));
		
		DatabaseConnector db = new DatabaseConnector();
		//db.addPlayer(player1);
		//db.addPlayer(player2);
		//db.addGame("Test Game", 0, player1, player2);
		//System.out.println(db.returnGamesTable());
		//System.out.println(db.returnSavedGame(0));
		//db.returnSavedGame(1);
		//db.updateSavedGame(1, SaveGame.saveGameTest2(5, 5, map.getSize(), player2, player1, player2, map));
		//System.out.println(db.returnSavedGame(1).toString(4));
		//System.out.println(db.returnPlayersTable());
		//System.out.println(db.returnGamesTable());
		//System.out.println(db.returnGameID());
		System.out.println(db.returnGamesTableTest());
		//System.out.println(db.returnGameName(1));
		//System.out.println(db.returnGameName(8));
		//System.out.println(db.isSaved(8));
		//System.out.println(db.isSaved(37));
		db.removeUnsavedGames();
		System.out.println(db.returnGamesTableTest());
		System.out.println(2.0/3.0);
		
		//System.out.println(SaveGame.saveGameTest(1, 5, map.getSize(), player1, player1, player2, map));
		
		/*System.out.println(player1.getUnits().get(0).getAttackRange());
		for(HexTile tile: movementGuy.getTilesInAttackRange2(map.getTile("0,0,0"))) {
			System.out.println(tile.toString());
		}*/
		
		//LocalDateTime now = LocalDateTime.now();
       // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
       // System.out.println(now.format(formatter));
       //DatabaseConnector db = new DatabaseConnector();
       // db.removeGamesTableRecords();
       // db.removePlayersTableRecords();
        //System.out.println(db.returnPlayersTable());
        //System.out.println(db.returnGamesTable());
        
        /*for(int i = 0; i < db.returnPlayersTable1().size(); i++) {
        	for(int j = 0; j < 3; j++) {
        		System.out.print((db.returnPlayersTable1().get(i))[j]);
        	}
        	System.out.println();
        }*/
        
        /*for(int i = 0; i < db.returnGamesTable1().size(); i++) {
        	for(int j = 0; j < 5; j++) {
        		System.out.print((db.returnGamesTable1().get(i))[j]);
        	}
        	System.out.println();
        }*/
        //db.deleteTables();
        //db.createDatabaseTables();
		
		/*for(Unit unit: player1.getUnits()) {
			System.out.println(unit.toString());
		}
		for(Unit unit: player2.getUnits()) {
			System.out.println(unit.toString());
		}*/
		
		//SaveGame.saveGame(movementGuy);
		/*player1.addUnit(new Cavalry(player1));

		player2.addUnit(new Cavalry(player2));
		player2.addUnit(new Cavalry(player2));
		player2.addUnit(new Cavalry(player2));
		player2.addUnit(new Cavalry(player2));
		
		movementGuy.putUnit(player1.getUnits().get(0), map.getTile("-1,0,1"));
		
		//System.out.println(map.findPath(map.getTile("-2,-2,4"), map.getTile("0,0,0")).toString());
		
		movementGuy.putUnit(player2.getUnits().get(0), map.getTile("0,0,0"));
		movementGuy.putUnit(player2.getUnits().get(1), map.getTile("-1,1,0"));
		movementGuy.putUnit(player2.getUnits().get(2), map.getTile("0,-1,1"));	
		movementGuy.putUnit(player2.getUnits().get(3), map.getTile("1,-2,1"));*/
		
		// System.out.println(movementGuy.getTilesInAttackRange(map.getTile("-1,0,1")));
		/*System.out.println(movementGuy.getTilesInAttackRange2(map.getTile("-1,0,1")));
		for(Unit unit: player2.getUnits()) {
			System.out.println(movementGuy.findPath(player1.getUnits().get(0).getTile(), unit.getTile()));
			System.out.println(movementGuy.findMovementPath(player1.getUnits().get(0).getTile(), unit.getTile()));
		}*/
		
	}
}
