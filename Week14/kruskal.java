class Result {

    static class Edge implements Comparable<Edge> {
        int u, v, wt;

        Edge(int u, int v, int wt) {
            this.u = u;
            this.v = v;
            this.wt = wt;
        }

        @Override
        public int compareTo(Edge other) {
            if (this.wt != other.wt) {
                return Integer.compare(this.wt, other.wt);
            }
            return Integer.compare(this.u + this.v + this.wt, other.u + other.v + other.wt);
        }
    }

    static class DSU {
        int[] parent;

        DSU(int n) {
            parent = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                parent[i] = i;
            }
        }

        int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]);
        }

        boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
                return true;
            }
            return false;
        }
    }

    public static int kruskals(int gNodes, List<Integer> gFrom, List<Integer> gTo, List<Integer> gWeight) {
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < gFrom.size(); i++) {
            edges.add(new Edge(gFrom.get(i), gTo.get(i), gWeight.get(i)));
        }

        Collections.sort(edges);

        DSU dsu = new DSU(gNodes);
        int totalWeight = 0;
        int edgesCount = 0;

        for (Edge e : edges) {
            if (dsu.union(e.u, e.v)) {
                totalWeight += e.wt;
                edgesCount++;
                if (edgesCount == gNodes - 1) {
                    break;
                }
            }
        }

        return totalWeight;
    }
}