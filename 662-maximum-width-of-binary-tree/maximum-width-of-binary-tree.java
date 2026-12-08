import java.math.BigInteger;
import java.util.*;

class Pair {
    TreeNode node;
    BigInteger index;

    Pair(TreeNode node, BigInteger index) {
        this.node = node;
        this.index = index;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {

        if (root == null) return 0;

        Queue<Pair> q = new LinkedList<>();

        q.offer(new Pair(root, BigInteger.ZERO));

        BigInteger ans = BigInteger.ZERO;

        while (!q.isEmpty()) {

            int size = q.size();

            BigInteger first = q.peek().index;
            BigInteger last = BigInteger.ZERO;

            for (int i = 0; i < size; i++) {

                Pair p = q.poll();

                TreeNode node = p.node;
                BigInteger idx = p.index;

                if (i == 0) {
                    first = idx;
                }

                last = idx;

                if (node.left != null) {
                    q.offer(new Pair(
                        node.left,
                        idx.multiply(BigInteger.TWO).add(BigInteger.ONE)
                    ));
                }

                if (node.right != null) {
                    q.offer(new Pair(
                        node.right,
                        idx.multiply(BigInteger.TWO).add(BigInteger.TWO)
                    ));
                }
            }

            BigInteger width = last.subtract(first).add(BigInteger.ONE);

            ans = ans.max(width);
        }

        return ans.intValue();
    }
}