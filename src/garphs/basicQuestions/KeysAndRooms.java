package garphs.basicQuestions;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class KeysAndRooms {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        visited[0] = true;
        bfs(rooms, visited, 0);

        for (boolean ele : visited) {
            if(ele == false) return false;
        }

        return true;
    }

    private void bfs(List<List<Integer>> rooms, boolean[] visited, int start) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        while (q.size() > 0) {
            int front = q.remove();
            for (int ele : rooms.get(front)) {
                if(visited[ele] == false){
                    visited[ele] = true;
                    q.add(ele);
                }
            }
        }
    }
}
