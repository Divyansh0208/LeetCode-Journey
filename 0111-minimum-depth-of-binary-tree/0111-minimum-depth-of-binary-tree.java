class Solution {
    public int minDepth(TreeNode root) {
        if(root==null) return 0;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        int d=1;
        while(!q.isEmpty()){
            int lS=q.size();
            for(int i=0;i<lS;i++){
                TreeNode c=q.poll();
                if(c.left==null && c.right==null) return d;
                if(c.left!=null) q.add(c.left);
                if(c.right!=null) q.add(c.right);
            }
            d++;
        }
        return d;
    }
}