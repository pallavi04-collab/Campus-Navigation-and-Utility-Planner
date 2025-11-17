import java.util.*;

class Building {
    int id;
    String name;
    String location;

    Building(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public String toString() {
        return id + " - " + name + " (" + location + ")";
    }
}

class BSTNode {
    Building data;
    BSTNode left, right;
    BSTNode(Building b) { data = b; left = right = null; }
}

class BST {
    BSTNode root;
    BST() { root = null; }

    void insert(Building b) { root = insertRec(root, b); }
    private BSTNode insertRec(BSTNode node, Building b) {
        if (node == null) return new BSTNode(b);
        if (b.id < node.data.id) node.left = insertRec(node.left, b);
        else node.right = insertRec(node.right, b);
        return node;
    }

    void inorder() { inorderRec(root); System.out.println(); }
    private void inorderRec(BSTNode node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.println(node.data);
        inorderRec(node.right);
    }

    void preorder() { preorderRec(root); System.out.println(); }
    private void preorderRec(BSTNode node) {
        if (node == null) return;
        System.out.println(node.data);
        preorderRec(node.left);
        preorderRec(node.right);
    }

    void postorder() { postorderRec(root); System.out.println(); }
    private void postorderRec(BSTNode node) {
        if (node == null) return;
        postorderRec(node.left);
        postorderRec(node.right);
        System.out.println(node.data);
    }
}

class AVLNode {
    Building data;
    AVLNode left, right;
    int height;
    AVLNode(Building b) { data = b; left = right = null; height = 1; }
}

class AVL {
    AVLNode root;
    AVL() { root = null; }

