import java.util.*;

public class Practice {

  /**
   * Returns the count of vertices with odd values that can be reached from the given starting vertex.
   * The starting vertex is included in the count if its value is odd.
   * If the starting vertex is null, returns 0.
   *
   * Example:
   * Consider a graph where:
   *   5 --> 4
   *   |     |
   *   v     v
   *   8 --> 7 < -- 1
   *   |
   *   v
   *   9
   * 
   * Starting from 5, the odd nodes that can be reached are 5, 7, and 9.
   * Thus, given 5, the number of reachable odd nodes is 3.
   * @param starting the starting vertex (may be null)
   * @return the number of vertices with odd values reachable from the starting vertex
   */
  public static int oddVertices(Vertex<Integer> starting) {

    if(starting == null) return 0;
    // a set to hold our visited points
    // a queue to iterate on and do BFS
    Set<Vertex<Integer>> visited = new HashSet<>();

    Queue<Vertex<Integer>> queue = new ArrayDeque<>();

    // add start to both visited and queue 
    // an int var for counting num of odd verts
    visited.add(starting);
    queue.add(starting);

    int results = 0;

    // a while queue is not empty loop
    while(!queue.isEmpty()){
      //a current variable queue.poll
      Vertex<Integer> curr = queue.poll();

    //if curr/2 returns remainder 1 
    //then add 1 to result var
      if(curr.data % 2 != 0) results++;
    
    //for loop, looping through each of the neighbors
    // add each neighbor to queue if visited
      for(Vertex<Integer> n : curr.neighbors) {
        if(visited.add(n)) queue.add(n);
      }
    }
    return results;
  }

  /**
   * Returns a *sorted* list of all values reachable from the starting vertex (including the starting vertex itself).
   * If duplicate vertex data exists, duplicates should appear in the output.
   * If the starting vertex is null, returns an empty list.
   * They should be sorted in ascending numerical order.
   *
   * Example:
   * Consider a graph where:
   *   5 --> 8
   *   |     |
   *   v     v
   *   8 --> 2 <-- 4
   * When starting from the vertex with value 5, the output should be:
   *   [2, 5, 8, 8]
   *
   * @param starting the starting vertex (may be null)
   * @return a sorted list of all reachable vertex values by 
   */
  public static List<Integer> sortedReachable(Vertex<Integer> starting) {
   //null check 
    if(starting == null) return new ArrayList<>();
    // a visited set and a queue to iterate on 
    Set<Vertex<Integer>> visited = new HashSet<>();
    Queue<Vertex<Integer>> queue = new ArrayDeque<>();

    //add starting value
    visited.add(starting);
    queue.add(starting);

    //an empty List for results 
    ArrayList<Integer> results = new ArrayList<>();

    //while queue is empty loop 
    while(!queue.isEmpty()){

    // curr var = queue.poll()
    Vertex<Integer> curr = queue.poll();
    //add curr to empty results list 
    results.add(curr.data);
    //for each loop through every neighbor in curr
    for(Vertex<Integer> n : curr.neighbors){
    //add n to queue if visited
      if(visited.add(n)) queue.add(n);
      }
    }
    //collections . sort on the results list 
    Collections.sort(results);
    //return results 
    return results;
  }

  /**
   * Returns a sorted list of all values reachable from the given starting vertex in the provided graph.
   * The graph is represented as a map where each key is a vertex and its corresponding value is a set of neighbors.
   * It is assumed that there are no duplicate vertices.
   * If the starting vertex is not present as a key in the map, returns an empty list.
   *
   * @param graph a map representing the graph
   * @param starting the starting vertex value
   * @return a sorted list of all reachable vertex values
   */
  public static List<Integer> sortedReachable(Map<Integer, Set<Integer>> graph, int starting) {
    //null check on the graph and starting
    //check if graph has key 
    if(graph == null || !graph.containsKey(starting)) return new ArrayList<>();

    //visited set and queue for iterating on 
    Set<Integer> visited = new HashSet<>();
    Queue<Integer> queue = new ArrayDeque<>();

    //add starting to visited and queue 
    visited.add(starting);
    queue.add(starting);

    //empty results list 
    ArrayList<Integer> results = new ArrayList<>();

    //while queue is not empty 
    while(!queue.isEmpty()){
    //curr var = queue.poll()
      int curr = queue.poll();
    //add curr to results list
      results.add(curr);
    //for each integer n : graph get or default (curr, Collections.emptySet)
      for(int n : graph.getOrDefault(curr, Collections.emptySet())){
    // if visited .add n  then add n to queue 
        if(visited.add(n)) queue.add(n);
      }
    
  }
    //Collections . sort results 
    Collections.sort(results);
    //return results 
    return results;
  }

