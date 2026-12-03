class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> items = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groups = topoSort(groupGraph, groupIndegree, m);

        if (items.size() != n || groups.size() != m)
            return new int[0];

        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++)
            groupItems[i] = new ArrayList<>();

        for (int item : items)
            groupItems[group[item]].add(item);

        int[] ans = new int[n];
        int idx = 0;

        for (int g : groups) {
            for (int item : groupItems[g]) {
                ans[idx++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int n) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }

        List<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    q.add(next);
            }
        }

        return ans;
        
    }
}