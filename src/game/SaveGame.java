package game;
import org.json.JSONArray;
import org.json.JSONObject;

import Player.Player;
import Unit.Cavalry;
import Unit.Melee;
import Unit.Ranged;
import Unit.Unit;
import map.HexMap;
import map.HexTile;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SaveGame {
	
    public static JSONObject saveGame(FooFighters game) {
        JSONObject gameData = new JSONObject();
        gameData.put("gameID", game.gameID);
        gameData.put("turn", game.turnCount);
        gameData.put("currPlayer", game.currPlayer.getName());
        gameData.put("unitsCreated", game.unitsCreated);
        gameData.put("mapSize", game.mapSize);
        gameData.put("player1", savePlayer(game.movementGuy.player1));
        gameData.put("player2", savePlayer(game.movementGuy.player2));
        gameData.put("hexMap", saveHexMap(game.movementGuy.map));
        return gameData;
    }
    
    public static String saveGame(DatabaseConnector db, int gameID, int turnCount, int unitsCreated, int mapSize, Player currPlayer, Player player1, Player player2, HexMap map) {   	
        JSONObject gameData = new JSONObject();

        gameData.put("gameID", gameID);
        gameData.put("turn", turnCount);
        gameData.put("currPlayer", currPlayer.getName());
        gameData.put("unitsCreated", unitsCreated);
        gameData.put("mapSize", map.getSize());
        gameData.put("player1", savePlayer(player1));
        gameData.put("player2", savePlayer(player2));
        gameData.put("hexMap", saveHexMap(map));
        
        return gameData.toString();
    }
    
    /*public static String saveGameTest(int turnCount, int unitsCreated, int mapSize, Player currPlayer, Player player1, Player player2, HexMap map) {   	
        JSONObject gameData = new JSONObject();

        gameData.put("turn", turnCount);
        gameData.put("currPlayer", currPlayer.getName());
        gameData.put("unitsCreated", unitsCreated);
        gameData.put("mapSize", map.getSize());
        gameData.put("player1", savePlayer(player1));
        gameData.put("player2", savePlayer(player2));
        gameData.put("hexMap", saveHexMap(map));
        
        return gameData.toString(4);
    }*/
    
    /*public static JSONObject saveGameTest2(int turnCount, int unitsCreated, int mapSize, Player currPlayer, Player player1, Player player2, HexMap map) {   	
        JSONObject gameData = new JSONObject();

        gameData.put("turn", turnCount);
        gameData.put("currPlayer", currPlayer.getName());
        gameData.put("unitsCreated", unitsCreated);
        gameData.put("mapSize", map.getSize());
        gameData.put("player1", savePlayer(player1));
        gameData.put("player2", savePlayer(player2));
        gameData.put("hexMap", saveHexMap(map));
        
        return gameData;
    }*/

    // save Player data
    private static JSONObject savePlayer(Player player) {
        JSONObject playerData = new JSONObject();
        playerData.put("name", player.getName());
        playerData.put("money", player.getMoney());

        JSONArray unitsArray = new JSONArray();
        for (Unit unit : player.getUnits()) {
            unitsArray.put(saveUnit(unit));
        }
        playerData.put("units", unitsArray);
        return playerData;
    }

    // save Unit data
    private static JSONObject saveUnit(Unit unit) {
        JSONObject unitData = new JSONObject();
        unitData.put("unitId", unit.getUnitId());
        unitData.put("health", unit.getHealth());
        unitData.put("damage", unit.getDamage());
        unitData.put("defence", unit.getDefence());
        unitData.put("movement_rng", unit.getMovementRange());
        unitData.put("currMovementRange", unit.getCurrMovementRange());
        unitData.put("attack_rng", unit.getAttackRng());
        unitData.put("cost", unit.getCost());

        if (unit.getTile() != null) {
            unitData.put("tile", unit.getTile().getQ() + "," + unit.getTile().getR() + "," + unit.getTile().getS());
        } else {
            unitData.put("tile", JSONObject.NULL);
        }
        if (unit.getPlayer() != null) {
            unitData.put("player_name", unit.getPlayer().getName()); // Save player name.
        }
        else{
            unitData.put("player_name", JSONObject.NULL);
        }
        
        String unitType = "Unit";  // Default
        if (unit instanceof Melee) {
            unitType = "Melee";
        } else if (unit instanceof Ranged) {
            unitType = "Ranged";
        } else if (unit instanceof Cavalry) {
            unitType = "Cavalry";
        }
        unitData.put("type", unitType);

        return unitData;
    }

    // save HexMap data
    private static JSONObject saveHexMap(HexMap hexMap) {
        JSONObject mapData = new JSONObject();
        mapData.put("size", hexMap.getSize());

        JSONArray tilesArray = new JSONArray();
        for (HexTile tile : hexMap.getMap().values()) { // Iterate through the values (HexTile objects)
            tilesArray.put(saveHexTile(tile));
        }
        mapData.put("tiles", tilesArray);
        return mapData;
    }

    // HexTile data
    private static JSONObject saveHexTile(HexTile tile) {
        JSONObject tileData = new JSONObject();
        tileData.put("q", tile.getQ());
        tileData.put("r", tile.getR());
        tileData.put("s", tile.getS());

        if (tile.getUnit() != null) {
            tileData.put("unit_id", tile.getUnit().getUnitId()); //save unit ID, not the whole unit.
        } else {
            tileData.put("unit_id", JSONObject.NULL);
        }
        return tileData;
    }
}
