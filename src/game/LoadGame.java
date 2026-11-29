package game;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import Player.Player;
import Unit.Cavalry;
import Unit.Melee;
import Unit.Ranged;
import Unit.Unit;
import map.HexMap;
import map.HexTile;

public class LoadGame {
	
	/*public static void loadGameTest(DatabaseConnector db, int gameID, HexMap map, Player player1, Player player2, MovementHandler movementGuy) {
		JSONObject gameData = db.returnSavedGame(gameID);
		if (gameData != null) {
	        map = loadHexMap(gameData.getJSONObject("hexMap"));
	        player1 = loadPlayer(gameData.getJSONObject("player1"));
	        player2 = loadPlayer(gameData.getJSONObject("player2"));
	        movementGuy = new MovementHandler(player1, player2, map);
	        putUnits(movementGuy, gameData.getJSONObject("hexMap"));
		 }
	}*/
	
	public static void loadGame(FooFighters game, int gameID) {
		JSONObject gameData = game.db.returnSavedGame(gameID);
		if (gameData != null) {
			game.gameID = gameData.getInt("gameID");
	        game.turnCount = gameData.getInt("turn");
	        game.unitsCreated = gameData.getInt("unitsCreated");
	        game.map = loadHexMap(gameData.getJSONObject("hexMap"));
	        game.mapSize = gameData.getInt("mapSize");
	        game.player1 = loadPlayer(gameData.getJSONObject("player1"));
	        game.player2 = loadPlayer(gameData.getJSONObject("player2"));
	        if(gameData.getString("currPlayer").equals(game.player1.getName())) {
	        		game.currPlayer = game.player1;
	        }
	        else if (gameData.getString("currPlayer").equals(game.player2.getName())) {
	        		game.currPlayer = game.player2;
	        }
	        game.movementGuy = new MovementHandler(game.player1, game.player2, game.map);
	        putUnits(game.movementGuy, gameData.getJSONObject("hexMap"));
		}
	}
	
	private static HexMap loadHexMap(JSONObject mapData) {
        HexMap map = new HexMap();
        int size = mapData.getInt("size");
        map.setSize(size);

        //JSONObject tilesData = mapData.getJSONObject("tiles"); // Changed to JSONObject
        JSONArray tilesData = mapData.getJSONArray("tiles");
        for(int i = 0; i < tilesData.length(); i++) {
        	HexTile tempTile = loadHexTile(tilesData.getJSONObject(i));
        	map.addTile(tempTile);
        }
        return map;
	}

    private static HexTile loadHexTile(JSONObject tileData) {
        int q = tileData.getInt("q");
        int r = tileData.getInt("r");
        int s = tileData.getInt("s");
        HexTile tile = new HexTile(q, r, s);
        return tile;
    }
	
	private static Player loadPlayer(JSONObject playerData) {
        String name = playerData.getString("name");
        int money = playerData.getInt("money");
        Player player = new Player(name, money); //constructor

        JSONArray unitsArray = playerData.getJSONArray("units");
        for (int i = 0; i < unitsArray.length(); i++) {
            JSONObject unitData = unitsArray.getJSONObject(i);
            Unit unit = loadUnit(unitData);
            unit.setPlayer(player);
            player.addUnitLoadGame(unit);
        }
        return player;
    }
	
	private static Unit loadUnit(JSONObject unitData) {
        String type = unitData.getString("type");
        Unit unit = null;

        int unitId = unitData.getInt("unitId");
        int health = unitData.getInt("health");
        int damage = unitData.getInt("damage");
        int defence = unitData.getInt("defence");
        int movement_rng = unitData.getInt("movement_rng");
        int currMovementRange = unitData.getInt("currMovementRange");
        int attack_rng = unitData.getInt("attack_rng");
        int cost = unitData.getInt("cost");
        
        if ("Melee".equals(type)) {
            unit = new Melee(health, damage, defence, movement_rng, attack_rng, cost);
        } else if ("Ranged".equals(type)) {
            unit = new Ranged(health, damage, defence, movement_rng, attack_rng, cost);
        } else if ("Cavalry".equals(type)) {
            unit = new Cavalry(health, damage, defence, movement_rng, attack_rng, cost);
        }      
        unit.setUnitId(unitId);
        unit.setCurrMovementRange(currMovementRange);
        return unit;
	}
	
	private static boolean putUnits(MovementHandler movementGuy, JSONObject mapData) {
		JSONArray tilesData = mapData.getJSONArray("tiles");
        for(int i = 0; i < tilesData.length(); i++) {
        		String tileId = String.valueOf(tilesData.getJSONObject(i).getInt("q")) + "," + String.valueOf(tilesData.getJSONObject(i).getInt("r")) + "," + String.valueOf(tilesData.getJSONObject(i).getInt("s")) ;
        		if (!tilesData.getJSONObject(i).get("unit_id").equals(null)) {
        			int unitId = tilesData.getJSONObject(i).getInt("unit_id");
            		if(movementGuy.player1.hasUnit(unitId) && !(movementGuy.map.getTile(tileId).hasUnit())) {
            			movementGuy.putUnit(movementGuy.player1.getUnit(unitId), movementGuy.map.getTile(tileId));
            		}
            		else if(movementGuy.player2.hasUnit(unitId)) {
            			movementGuy.putUnit(movementGuy.player2.getUnit(unitId), movementGuy.map.getTile(tileId));
            		}
        		}
        }
		return true;
	}
}
