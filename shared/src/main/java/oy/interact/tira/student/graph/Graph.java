package oy.interact.tira.student.graph;

import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

import oy.interact.tira.student.graph.Edge.EdgeType;
import oy.interact.tira.util.NotYetImplementedException;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Stack;

/**
 * Implementation of the graph data structure and associated algorithms.
 * <p>
 * This class implements the graph data structure and various
 * algorithms like breadth-first search, depth-first search and the Dijkstra
 * path finding algorithm.
 * <p>
 * The class needs your attention, dear student. Implement the methods
 * marked TODO in the comments, based on what you have learned about
 * graphs.
 * <p>
 * The Graph as a generic (template) class can use any data types conforming to 
 * the Comparable interface.
 * <p>
 * This implementation uses edge lists to store the graph vertices
 * and edges.
 * 
 * @author Antti Juustila
 * @version 1.0
 */
public class Graph<T> {

   /** A listener that must be told whenever a search algorithm meets a vertex
    * it has not met before. This must be done in BFS and DFS algorithms.
    */
   private GraphPathListener<T> listener;

   /** The edge list of the graph. Select and instantiate
    * a suitable type of Map, depending on application needs.
    */
   private Map<Vertex<T>, List<Edge<T>>> edgeList = null;
   
   /**
    * Constructor instantiates a suitable Map data structure.
    *
    * A listener is provided as a parameter. Graph must notify the
    * listener when searching the graph, by calling listener.pathChanged(),
    * whenever a new vertex is met on the search path.
    */
   public Graph(GraphPathListener<T> listener) {
      this.listener = listener;
      this.edgeList = new HashMap<>();
   }

   /**
    * Clears the graph from all data.
    */
   public void clear() {
      edgeList.clear();
   }

   /**
    * Returns the map of vertices with their edges.
    *
    * @return The edge list for the graph.
    */
   public Map<Vertex<T>, List<Edge<T>>> getEdgeList() {
      return edgeList;
   }

   /**
    * Creates a vertex holding the dataItem (node in a vertex) in the graph.
    * Use this method always to add vertices to the graph.
    *
    * Create the vertex object with the data item, then create an empty
    * list of edges, and put the vertex and the empty list to the Map.
    *
    * The newly created vertex must have an empty list of edges.
    * 
    * @param element The data item to put in the vertex of the graph.
    * @return Returns the created vertex, placed in the graph's edge list.
    */
   public Vertex<T> createVertexFor(T element) {
      Vertex<T> vertex = new Vertex<>(element);
      edgeList.put(vertex, new ArrayList<>());
      return vertex;
   }

   /**
    * Get all the vertices of the graph in a Set.

    * @return A Set with all the vertices of the graph.
    */
   public Set<Vertex<T>> getVertices() {
      return edgeList.keySet();
   }

   /**
    * Adds an edge to the graph. Note that the vertices MUST have been created 
    * earlier by calling {@code createVertexFor(T)} and are already in the graph.
    *
    * @param type The type of the edge, either directed or undirected.
    * @param source The source vertex of the edge.
    * @param destination The destination vertex of the edge.
    * @param weight The weight of the edge.
    */
   public void addEdge(Edge.EdgeType type, Vertex<T> source, Vertex<T> destination, double weight) {
      Edge<T> edge = new Edge<>(source, destination, weight);
      edgeList.get(source).add(edge);
      if (type == EdgeType.UNDIRECTED) {
         Edge<T> oppositeEdge = new Edge<>(destination, source, weight);
         edgeList.get(destination).add(oppositeEdge);
      }
   }

   /**
    * Adds a directed edge to the graph. Note that the vertices MUST have been created 
    * earlier by calling  {@code createVertexFor(T)}.
    *
    * @param source The source vertex of the edge.
    * @param destination The destination vertex of the edge.
    * @param weight The weight of the edge.
    */
   public void addDirectedEdge(Vertex<T> source, Vertex<T> destination, double weight) {
      addEdge(EdgeType.DIRECTED, source, destination, weight);
   }

   /**
    * Gets the edges of the specified vertex. The vertex must be
    * already in the graph.
    *
    * @param source The vertex edges of which we wish to get.
    * @return Returns the edges of the vertex or an empty list if no edges from the source.
    */
   public List<Edge<T>> getEdges(Vertex<T> source) {
      return edgeList.get(source);
   }

   /**
    * Gets a vertex for the specified node (contents) in a vertex, if found.
    * If the vertex with the node value is not found, returns null.
    * Use `equals` to search for the element from the vertices.
    *
    * @param element The value of T that is in some Vertex in the graph.
    * @return The vertex containing the node, or null if no vertex contains the element.
    */
   public Vertex<T> getVertexFor(T element) {
      for (Map.Entry<Vertex<T>, List<Edge<T>>> entry: edgeList.entrySet()) {
         T currentElement = entry.getKey().getElement();
         if (element.equals(currentElement)) {
            return entry.getKey();
         }
      }
      return null;
   }

