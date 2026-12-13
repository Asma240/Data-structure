
class Solution {
    public int maxDepth(TreeNode root) {

        if(root == null) return 0;

        Queue<TreeNode> elementqueue = new LinkedList<>();

        elementqueue.add(root);
        int noflevel = 0;

        while(true) {

            int CountAtLevel = elementqueue.size();

            if(CountAtLevel == 0) {
                return noflevel;
            }

            while(CountAtLevel > 0) {

                TreeNode element = elementqueue.poll();

                if(element.left != null)
                    elementqueue.add(element.left);

                if(element.right != null)
                    elementqueue.add(element.right);

                CountAtLevel--;
            }

            noflevel++;
        }
    }
}
