package garphs.dfs;

import java.util.List;

public class KeysAndRooms {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        visited[0] = true;
        dfs(rooms, visited, 0);

        for (boolean ele : visited) {
            if(ele == false) return false;
        }

        return true;
    }

    private void dfs(List<List<Integer>> rooms, boolean[] visited, int start) {
        visited[start] = true;
        List<Integer> list = rooms.get(start);
        for (int ele : list) {
            if(visited[ele] == false) dfs(rooms, visited, ele);
        }
    }
}
