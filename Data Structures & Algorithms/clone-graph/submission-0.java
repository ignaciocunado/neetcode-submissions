class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;

        Map<Node, Node> clones = new HashMap<>();
        Queue<Node> q = new ArrayDeque<>();
        clones.put(node, new Node(node.val));
        q.add(node);

        while (!q.isEmpty()) {
            Node current = q.poll();
            for (Node neighbor : current.neighbors) {
                if (!clones.containsKey(neighbor)) {
                    clones.put(neighbor, new Node(neighbor.val));
                    q.add(neighbor);
                }

                clones.get(current).neighbors.add(clones.get(neighbor));
            }
        }
        return clones.get(node);
    }
}