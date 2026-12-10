import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'shortestReach' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. 2D_INTEGER_ARRAY edges
     *  3. INTEGER s
     */
    static class Edge{
        int to, weight;
        
        Edge(int to, int weight){
            this.to = to;
            this.weight = weight;
        }
    }
    
    static class Node implements Comparable<Node>{
        int id, dist;
        
        Node (int id, int dist){
            this.id = id;
            this.dist = dist;
        }
        
        @Override
        public int compareTo(Node other){
            return Integer.compare(this.dist, other.dist);
        }
    }
	
	public static List<Integer> shortestReachC1(int n, List<List<Integer>> edges, int s) {
    List<List<Edge>> adj = new ArrayList<>();
		for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
		
		for (List<Integer> e : edges) {
			int u = e.get(0), v = e.get(1), w = e.get(2);
			adj.get(u).add(new Edge(v, w));
			adj.get(v).add(new Edge(u, w));
		}

		int[] dist = new int[n + 1];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[s] = 0;

		boolean[] visited = new boolean[n + 1];
		PriorityQueue<Node> pq = new PriorityQueue<>();
		pq.add(new Node(s, 0));

		while (!pq.isEmpty()) {
			Node curr = pq.poll();
			int u = curr.id;

			// Nếu đỉnh đã chốt đường đi ngắn nhất trước đó thì bỏ qua
			if (visited[u]) continue;
			visited[u] = true;

			for (Edge edge : adj.get(u)) {
				int v = edge.to;
				int w = edge.weight;
				if (!visited[v] && dist[u] + w < dist[v]) {
					dist[v] = dist[u] + w;
					pq.add(new Node(v, dist[v]));
				}
			}
		}

		List<Integer> result = new ArrayList<>();
		for (int i = 1; i <= n; i++) {
			if (i == s) continue;
			result.add(dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
		}
		return result;
	}
    public static List<Integer> shortestReachC2(int n, List<List<Integer>> edges, int s) {
    // Write your code here
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i <= n;i++){
            adj.add(new ArrayList<>());
        }
        
        for (List<Integer> e : edges){
            int u = e.get(0), v = e.get(1), w = e.get(2);
            adj.get(u).add(new Edge(v, w));
            adj.get(v).add(new Edge(u, w));
        }
        
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;
        
        TreeSet<Node> set = new TreeSet<>();
        set.add(new Node(s, 0));
        
        while (!set.isEmpty()){
            Node curr = set.pollFirst();
            int u = curr.id;
            
            for (Edge edge :  adj.get(u)){
                int v = edge.to;
                int w = edge.weight;
                
                if (dist[u] + w < dist[v]){
                    if (dist[v] != Integer.MAX_VALUE) {
                        set.remove(new Node(v, dist[v]));
                    }
                    dist[v] = dist[u] + w;
                    set.add(new Node(v, dist[v]));
                }
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= n; i++){
            if (i == s) continue;
            res.add(dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
        }    
        return res;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
                String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                int n = Integer.parseInt(firstMultipleInput[0]);

                int m = Integer.parseInt(firstMultipleInput[1]);

                List<List<Integer>> edges = new ArrayList<>();

                IntStream.range(0, m).forEach(i -> {
                    try {
                        edges.add(
                            Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                        );
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                });

                int s = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> result = Result.shortestReach(n, edges, s);

                bufferedWriter.write(
                    result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                    + "\n"
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}
