import java.util.*;  

//this class converts the game grid into a graph and uses Breadth First Search to find the size of a connected component of same-colored cells.”
public class CellGraph {

    private Map<String, List<String>> adj = new HashMap<>();
//used an adjacency list because it is memory efficient and sparse  and suitable for grid graphs.
    //"1,1" → ["0,1", "2,1", "1,0", "1,2"]
    
    // Constructor: builds the graph from the grid
    public CellGraph(){

        // Loop through each cell in the grid
        for(int r = 0; r < Grid.SIZE; r++){
            for(int c = 0; c < Grid.SIZE; c++){
                //Visits every cell in the grid. o(n2)
                
            	//Each cell is stored as a string "2,5"
            	// Initialize empty neighbor list
                String node = r + "," + c;

                // Initialize adjacency list for this node
                adj.put(node, new ArrayList<>());//each nodegets an empty list to store its neighbors

                // Add upper neighbor if not in first row
                if(r > 0)
                    adj.get(node).add((r - 1) + "," + c);

                // Add lower neighbor if not in last row
                if(r < Grid.SIZE - 1)
                    adj.get(node).add((r + 1) + "," + c);

                // Add left neighbor if not in first column
                if(c > 0)
                    adj.get(node).add(r + "," + (c - 1));

                // Add right neighbor if not in last column
                if(c < Grid.SIZE - 1)
                    adj.get(node).add(r + "," + (c + 1));
            }
        }
        // At this point, the grid is converted into a graph
        // o(n2)
    }

    // BFS method to find size of connected same-color cluster
    public int bfs(Grid g, int r, int c, char col){

        // Get the current grid state
        char[][] board = g.get();

        // Visited array to avoid revisiting cells
        boolean[][] vis = new boolean[Grid.SIZE][Grid.SIZE];

        // Queue used for Breadth First Search fifo level by level 
        Queue<int[]> q = new LinkedList<>();//level by level

        // Start BFS from the given cell
        q.add(new int[]{r, c});
        vis[r][c] = true;
//We push the starting node into the queue and mark it visited to begin BFS traversal.
        // Count starts from 1 (starting cell)
        int cnt = 1;
        //starting cell is already part of the cluster.
        // BFS traversal
        while(!q.isEmpty()){

            // Remove the front cell from the queue
            int[] cur = q.poll();

            // Traverse all adjacent neighbors of the current cell
            for(String nb : adj.get(cur[0] + "," + cur[1])){

                // Extract row and column from neighbor string
                int nr = Integer.parseInt(nb.split(",")[0]);
                int nc = Integer.parseInt(nb.split(",")[1]);

                // Visit the neighbor only if:
                // 1. It is not visited
                // 2. It has the same color
                if(!vis[nr][nc] && board[nr][nc] == col){

                    // Mark neighbor as visited
                    vis[nr][nc] = true;

                    // Add neighbor to queue for further BFS
                    q.add(new int[]{nr, nc});

                    // Increase cluster size
                    cnt++;
                }
            }
        }

        // Return total number of connected same-color cells
        return cnt;
    }
}





 //The CellGraph class converts the game grid into a graph representation and uses Breadth First Search (BFS) to calculate the size of a connected component of same-colored cells.”
/*
 To check patterns

To avoid large connected components

To evaluate moves in the bot logic



This class uses:

Graph representation (Adjacency List)

HashMap

ArrayList

Queue

BFS (Breadth First Search)
 */

