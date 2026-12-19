/**
 * https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph
 * 
 * Output:
 * ------
 * 2
 * 1
 */

import java.util.ArrayList;
import java.util.List;

public class CountConnectedComponents {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] row : edges) {
            graph.get(row[0]).add(row[1]);
            graph.get(row[1]).add(row[0]);
        }

        boolean[] visited = new boolean[n];
        int components = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, graph, visited);
                components++;
            }
        }

        return components;
    }

    private void dfs(int node, List<List<Integer>> graph, boolean[] visited) {
        visited[node] = true;
        for (int nbh : graph.get(node)) {
            if (!visited[nbh]) {
                dfs(nbh, graph, visited);
            }
        }
    }

    public static void main(String[] args) {
        int[][] edges = {{0,1},{1,2},{3,4}};
        System.out.println(new CountConnectedComponents().countComponents(5, edges));
        int[][] edges2 = {{0,1},{1,2},{2,3},{3,4}};
        System.out.println(new CountConnectedComponents().countComponents(5, edges2));
    }
}

