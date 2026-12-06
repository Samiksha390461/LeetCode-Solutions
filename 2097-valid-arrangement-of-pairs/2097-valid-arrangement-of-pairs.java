class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Queue<Integer>> map = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            map.putIfAbsent(p[0], new LinkedList<>());
            map.get(p[0]).add(p[1]);

            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        List<Integer> list = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        st.push(start);

        while (!st.isEmpty()) {
            int node = st.peek();

            if (map.containsKey(node) && !map.get(node).isEmpty()) {
                st.push(map.get(node).poll());
            } else {
                list.add(st.pop());
            }
        }

        Collections.reverse(list);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = list.get(i);
            ans[i][1] = list.get(i + 1);
        }

        return ans;
        
    }
}