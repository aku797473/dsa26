/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

// Definition for Node.
      

class Solution {
    Map<Node, Node> map = new HashMap<>(); // track cloned nodes

    public Node cloneGraph(Node node) {
        if (node == null) return null;
        
        if (map.containsKey(node)) {
            return map.get(node); // return already cloned node
        }

        Node clone = new Node(node.val); // clone current node
        map.put(node, clone);

        // clone neighbors recursively
        for (Node n : node.neighbors) {
            clone.neighbors.add(cloneGraph(n));
        }

        return clone;
    }
}
