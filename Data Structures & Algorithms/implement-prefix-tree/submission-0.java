class TreeNode {
    public Map<String, TreeNode> children;
    public boolean isEndOfWord;

    public TreeNode() {
        this.children = new HashMap<>();
        this.isEndOfWord = false;
    }
}


class PrefixTree {

    TreeNode root;

    public PrefixTree() {
        this.root = new TreeNode();
    }

    public void insert(String word) {
        TreeNode current = root;

        for(int i = 0; i < word.length(); i++) {
            String s = word.substring(i, i + 1);
            if(! current.children.containsKey(s)) {
                current.children.put(s, new TreeNode());
            }
            current = current.children.get(s);
        }

        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        TreeNode current = root;

        for(int i = 0; i < word.length(); i++) {
            String s = word.substring(i, i + 1);
            if(! current.children.containsKey(s)) {
                return false;
            }
            current = current.children.get(s);
        }

        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        TreeNode current = root;

        for(int i = 0; i < prefix.length(); i++) {
            String s = prefix.substring(i, i + 1);
            if(! current.children.containsKey(s)) {
                return false;
            }
            current = current.children.get(s);
        }

        return true;
    }
}
