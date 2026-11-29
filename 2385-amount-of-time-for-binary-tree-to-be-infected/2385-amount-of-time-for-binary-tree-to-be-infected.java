
class Solution {

    // Step 1: Store parent of every node using DFS
    public void markParents(TreeNode root,
                            HashMap<TreeNode, TreeNode> parentMap) {

        if (root == null) {
            return;
        }

        // Store left child's parent
        if (root.left != null) {
            parentMap.put(root.left, root);
            markParents(root.left, parentMap);
        }

        // Store right child's parent
        if (root.right != null) {
            parentMap.put(root.right, root);
            markParents(root.right, parentMap);
        }
    }

    public int amountOfTime(TreeNode root, int start) {

        // Step 2: Create HashMap to store child -> parent
        HashMap<TreeNode, TreeNode> parentMap = new HashMap<>();

        // Step 3: Find the starting node
        TreeNode startNode = null;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            TreeNode curr = q.poll();

            if (curr.val == start) {
                startNode = curr;
            }

            if (curr.left != null) {
                q.add(curr.left);
            }

            if (curr.right != null) {
                q.add(curr.right);
            }
        }

        // Step 4: Create parent mapping
        markParents(root, parentMap);

        // Step 5: BFS to spread infection
        HashSet<TreeNode> visited = new HashSet<>();

        q.add(startNode);
        visited.add(startNode);

        int minutes = 0;

        while (!q.isEmpty()) {

            int size = q.size();
            boolean infected = false;

            // Process all nodes infected in the current minute
            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();

                // Spread infection to left child
                if (curr.left != null && !visited.contains(curr.left)) {
                    visited.add(curr.left);
                    q.add(curr.left);
                    infected = true;
                }

                // Spread infection to right child
                if (curr.right != null && !visited.contains(curr.right)) {
                    visited.add(curr.right);
                    q.add(curr.right);
                    infected = true;
                }

                // Spread infection to parent
                if (parentMap.containsKey(curr)
                    && !visited.contains(parentMap.get(curr))) {

                    TreeNode parent = parentMap.get(curr);

                    visited.add(parent);
                    q.add(parent);
                    infected = true;
                }
            }

            // Increase time only if new nodes got infected
            if (infected) {
                minutes++;
            }
        }

        return minutes;
    }
}