   /**
    * Does a breadth first search on the graph.
    *
    * Algorithm MUST call listener.pathChanged(vertex) whenever a 
    * new vertex is visited when doing the search.
    *
    * If target is null, search is done for the whole graph. Otherwise,
    * search MUST be stopped when the target vertex is found.
    *
    * Returns a list of vertices in the order they were met in the graph.
    * If graph is empty, returns an empty list.
    * 
    * @param from   The vertex where the search is started from.
    * @param target An optional ending vertex, null if not given.
    * @return Returns all the visited vertices traversed while doing BFS, in order
    *         they were found.
    */
   public List<Vertex<T>> breadthFirstSearch(Vertex<T> from, Vertex<T> target) {
      List<Vertex<T>> result = new ArrayList<>();
      if (edgeList.isEmpty()) {
         return result;
      }

      Queue<Vertex<T>> verticesToHandle = new LinkedList<>();
      Set<Vertex<T>> visitedVertices = new HashSet<>();
      verticesToHandle.add(from);
      visitedVertices.add(from);

      while (!verticesToHandle.isEmpty()) {
         Vertex<T> currentVertex = verticesToHandle.remove();
         result.add(currentVertex);
         listener.pathChanged(currentVertex);
         if (target != null && visitedVertices.contains(target)) {
            break;
         }
         for (Edge<T> edge: edgeList.get(currentVertex)) {
            Vertex<T> next = edge.getDestination();
            if (!visitedVertices.contains(next)) {
               verticesToHandle.add(next);
               visitedVertices.add(next);
            }
         }
      }

      return result;
   }

   /**
    * Does depth first search (DFS) of the graph starting from a vertex.
    * 
    * Algorithm MUST call listener.pathChanged(vertex) whenever a 
    * new vertex is visited when doing the search.
    *
    * If target is null, search is done for the whole graph. Otherwise,
    * search MUST be stopped when the target vertex is found.
    *
    * Returns a list of vertices in the order they were met in the graph.
    * If graph is empty, returns an empty list.
    * 
    * @param from   The vertex where the search is started from.
    * @param target An optional ending vertex, null if not given.
    * @return Returns all the visited vertices traversed while doing DFS.
    */
   public List<Vertex<T>> depthFirstSearch(Vertex<T> from, Vertex<T> target) {
      List<Vertex<T>> result = new ArrayList<>();
      if (edgeList.isEmpty()) {
         return result;
      }

      Stack<Vertex<T>> verticesToHandle = new Stack<>();
      Set<Vertex<T>> visitedVertices = new HashSet<>();
      verticesToHandle.push(from);
      visitedVertices.add(from);
      result.add(from);
      listener.pathChanged(from);

      while (!verticesToHandle.isEmpty() && (target == null || !visitedVertices.contains(target))) {    
         Vertex<T> currentVertex = verticesToHandle.peek();

         boolean foundNewEdge = false;
         for (Edge<T> edge: edgeList.get(currentVertex)) {
            Vertex<T> next = edge.getDestination();
            if (!visitedVertices.contains(next)) {
               verticesToHandle.push(next);
               visitedVertices.add(next);
               result.add(next);
               listener.pathChanged(next);

               foundNewEdge = true;
               break;
            }
         }
         if (!foundNewEdge) {
            verticesToHandle.pop();
         }
      }

      return result;
   }
   
   // Dijkstra starts here.

   /**
    * The result of the Dijkstra's search.
    */
   public class DijkstraResult<E> {
      public boolean pathFound = false;
      public List<E> path;
      public int steps = 0;
      public double totalWeigth = 0.0;

      @Override
      public String toString() {
         StringBuilder builder = new StringBuilder();
         builder.append(String.format("Dikstra result:\n- Path found: %s%n", (pathFound ? "yes" : "no")));
         if (pathFound) {
            builder.append(String.format("- steps: %d%n", steps));
            builder.append(String.format("- total edge weights: %.2f%n", totalWeigth));
            if (null != path) {
               builder.append(String.format("- path: %s", path.toString()));
            } else {
               builder.append("Path not found\n");
            }
         }
         return builder.toString();
      }
   }

   /**
    * Finds the shortest path from start to end using Dijkstra's algorithm.
    * 
    * NOTE: Always when you add an element to the path found,
    * you MUST call listener.pathChanged with the vertex of the element.
    *
    * Call listener.pathChanged from the route's source and destination vertices,
    * as you find them. Ask help if you do not know how to do it, or the
    * animation in the GUI does not look right.
    *
    * The return value contains information about the shortest path found.
    *
    * @param start The vertex to start from.
    * @param end The vertex to search the shortest path to.
    * @return An object containing information about the result of the search.
    */
   public DijkstraResult<T> shortestPathDijkstra(Vertex<T> start, Vertex<T> end) {
      DijkstraResult<T> result = new DijkstraResult<>();
      result.pathFound = false; // set this to true if a path is found in search
      result.path = null;
      result.steps = 0;
      result.totalWeigth = 0.0;
      // This current path will then be returned with DijkstraResult as the path found
      ArrayList<T> currentPath = new ArrayList<>();

      Map<Vertex<T>, Visit<T>> shortestPaths = shortestPathsFrom(start);
      if (shortestPaths.containsKey(end)) {
         List<Edge<T>> pathToEnd = route(end, shortestPaths);

         Vertex<T> startVertex = pathToEnd.getFirst().getSource();
         currentPath.add(startVertex.getElement());
         listener.pathChanged(startVertex);
         for (Edge<T> edge: pathToEnd) {
            Vertex<T> nextVertex = edge.getDestination();
            currentPath.add(nextVertex.getElement());
            listener.pathChanged(nextVertex);
            result.totalWeigth += edge.getWeigth();
         }

         result.pathFound = true;
         result.path = currentPath;
         result.steps = currentPath.size() - 1;
      }

      if (result.pathFound) {
         result.path = currentPath;
      }
      return result;
   }


