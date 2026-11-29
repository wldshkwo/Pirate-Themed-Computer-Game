package map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class HexMap {
	private HashMap<String, HexTile> map;
	private int size = 0;
	
	public HexMap() {
		map = new HashMap<String, HexTile>();
	}
	
	public boolean addTile(int q, int r, int s) {
		boolean isAdded = false;
		if (!(this.hasTile(q, r, s))) {
		String key = q + "," + r + "," + s;
		HexTile tile = new HexTile(q, r, s);
		map.put(key, tile);
		isAdded = true;
		}
		return isAdded;
	}
	
	public boolean addTile(HexTile tile) {
		boolean isAdded = false;
		if (!(this.hasTile(tile.getQ(), tile.getR(), tile.getS()))) {
		String key = tile.toKey();
		map.put(key, tile);
		isAdded = true;
		}
		return isAdded;
	}
	
	public void generateMap(int size) {
		this.size = size;
		do {
			//System.out.println("Map generated");
			for (int q = -size; q <= size; q++) {
			    int r1 = Math.max(-size, -q - size);
			    int r2 = Math.min(size, -q + size);
			    for (int r = r1; r <= r2; r++) {
				    	if((r == 0) || (r < 0 && r >= -size/2-1) || (r > 0 && r <= size/2+1)) {
				    		this.addTile(new HexTile(q, r, -q-r));
			    	}
			    }
			}
		}
		while (!isContinuous());
	}
	
	public void generateMap(int size, double fragmentation) {
		this.size = size;
		int i;
		int j;
		do {
			map = new HashMap<String, HexTile>();
			i = 0;
			j = 0;
			//System.out.println(fragmentation);
			//System.out.println("Map generated");
			for (int q = -size; q <= size; q++) {
			    int r1 = Math.max(-size, -q - size);
			    int r2 = Math.min(size, -q + size);
			    for (int r = r1; r <= r2; r++) {
			    	if( ( (r == 0) || (r < 0 && r >= -size/2-1) || (r > 0 && r <= size/2+1) ) ) {
				    	i++;
				    	if( (Math.random() > fragmentation) 
				    		||  ( ( ( (q < 0 && q >= -size && q <= -size+2) || (q > 0 && q <= size && q >= size-2) ) && (r >= -1 && r <= 1) ) || (r == 0) ) ) {
				    		this.addTile(new HexTile(q, r, -q-r));
				    		j++;
				    	}
			    	}
			    }
			}
			/*System.out.println("i:" + i + "\nj:" + j);
			System.out.println("i/j:" + ((double)j/(double)i));
			System.out.println("1.15-fragmentation:" + (1.15-fragmentation));
			System.out.println("0.85-fragmentation:" + (0.85-fragmentation));*/
			/*System.out.println("Continuous? " + isContinuous());
			System.out.println("Fragmented?: " + ( ( ( ((double)j/(double)i) <= (1.15-fragmentation) ) ) && ( ((double)j/(double)i) >= (0.85-fragmentation) ) ) );
			System.out.println("Generated? " + (isContinuous() && ( ( ( ((double)j/(double)i) < (1.15-fragmentation) ) ) && ( ((double)j/(double)i) >= (0.85-fragmentation) ) )));*/
		}
		while (!(isContinuous() && ( ( ( ((double)j/(double)i) <= (1.15-fragmentation) ) ) && ( ((double)j/(double)i) >= (0.85-fragmentation) ) )));
	}
	
	public boolean isContinuous() {
		for(HexTile tile : map.values()) {
			ArrayList<HexTile> path = findPath(tile, getTile("0,0,0"));
			//ArrayList<HexTile> neighbors = getNeighbors(tile);
			//System.out.println(neighbors.size());
			if( !(tile.toKey().equals("0,0,0")) && (path.isEmpty() || path.size() > Math.round((double)size*1.15)) ) {
				return false;
			}
		}
		return true;
	}
	
	public ArrayList<HexTile> findPath(HexTile srcTile, HexTile destTile) {
		Queue<HexTile> unvisitedTiles = new LinkedList<HexTile>();
		ArrayList<HexTile> path = new ArrayList<HexTile>();
		Map<HexTile, HexTile> cameFrom = new HashMap<HexTile, HexTile>();
		
		unvisitedTiles.add(srcTile);
	    cameFrom.put(srcTile, null); 
		// if tile is not empty
		while(!unvisitedTiles.isEmpty()) {
			HexTile tempTile = unvisitedTiles.poll();
				if (tempTile.equals(destTile)) {
		            while (tempTile != null) {
		                path.add(tempTile); // Add to front to build path from start to end
		                tempTile = cameFrom.get(tempTile);
		            }
		            return path;
		        }		 
		        // Neighbors
		        for (HexTile neighbor : getNeighbors(tempTile)) {
		            if (!cameFrom.containsKey(neighbor)) { // If not visited
		                unvisitedTiles.add(neighbor);
		                cameFrom.put(neighbor, tempTile); // Store where we came from
		            }
		        }
		}
		return path;
	}
	
	public void generateMap2(int radiusQ, int radiusR) {
		for (int q = -radiusQ; q <= radiusQ; q++) {
		    int r1 = Math.max(-radiusR, -q - radiusR);
		    int r2 = Math.min( radiusR, -q + radiusR);
		    for (int r = r1; r <= r2; r++) {
		        this.addTile(new HexTile(q, r, -q-r));
		    }
		}
	}
	
	public void generateRectMap(int top, int bottom, int right, int left) {
		for (int r = top; r <= bottom; r++) { // pointy top
		    int r_offset = (int)Math.floor(r/2.0); // or r>>1
		    for (int q = left - r_offset; q <= right - r_offset; q++) {
		        this.addTile(new HexTile(q, r, -q-r));
		    }
		}
	}
	
	public HexTile getTile(String key) {
		HexTile tile = map.get(key);
		return tile;
	}
	
	public boolean hasTile(int q, int r, int s) {
		boolean hasTile = false;
		String key = q + "," + r + "," + s;
		if (map.containsKey(key)) {
			hasTile = true;
		}
		return hasTile;
	}
	
	public String toString() {
		String str = "Map (" + size + "):\n";
		for(HexTile tile: map.values()) {
			str += tile.toString();
			if (tile.getUnit() != null) {
				str += ", " + tile.getUnit().toString();
			}
			str += "\n";
		}
		return str;
	}
	
	public HashMap<String, HexTile> getMap() {
		return map;
	}
	
	public ArrayList<HexTile> getNeighbors(HexTile tile) {
		ArrayList<HexTile> neighbors = new ArrayList<HexTile>();
		String key = "";
		int Q = tile.getQ();
		int R = tile.getR();
		int S = tile.getS();
		key = String.valueOf(Q+1)+","+String.valueOf(R-1)+","+String.valueOf(S);
		// 1,-1,0
		if(map.containsKey(key)) {
			neighbors.add(map.get(key));
		}
		// 1,0,-1
		key = String.valueOf(Q+1)+","+String.valueOf(R)+","+String.valueOf(S-1);
		if(map.containsKey(key)) {
			neighbors.add(map.get(key));
		}
		// 0,1,-1
		key = String.valueOf(Q)+","+String.valueOf(R+1)+","+String.valueOf(S-1);
		if(map.containsKey(key)) {
			neighbors.add(map.get(key));
		}
		// -1,1,0
		key = String.valueOf(Q-1)+","+String.valueOf(R+1)+","+String.valueOf(S);
		if(map.containsKey(key)) {
			neighbors.add(map.get(key));
		}
		// -1,0,1
		key = String.valueOf(Q-1)+","+String.valueOf(R)+","+String.valueOf(S+1);
		if(map.containsKey(key)) {
			neighbors.add(map.get(key));
		}
		// 0,-1,1
		key = String.valueOf(Q)+","+String.valueOf(R-1)+","+String.valueOf(S+1);
		if(map.containsKey(key)) {
			neighbors.add(map.get(key));
		}
		return neighbors;
	}
	
	public int getSize() {
		return this.size;
	}
	
	public void setSize(int size) {
		this.size = size;
	}
}