    int height(AVLNode n) { return (n == null) ? 0 : n.height; }
    int balance(AVLNode n) { return (n == null) ? 0 : height(n.left) - height(n.right); }

    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        System.out.println("RR Rotation Performed");
        return x;
    }

    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        System.out.println("LL Rotation Performed");
        return y;
    }

    void insert(Building b) { root = insertRec(root, b); }
    private AVLNode insertRec(AVLNode node, Building b) {
        if (node == null) return new AVLNode(b);
        if (b.id < node.data.id) node.left = insertRec(node.left, b);
        else node.right = insertRec(node.right, b);

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int bal = balance(node);

        if (bal > 1 && b.id < node.left.data.id) return rightRotate(node);
        if (bal < -1 && b.id > node.right.data.id) return leftRotate(node);
        if (bal > 1 && b.id > node.left.data.id) {
            System.out.println("LR Rotation Occurred");
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (bal < -1 && b.id < node.right.data.id) {
            System.out.println("RL Rotation Occurred");
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    void inorder() { inorderRec(root); System.out.println(); }
    private void inorderRec(AVLNode n) {
        if (n == null) return;
        inorderRec(n.left);
        System.out.println(n.data);
        inorderRec(n.right);
    }

    int getHeight() { return height(root); }
}

class Graph {
    int V;
    ArrayList<Integer>[] adjList;
    int[][] adjMatrix;

    @SuppressWarnings("unchecked")
    Graph(int V) {
        this.V = V;
        adjList = new ArrayList[V];
        for (int i = 0; i < V; i++) adjList[i] = new ArrayList<>();
        adjMatrix = new int[V][V];
    }

    void addEdge(int u, int v, int w) {
        adjList[u].add(v);
        adjList[v].add(u);
        adjMatrix[u][v] = w;
        adjMatrix[v][u] = w;
    }

    void BFS(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        visited[start] = true; q.add(start);
        System.out.print("BFS: ");
        while (!q.isEmpty()) {
            int u = q.poll();
            System.out.print(u + " ");
            for (int nb : adjList[u]) {
                if (!visited[nb]) { visited[nb] = true; q.add(nb); }
            }
        }
        System.out.println();
    }

    void DFS(int start) {
        boolean[] visited = new boolean[V];
        System.out.print("DFS: ");
        dfsUtil(start, visited);
        System.out.println();
        
    }

    private void dfsUtil(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");
        for (int nb : adjList[u]) if (!visited[nb]) dfsUtil(nb, visited);
    }
}

class Dijkstra {
    static int[] dijkstra(int[][] graph, int src) {
        int n = graph.length;
        int[] dist = new int[n];
        boolean[] vis = new boolean[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!vis[j] && (u == -1 || dist[j] < dist[u])) u = j;
            }
            if (u == -1 || dist[u] == Integer.MAX_VALUE) break;
            vis[u] = true;
            for (int v = 0; v < n; v++) {
                if (graph[u][v] != 0 && !vis[v] && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }
        return dist;
    }
}

class Edge implements Comparable<Edge> {
    int u, v, w;
    Edge(int u, int v, int w) { this.u = u; this.v = v; this.w = w; }
    public int compareTo(Edge other) { return this.w - other.w; }
}

class UnionFind {
    int[] parent;
    UnionFind(int n) { parent = new int[n]; for (int i = 0; i < n; i++) parent[i] = i; }
    int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }
    void union(int a, int b) { a = find(a); b = find(b); parent[b] = a; }
}

class Kruskal {
    static int kruskal(ArrayList<Edge> edges, int n) {
        Collections.sort(edges);
        UnionFind uf = new UnionFind(n);
        int cost = 0;
        System.out.println("Kruskal MST Edges:");
        for (Edge e : edges) {
            if (uf.find(e.u) != uf.find(e.v)) {
                System.out.println(e.u + " - " + e.v + " : " + e.w);
                cost += e.w;
                uf.union(e.u, e.v);
            }
        }
        return cost;
    }
}

class ExpNode {
    String val;
    ExpNode left, right;
    ExpNode(String v) { val = v; left = right = null; }
}

class ExpressionTree {
    static int eval(ExpNode root) {
        if (root.left == null && root.right == null) {
            return Integer.parseInt(root.val);
        }
        int L = eval(root.left);
        int R = eval(root.right);
        switch (root.val) {
            case "+": return L + R;
            case "-": return L - R;
            case "*": return L * R;
            case "/": return L / R;
        }
        return 0;
    }
}

public class CampusPlanner {
    public static void main(String[] args) {
        System.out.println("\n=== CAMPUS NAVIGATION & UTILITY PLANNER (Java) ===\n");

        Building[] buildings = {
            new Building(3, "CSE Block", "North Wing"),
            new Building(1, "Admin", "Main Gate"),
            new Building(5, "Library", "Central Area"),
            new Building(2, "Cafeteria", "East Wing"),
            new Building(4, "Sports Complex", "South Area")
        };

        BST bst = new BST();
        for (Building b : buildings) bst.insert(b);
        System.out.println("BST Inorder:");
        bst.inorder();

        AVL avl = new AVL();
        for (Building b : buildings) avl.insert(b);
        System.out.println("AVL Inorder:");
        avl.inorder();
        System.out.println("BST height (approx) and AVL height:");
        System.out.println("AVL Height: " + avl.getHeight());

        Graph g = new Graph(6);
        g.addEdge(0, 1, 4);
        g.addEdge(1, 2, 2);
        g.addEdge(2, 3, 3);
        g.addEdge(3, 4, 6);

        System.out.println("\nGraph Traversals:");
        g.BFS(0);
        g.DFS(0);

        int[] dist = Dijkstra.dijkstra(g.adjMatrix, 0);
        System.out.println("\nDijkstra distances from 0:");
        for (int i = 0; i < dist.length; i++) {
            System.out.println("0 -> " + i + " = " + (dist[i] == Integer.MAX_VALUE ? -1 : dist[i]));
        }

        ArrayList<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0,1,4));
        edges.add(new Edge(1,2,2));
        edges.add(new Edge(2,3,3));
        edges.add(new Edge(3,4,6));
        System.out.println("\nKruskal MST cost: " + Kruskal.kruskal(edges, 5));

        ExpNode root = new ExpNode("+");
        root.left = new ExpNode("*");
        root.right = new ExpNode("3");
        root.left.left = new ExpNode("2");
        root.left.right = new ExpNode("4");
        System.out.println("\nExpression Tree Eval (2*4 + 3): " + ExpressionTree.eval(root));
    }
}