  /**
   * Returns true if and only if it is possible both to reach v2 from v1 and to reach v1 from v2.
   * A vertex is always considered reachable from itself.
   * If either v1 or v2 is null or if one cannot reach the other, returns false.
   *
   * Example:
   * If v1 and v2 are connected in a cycle, the method should return true.
   * If v1 equals v2, the method should also return true.
   *
   * @param <T> the type of data stored in the vertex
   * @param v1 the starting vertex
   * @param v2 the target vertex
   * @return true if there is a two-way connection between v1 and v2, false otherwise
   */
  public static <T> boolean twoWay(Vertex<T> v1, Vertex<T> v2) {
    //null check 
    if(v1 == null || v2 == null) return false;
   //call helper method on both points 
   return reachable(v1, v2) && reachable(v2, v1);
  }

    //private helper method for passing both vertex points through '
    private static <T> boolean reachable(Vertex<T> start, Vertex<T> goal){
    //visited set and queue 
    Set<Vertex<T>> seen = new HashSet<>();
    Queue<Vertex<T>> queue = new ArrayDeque<>();

    seen.add(start);
    queue.add(start);

    //while queue is not empty 
    while(!queue.isEmpty()){
    //curr var = queue.poll 
    Vertex<T> curr = queue.poll();
    //if curr == v2 return true;
    if(curr == goal) return true;
    //for each neighbor in curr's set of neighbors
    for(Vertex<T> n : curr.neighbors){
    //if visited . add n then add n to queue 
    if(seen.add(n)) queue.add(n);
      }
    }
      return false;
    }
  
  

  /**
   * Returns whether there exists a path from the starting to ending vertex that includes only positive values.
   * 
   * The graph is represented as a map where each key is a vertex and each value is a set of directly reachable neighbor vertices. A vertex is always considered reachable from itself.
   * If the starting or ending vertex is not positive or is not present in the keys of the map, or if no valid path exists,
   * returns false.
   *
   * @param graph a map representing the graph
   * @param starting the starting vertex value
   * @param ending the ending vertex value
   * @return whether there exists a valid positive path from starting to ending
   */
  public static boolean positivePathExists(Map<Integer, Set<Integer>> graph, int starting, int ending) {
    if(!graph.containsKey(starting) || !graph.containsKey(ending)) return false;
    if(starting<=0 || ending<=0) return false;

    Set<Integer> seen = new HashSet<>();
    Queue<Integer> queue = new ArrayDeque<>();

    seen.add(starting);
    queue.add(starting);

    while(!queue.isEmpty()){
      int curr = queue.poll();
      if(curr <= 0)continue;
      if(curr == ending) return true;    

      for(int n : graph.getOrDefault(curr, Collections.emptySet())){
        if(seen.add(n)) queue.add(n);
      }

    }

    return false;
  }

  /**
   * Returns true if a professional has anyone in their extended network (reachable through any number of links)
   * that works for the given company. The search includes the professional themself.
   * If the professional is null, returns false.
   *
   * @param person the professional to start the search from (may be null)
   * @param companyName the name of the company to check for employment
   * @return true if a person in the extended network works at the specified company, false otherwise
   */
  public static boolean hasExtendedConnectionAtCompany(Professional person, String companyName) {
    // null case handling an empty Professional
    if(person == null) return false; 
    // seen set and queue to iterate on 
    Set<Professional> seen = new HashSet<>();
    Queue<Professional> queue = new ArrayDeque<>();

    // add person to seen and queue 
    seen.add(person);
    queue.add(person);

    //while queue is not empty 
    while(!queue.isEmpty()){
    // current var queue poll 
    Professional curr = queue.poll();
    // if  current person.company == companyName return true
    if(curr.getCompany() == companyName) return true;

    //for (Professional n : curr.connections)
    for(Professional n : curr.getConnections()){
      // if visited add to seen, add to queue 
      if(seen.add(n)) queue.add(n);
    }
  }
    return false;
  }


// Count all nodes that have an outdegree of 0 all Sinks
  public static <T> int countSinks(Vertex<T> start){
    // null check on start 
    if(start == null) return 0;
    // visited set and queue to iterate on 
    Set<Vertex<T>> seen = new HashSet<>();
    Queue<Vertex<T>> queue = new ArrayDeque<>();

    // add start to both queue and visited 
    seen.add(start);
    queue.add(start);
    //results var int count
    int count = 0; 

    // while queue is not empty 
    while(!queue.isEmpty()){
  //current var = queue .poll 
      Vertex<T> curr = queue.poll();
    //if(curr.neighbors.size() == 0) count++;
    if(curr.neighbors.size() == 0) count++;
    //for each Vertex<T> in curr neighbors 
    for(Vertex<T> n : curr.neighbors){
      if(seen.add(n)) queue.add(n);
    }
   
    }


   return count;

    //return count
  }


  // Return a List of Integers of the Node Values that have exactly k neighbors
  public static List<Integer> exactOutdegree(Vertex<Integer> start, int k){
    if(start == null) return new ArrayList<>();

    Set<Vertex<Integer>> seen = new HashSet<>();
    Queue<Vertex<Integer>> queue = new ArrayDeque<>();

    seen.add(start);
    queue.add(start);

    List<Integer> results = new ArrayList<>();

    while(!queue.isEmpty()){
      Vertex<Integer> curr = queue.poll();

      if(curr.neighbors.size() == k) results.add(curr.data);

      for(Vertex<Integer> n : curr.neighbors){
        if(seen.add(n)) queue.add(n);
      }
    }
    Collections.sort(results);
    return results;

  }

//All nodes have an outdegree less than or equal to the limit, return false if not true and return true for empty starting. 

