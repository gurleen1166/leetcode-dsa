class Solution {
    public int widthOfBinaryTree(TreeNode root) {

        if (root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        Queue<Integer> index = new LinkedList<>();

        q.add(root);
        index.add(0);

        int ans = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            int first = 0;
            int last = 0;

            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();
                int idx = index.poll();

                if (i == 0) first = idx;
                if (i == size - 1) last = idx;

                if (curr.left != null) {
                    q.add(curr.left);
                    index.add(2 * idx);
                }

                if (curr.right != null) {
                    q.add(curr.right);
                    index.add(2 * idx + 1);
                }
            }

            ans = Math.max(ans, last - first + 1);
        }

        return ans;
    }
}