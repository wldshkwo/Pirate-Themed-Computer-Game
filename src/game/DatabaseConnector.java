package game;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

import Player.Player;

public class DatabaseConnector {
	Connection connection;
	
	public DatabaseConnector(String jarUrl) {
		connectToDatabase(jarUrl);
		createDatabaseTables();
	}
	public DatabaseConnector() {
		connectToDatabase();
		createDatabaseTables();
	}	
	public DatabaseConnector(boolean bool) {
		if(bool == true) {
			connectToDatabaseTest();
			createDatabaseTables();
		}
	}	
		
	public void connectToDatabase() {
		String url = "jdbc:sqlite:gamedata/gameData.db"; // This will create 'game_data.db' in your project directory
		//System.out.println(url);
        try {	
        	//Connection tempConnection = DriverManager.getConnection(url);
        	//connection = tempConnection;
        	connection = DriverManager.getConnection(url);
            if (connection != null) {
                System.out.println("Connection to SQLite has been established.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
	}
	
	public void connectToDatabaseTest() {
		String url = "jdbc:sqlite:gamedata/test.db"; // This will create 'game_data.db' in your project directory
		System.out.println(url);
        try {	
        	//Connection tempConnection = DriverManager.getConnection(url);
        	//connection = tempConnection;
        	connection = DriverManager.getConnection(url);
            if (connection != null) {
                System.out.println("Connection to SQLite has been established.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
	}
	
	public void connectToDatabase(String jarUrl) {
		String url = "jdbc:sqlite:" + jarUrl + "/gamedata/gameData.db";
		System.out.println(url);
        try { 	
        	//Connection tempConnection = DriverManager.getConnection(url);
        	//connection = tempConnection;
        	connection = DriverManager.getConnection(url);
            if (connection != null) {
                System.out.println("Connection to SQLite has been established.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
	}
	
	public void createDatabaseTables() {
		String createPlayersTableStr = "CREATE TABLE IF NOT EXISTS players"
							  		 + "("
									 + "playerID INTEGER PRIMARY KEY AUTOINCREMENT,"
									 + "playerName VARCHAR(16) UNIQUE,"
									 + "gamesWon INT"
									 + ");";
		String createGamesTableStr = "CREATE TABLE IF NOT EXISTS games"
									+ "("
									+ "gameID INTEGER PRIMARY KEY AUTOINCREMENT,"
									+ "gameName TEXT(64),"
									+ "turnCount INT,"
									+ "player1 INT,"
									+ "player2 INT,"
									+ "winner INT,"
									+ "savedGame TEXT,"
									+ "FOREIGN KEY (player1) REFERENCES players(playerID),"
									+ "FOREIGN KEY (player2) REFERENCES players(playerID),"
									+ "FOREIGN KEY (winner) REFERENCES players(playerID)"
									+ ");";
		try (Statement createTable = connection.createStatement()) {
			createTable.execute(createPlayersTableStr);
			//System.out.println("Players table created");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
		try (Statement createTable = connection.createStatement()) {
			createTable.execute(createGamesTableStr);
			//System.out.println("Games table created");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public void addPlayer(Player player) {
		String updatePlayerTableString = "INSERT INTO players (playerName, gamesWon) VALUES (\"" + player.getName() + "\", 0);";
		try (Statement updatePlayerTableStatement = connection.createStatement()) {
			updatePlayerTableStatement.execute(updatePlayerTableString);
			System.out.println("Player " + player.getName() + " added to database");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public void incrementGamesWon(String playerName) {
		String incrementGamesWonString = "UPDATE players SET gamesWon = gamesWon + 1 WHERE playerName = \"" + playerName + "\";";
		try (Statement incrementGamesWonStatement = connection.createStatement()) {
			incrementGamesWonStatement.execute(incrementGamesWonString);
			System.out.println("Player " + playerName + " games won incremented");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public void addGame(String gameName, int turnCount, Player player1, Player player2) {
		String addGameString = "INSERT INTO games (gameName, turnCount, player1, player2, winner, savedGame) VALUES ("
				+ "\""+ createGameName(player1, player2) + "\", "
				+ String.valueOf(turnCount) + ", "
				+ "(SELECT playerID FROM players WHERE playerName = \"" + player1.getName() + "\"),"
				+ "(SELECT playerID FROM players WHERE playerName = \"" + player2.getName() + "\"),"
				//+ "(SELECT playerID FROM players WHERE playerName = \"" + winner.getName() + "\"),"
				+ "NULL,"
				+ "NULL);";
		try (Statement addGameStringStatement = connection.createStatement()) {
			addGameStringStatement.execute(addGameString);
			System.out.println("Game added to database");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public void addGame(FooFighters game) {
		String addGameString = "INSERT INTO games (gameName, turnCount, player1, player2, winner, savedGame) VALUES ("
				+ "\""+ createGameName(game.player1, game.player2) + "\", "
				+ "0,"
				+ "(SELECT playerID FROM players WHERE playerName = \"" + game.player1.getName() + "\"),"
				+ "(SELECT playerID FROM players WHERE playerName = \"" + game.player2.getName() + "\"),"
				//+ "(SELECT playerID FROM players WHERE playerName = \"" + winner.getName() + "\"),"
				+ "NULL,"
				+ "NULL);";
		try (Statement addGameStringStatement = connection.createStatement()) {
			addGameStringStatement.execute(addGameString);
			System.out.println("Game added to database");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public void updateSavedGame(int gameID, JSONObject savedGame) {
		String updateSavedGameSql = "UPDATE games SET savedGame = \'" + savedGame.toString() +"\', turnCount = " + savedGame.getInt("turn") + " WHERE gameID = " + gameID + ";";
		//String updateSavedGameSql = "UPDATE games SET turnCount = " + savedGame.getInt("turn") + " WHERE gameID = " + gameID + ";";
		try (Statement updateSavedGameStatement = connection.createStatement()) {
			updateSavedGameStatement.execute(updateSavedGameSql);
			System.out.println("Game saved to database");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public void updateSavedGame2(int gameID, String gameName, JSONObject savedGame) {
		String updateSavedGameSql = "UPDATE games SET savedGame = \'" + savedGame.toString() +"\', gameName = \"" + gameName + "\", turnCount = " + savedGame.getInt("turn") + " WHERE gameID = " + gameID + ";";
		//String updateSavedGameSql = "UPDATE games SET turnCount = " + savedGame.getInt("turn") + " WHERE gameID = " + gameID + ";";
		try (Statement updateSavedGameStatement = connection.createStatement()) {
			updateSavedGameStatement.execute(updateSavedGameSql);
			System.out.println("Game saved to database");
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public JSONObject returnSavedGame(int gameID) {
		JSONObject savedGame = null;
		String returnSavedGameSql = "SELECT savedGame FROM games WHERE gameID = " + gameID + ";";
		try (Statement returnSavedGameStatement = connection.createStatement()) {
			ResultSet rs = returnSavedGameStatement.executeQuery(returnSavedGameSql);
			savedGame = new JSONObject(rs.getString(1));
			System.out.println("Saved game retrieved from database");
			return savedGame;
			
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
		return null;
	}
	
	public String returnPlayersTableTest() {
		StringBuilder result = new StringBuilder();
		String sql = "SELECT playerID, playerName, gamesWon FROM players";
	    try (Statement stmt = connection.createStatement();
	         ResultSet rs = stmt.executeQuery(sql)) {
	        while (rs.next()) {
	            int id = rs.getInt("playerID");
	            String name = rs.getString("playerName");
	            int wins = rs.getInt("gamesWon");
	            result.append(String.format("ID: %d | Name: %s | Wins: %d%n", id, name, wins));
	        }

	    } catch (SQLException e) {
	        System.out.println("Error retrieving players table: " + e.getMessage());
	    }
	    return result.toString();
	}
	
	public ArrayList<String[]> returnPlayersTable() {
		ArrayList<String[]> result = new ArrayList<String[]>();
		String sql = "SELECT playerID, playerName, gamesWon FROM players";
	    try (Statement stmt = connection.createStatement();
	        ResultSet rs = stmt.executeQuery(sql)) {	
	        while (rs.next()) {
	    		String[] sqlResults = new String[3];
	        	sqlResults[0] = String.valueOf(rs.getInt("playerID"));
	        	sqlResults[1] = rs.getString("playerName");
	        	sqlResults[2] = String.valueOf(rs.getInt("gamesWon"));
	        	result.add(sqlResults);
	        }
	    } catch (SQLException e) {
	        System.out.println("Error retrieving players table: " + e.getMessage());
	    }
	    return result;
	}
	
	public String returnGamesTableTest() {
		StringBuilder result = new StringBuilder();
		String sql = "SELECT gameID, gameName, turnCount, player1, player2, winner, savedGame FROM games";
	    try (Statement stmt = connection.createStatement();
	        ResultSet rs = stmt.executeQuery(sql)) {
	        while (rs.next()) {
	            int id = rs.getInt("gameID");
	            String gameName = rs.getString("gameName");
	            int turns = rs.getInt("turnCount");
	            String player1 = rs.getString("player1");
	            String player2 = rs.getString("player2");
	            String winner = rs.getString("winner");
	            String date = rs.getString("savedGame");
	            result.append(String.format("ID: %d | Name: %s | Turns: %d | Player1: %s | Player2: %s | Winner: %s | JSON: %s\n", id, gameName, turns, player1, player2, winner, date));
	        }

	    } catch (SQLException e) {
	        System.out.println("Error retrieving players table: " + e.getMessage());
	    }
	    return result.toString();
	}
	
	public ArrayList<String[]> returnGamesTable() {
		ArrayList<String[]> result = new ArrayList<String[]>();
		String sql = "SELECT gameID, gameName, turnCount, (SELECT playerName FROM players WHERE playerID = player1), (SELECT playerName FROM players WHERE playerID = player2), (SELECT playerName FROM players WHERE playerID = winner) FROM games JOIN players ON winner = playerID;";
	    try (Statement stmt = connection.createStatement();
	        ResultSet rs = stmt.executeQuery(sql)) {
	        while (rs.next()) {
	        	String[] sqlResults = new String[6];
	        	sqlResults[0] = String.valueOf(rs.getInt("gameID"));
	        	sqlResults[1] = rs.getString("gameName");
	        	sqlResults[2] = String.valueOf(rs.getInt("turnCount"));
	        	sqlResults[3] = rs.getString("(SELECT playerName FROM players WHERE playerID = player1)");
	        	sqlResults[4] = rs.getString("(SELECT playerName FROM players WHERE playerID = player2)");
	        	sqlResults[5] = rs.getString("(SELECT playerName FROM players WHERE playerID = winner)");
	        	result.add(sqlResults);   
	        	/*for(String str: sqlResults) {
	        		System.out.println(str);
	        	}*/
	        	//System.out.println(returnGamesTableTest());
	        }
	    } catch (SQLException e) {
	        System.out.println("Error retrieving players table: " + e.getMessage());
	    }
	    return result;
	}
	
	public void removePlayersTableRecords() {
		String sql = "DELETE FROM players";
	    try (Statement stmt = connection.createStatement()) {
	        int rowsDeleted = stmt.executeUpdate(sql);
	        System.out.println("Deleted " + rowsDeleted + " row(s) from players table.");
	    } catch (SQLException e) {
	        System.out.println("Error deleting records: " + e.getMessage());
	    }
	}
	
	public void removeGamesTableRecords() {
		String sql = "DELETE FROM games";
	    try (Statement stmt = connection.createStatement()) {
	        int rowsDeleted = stmt.executeUpdate(sql);
	        System.out.println("Deleted " + rowsDeleted + " row(s) from games table.");
	    } catch (SQLException e) {
	        System.out.println("Error deleting records: " + e.getMessage());
	    }
	}
	
	public void deleteTables() {
		String sql = "DROP TABLE IF EXISTS players;DROP TABLE IF EXISTS games;";
		try (Statement stmt = connection.createStatement()) {
			stmt.execute(sql);
	        System.out.println("Tables deleted.");
	    } catch (SQLException e) {
	        System.out.println("Error deleting tables: " + e.getMessage());
	    }
	}
	
	public int returnGameID() {
		int gameID = 0;
		String sql = "SELECT gameID FROM games ORDER BY gameID DESC LIMIT 1;";
		try (Statement stmt = connection.createStatement()) {
			ResultSet rs = stmt.executeQuery(sql);
			gameID = rs.getInt(1);
	        System.out.println("Game ID returned");
	    } catch (SQLException e) {
	        System.out.println("Error deleting tables: " + e.getMessage());
	    }
		return gameID;
	}
	
	public String createGameName(Player player1, Player player2) {
		LocalDateTime now = LocalDateTime.now();
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM dd yyyy");
	    String gameName = player1.getName() + " vs " + player2.getName() + " " + now.format(formatter); 
	    return gameName;
	}
	
	public Map<Integer, String> getSavedGames() {
		Map<Integer, String> savedGames = new HashMap<Integer, String>();
		String sql = "SELECT * FROM games WHERE winner IS NULL;";
		try (Statement stmt = connection.createStatement()) {
			ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()) {
				if(rs.getString(7)!=null) {
					int tempGameID = rs.getInt(1);
					String tempGameName = rs.getString(2);
					//System.out.println(tempGameID);
					//System.out.println(tempGameName);
					savedGames.put(tempGameID, tempGameName);
				}
			}
	        System.out.println("Saved games retrieved");
	    } catch (SQLException e) {
	        System.out.println("Error deleting tables: " + e.getMessage());
	    }
		return savedGames;
	}
	
	public void updateWinner(int gameID, int turnCount, Player winner) {
		String sql = "UPDATE games SET winner = (SELECT playerID from players WHERE playerName = \"" + winner.getName() + "\"), turnCount = " + turnCount + " WHERE gameID = " + gameID + ";";
		try (Statement updateWinnerStatement = connection.createStatement()) {
			updateWinnerStatement.execute(sql);
			System.out.println("Game " + gameID + " winner is " + winner.getName());
		} catch (SQLException e) {
		      System.out.println(e.getMessage());
		}
	}
	
	public String returnGameName(int gameID) {
		String sql = "SELECT gameName FROM games WHERE gameID = " + gameID + ";";
		try (Statement statement = connection.createStatement()) {
			ResultSet rs = statement.executeQuery(sql);
			return rs.getString(1);
		} catch (SQLException e) {
		    System.out.println(e.getMessage());
		}
		return null;
	}
	
	public boolean isSaved(int gameID) {
		String sql = "SELECT savedGame FROM games WHERE gameID = " + gameID + ";";
		String savedGame = null;
		try (Statement statement = connection.createStatement()) {
			ResultSet rs = statement.executeQuery(sql);
			savedGame = rs.getString(1);
		} catch (SQLException e) {
		    System.out.println(e.getMessage());
		}
		if(savedGame == null || savedGame.length() == 0) {
			return false;
		}
		else {
			return true;
		}
	}
	
	public void removeGameFromDatabase(int gameID) {
		String sql = "DELETE FROM games WHERE gameID = " + gameID + " AND savedGame IS NOT NULL;";
		try (Statement statement = connection.createStatement()) {
			statement.execute(sql);
		} catch (SQLException e) {
		    System.out.println(e.getMessage());
		}
	}
	
	public void removeUnsavedGames() {
		String sql = "DELETE FROM games WHERE savedGame IS NULL AND winner IS NULL;";
		try (Statement statement = connection.createStatement()) {
			statement.execute(sql);
		} catch (SQLException e) {
		    System.out.println(e.getMessage());
		}
	}
}
