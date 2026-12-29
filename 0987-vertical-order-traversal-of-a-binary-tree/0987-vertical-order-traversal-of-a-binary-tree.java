class Solution {
    class Pair {
        int row,col;
        TreeNode node;
        public Pair(int row, int col, TreeNode node) {
            this.row = row;
            this.col = col;
            this.node = node;
        }
    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Map<Integer, List<Pair>> map = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(0, 0, root));
        
        int minL = 0, maxL = 0;

        while(q.size() > 0) {
            
            Pair p = q.poll();
            int row = p.row;
            int col  = p.col;
            TreeNode node = p.node;

            map.putIfAbsent(col, new ArrayList());
            List<Pair> temp = map.get(col);
            temp.add(p);
            
            minL = Math.min(minL, col);
            maxL = Math.max(maxL, col);

            if(node.left != null) q.add(new Pair(row+1, col-1, node.left));
            if(node.right != null) q.add(new Pair(row+1, col+1, node.right));
        }


        List<List<Integer>> list = new ArrayList<>();

        for(int i = minL; i <= maxL; i++) {
            List<Pair> values = map.get(i);
            values.sort((a,b) -> {
                if(a.row == b.row) {
                    return a.node.val - b.node.val;
                } else { 
                    return a.row-b.row;
                }
            });

            List<Integer> temp = new ArrayList<>();
            for(Pair p : values) {
                temp.add(p.node.val);
            }
            list.add(temp);
        }
        return list;
        
    }
}