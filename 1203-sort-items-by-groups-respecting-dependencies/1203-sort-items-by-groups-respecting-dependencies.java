
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign a unique group to every ungrouped item
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // Store items belonging to each group
        List<Integer>[] groupItems = new ArrayList[totalGroups];

        for (int i = 0; i < totalGroups; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Step 2: Create two graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[totalGroups];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        // Step 3: Build graphs using dependencies
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: add item dependency
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: add group dependency
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort of groups
        List<Integer> sortedGroups =
                topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        // Step 5: Topological sort items inside each group
        List<Integer> answer = new ArrayList<>();

        for (int g : sortedGroups) {

            Queue<Integer> queue = new LinkedList<>();

            for (int item : groupItems[g]) {
                if (itemIndegree[item] == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {

                int current = queue.poll();

                answer.add(current);
                count++;

                for (int next : itemGraph[current]) {

                    itemIndegree[next]--;

                    if (itemIndegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }

            // Cycle detected inside this group
            if (count != groupItems[g].size()) {
                return new int[0];
            }
        }

        // Step 6: Return final ordering
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = answer.get(i);
        }

        return result;
    }

    // Kahn's Algorithm: Topological Sort
    private List<Integer> topoSort(
            List<Integer>[] graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int current = queue.poll();
            result.add(current);

            for (int next : graph[current]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
