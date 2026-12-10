class Solution {
    public int minOperations(int[] nums) {

        int n = nums.length;

        Map<Integer, Integer> parent = new HashMap<>();

        for (int i = 0; i < n / 2; i++) {

            int a = nums[i];
            int b = nums[n - 1 - i];

            if (a == b) continue;

            parent.putIfAbsent(a, a);
            parent.putIfAbsent(b, b);

            int pa = find(parent, a);
            int pb = find(parent, b);

            if (pa != pb) {
                parent.put(pa, pb);
            }
        }

        Set<Integer> components = new HashSet<>();

        for (int x : parent.keySet()) {
            components.add(find(parent, x));
        }

        return parent.size() - components.size();
    }

    public int find(Map<Integer, Integer> parent, int x) {

        if (parent.get(x) != x) {
            parent.put(x, find(parent, parent.get(x)));
        }

        return parent.get(x);
    }
}