   /**
    * Finds a route to a destination using paths already constructed.
    * Before calling this method, cal {@link shortestPathsFrom} to construct
    * the paths from the staring vertex of Dijkstra algorithm.
    *
    * A helper method for implementing the Dijkstra algorithm.
    * 
    * @param toDestination The destination vertex to find the route to.
    * @param paths The paths to search the destination.
    * @return Returns the vertices forming the route to the destination.
    */
   public List<Edge<T>> route(Vertex<T> toDestination, Map<Vertex<T>, Visit<T>> paths) {
      List<Edge<T>> path = new ArrayList<>();

      Vertex<T> previousVertex = toDestination;
      Visit<T> visit = paths.get(previousVertex);
      assert visit != null;
      while (visit.type != Visit.Type.START) {
         path.add(0, visit.edge);
         previousVertex = visit.edge.getSource();
         visit = paths.get(previousVertex);
         assert visit != null;
      }

      return path;
   }

   public double distance(Vertex<T> destination, Map<Vertex<T>, Visit<T>> paths) {
      double distanceByWeight = 0.0;

      List<Edge<T>> path = route(destination, paths);
      for (Edge<T> edge: path) {
         distanceByWeight += edge.getWeigth();
      }

      return distanceByWeight;
   }

   /**
    * Finds the shortest paths in the graph from the starting vertex.
    *
    * In doing Dijkstra, first call this method, then call {@link route}
    * with the paths collected using this method, to get the shortest path to the destination.
    *
    * @param start The starting vertex for the path searching.
    * @return Returns the visits from the starting vertex.
    * @see oy.tol.tira.graph.Graph#route(Vertex, Map)
    */
   public Map<Vertex<T>, Visit<T>> shortestPathsFrom(Vertex<T> start) {
      Map<Vertex<T>, Visit<T>> paths = new HashMap<>();

      paths.put(start, new Visit<>());

      Comparator<Vertex<T>> priorityComparator = new Comparator<>() {
         @Override
         public int compare(Vertex<T> vertex1, Vertex<T> vertex2) {
            return (int)(distance(vertex1, paths) - distance(vertex2, paths));
         }
      };
      PriorityQueue<Vertex<T>> vertexQueueByDistance = new PriorityQueue<>(priorityComparator);

      vertexQueueByDistance.add(start);
      while (!vertexQueueByDistance.isEmpty()) {
         Vertex<T> currentVertex = vertexQueueByDistance.remove();
         for (Edge<T> edge: edgeList.get(currentVertex)) {
            Vertex<T> nextVertex = edge.getDestination();

            boolean nextVertexInPath = paths.containsKey(nextVertex);
            if (nextVertexInPath) {
               boolean newDistanceLonger = distance(currentVertex, paths) + edge.getWeigth() >= distance(nextVertex, paths);
               if (newDistanceLonger) {
                  continue;
               }
            }

            paths.put(nextVertex, new Visit<>(Visit.Type.EDGE, edge));
            vertexQueueByDistance.add(nextVertex);
         }
      }

      return paths;
   }

   /**
    * Provides a string representation of the graph, printing  out the vertices and edges.
    * <p>
    * Quite useful if you need to debug issues with algorithms. You can see is the graph
    * what it is supposed to be like.
    * <p>
    * Simple graph as a string would look like this:<br/>
    * <pre>
    * Created simple undirected graph where integers are vertice values:
    * [1] -> [ 2 ]
    * [2] -> [ 1, 3, 4, 5 ]
    * [3] -> [ 2, 4, 5 ]
    * [4] -> [ 2, 3, 5 ]
    * [5] -> [ 2, 3, 4 ]
    * </pre> 
    * @return The graph as a string.
    */
   @Override
   public String toString() {
      StringBuilder output = new StringBuilder();
      for (Map.Entry<Vertex<T>, List<Edge<T>>> entry : edgeList.entrySet()) {
         output.append("[");
         output.append(entry.getKey().toString());
         output.append("] -> [ ");
         int counter = 0;
         int count = entry.getValue().size();
         for (Edge<T> edge : entry.getValue()) {
            output.append(edge.getDestination().toString());
            if (counter < count - 1) {
               output.append(", ");
            }
            counter++;
         }
         output.append(" ]\n");
      }
      return output.toString();
   }
}