  public static <T> boolean allOutDegreesAtMost(Vertex<T> starting, int limit){
    if(starting == null) return true;

    Set<Vertex<T>> seen = new HashSet<>();
    Queue<Vertex<T>> queue = new ArrayDeque<>();

    seen.add(starting);
    queue.add(starting);

    while(!queue.isEmpty()){
      Vertex<T> curr = queue.poll();

      if(curr.neighbors.size()<= limit) return true;

      for(Vertex<T> n : curr.neighbors){
        if(seen.add(n)) queue.add(n);
      }

    }
    return false;
  
  }


  public static Map<Integer, Integer> outdegreeMap(Map<Integer, Set<Integer>> graph, int starting){
    if(!graph.containsKey(starting)) return new HashMap<>();

    Set<Integer> seen = new HashSet<>();
    Queue<Integer> queue = new ArrayDeque<>();

    seen.add(starting);
    queue.add(starting);

    Map<Integer, Integer> results = new HashMap<>();

    while(!queue.isEmpty()){

      Integer curr = queue.poll();
      Set<Integer> neighbors = graph.getOrDefault(curr, Collections.emptySet());

      results.put(curr, neighbors.size());

      for(Integer n : neighbors){
        if(seen.add(n)) queue.add(n);
      }
    }
    return results;
  }

  public static int maxReachable(Vertex<Integer> start){
    if(start == null) return Integer.MIN_VALUE;

    Set<Vertex<Integer>> seen = new HashSet<>();
    Queue<Vertex<Integer>> queue = new ArrayDeque<>();

    seen.add(start);
    queue.add(start);

    int count = Integer.MIN_VALUE;

    while(!queue.isEmpty()){
      Vertex<Integer> curr = queue.poll();

      if(curr.data >= count) {
        count = curr.data;
      }

      for(Vertex<Integer> n : curr.neighbors){
        if(seen.add(n)) queue.add(n);
      }
    }
    return count;
  }
    
public static <T> boolean lessThanOutdegreeTwo(Vertex<T> start){
  if(start == null) return true;

  Set<Vertex<T>> seen = new HashSet<>();
  Queue<Vertex<T>> queue = new ArrayDeque<>();

  seen.add(start);
  queue.add(start);

  while(!queue.isEmpty()){
    Vertex<T> curr = queue.poll();

    if(curr.neighbors.size() > 2) return false;

    for(Vertex<T> n : curr.neighbors){
      if(seen.add(n)) queue.add(n);
    }
  }
  
  
  return true;
} 

  /**
   * Returns a list of possible next moves starting from a given position.
   * 
   * Starting from current, which is a [row, column] location, a player can move 
   * by one according to the directions provided.
   * 
   * The directions are given as a 2D array, where each inner array is a [row, column]
   * pair that describes a move. For example, if given the below array it would be possible
   * to move to the right, up, down, or down/left diagonally.
   * {
   *  {0, 1},  // Right
   *  {-1, 0}, // Up
   *  {1, 0},  // Down
   *  {1, -1}  // Down/left diagonal
   * }
   * 
   * However, the player can not move off the edge of the board, or onto any 
   * location that has an 'X' (capital X).
   * 
   * The possible moves are returned as a List of [row, column] pairs. The List
   * can be in any order.
   * 
   * Example:
   * 
   * board: 
   * {
   *  {' ', ' ', 'X'},
   *  {'X', ' ', ' '},
   *  {' ', ' ', ' '}
   * }
   * 
   * current:
   * {1, 2}
   * 
   * directions:
   * {
   *  {0, 1},  // Right
   *  {-1, 0}, // Up
   *  {1, 0},  // Down
   *  {1, -1}  // Down/left diagonal
   * }
   * 
   * expected output (order of list is unimportant):
   * [{2, 2}, {2, 1}]
   * 
   * Explanation:
   * The player starts at {1, 2}.
   * The four directions the player might have to go are right, up, down, and down/left (based on the directions array).
   * They cannot go right because that would go off the edge of the board.
   * They cannot go up because there is an X.
   * They can go down.
   * They can go down/left.
   * The resultant list has the two possible positions.
   * 
   * 
   * You can assume the board is rectangular.
   * You can assume valid input (no nulls, properly sized arrays, current is in-bounds,
   * directions only move 1 square, any row/column pairs are arrays of length 2,
   * directions are unique).
   * 
   * If there are no possible moves, the method returns an empty list.
   * 
   * @param board a rectangular array where 'X' represent an impassible location
   * @param current the [row, column] starting position of the player
   * @param directions an array of [row, column] possible directions
   * @return an unsorted list of next moves
   */
  public static List<int[]> nextMoves(char[][] board, int[] current, int[][] directions) {
    return null;
  }
}
