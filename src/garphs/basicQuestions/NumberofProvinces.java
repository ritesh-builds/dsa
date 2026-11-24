package garphs.basicQuestions;

import java.util.LinkedList;
import java.util.Queue;

public class NumberofProvinces {
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        boolean[] visited = new boolean[isConnected.length];
        for (int i = 0; i < visited.length; i++) {
            if(!visited[i]) {
                bfs(isConnected, visited , i);
                count++;
            }
        }
        return count;
    }

    public void bfs(int[][] isConnected, boolean[] visited, int i){
        visited[i] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while (q.size()>0) {
            int front = q.remove();
            for (int j = 0; j < isConnected.length; j++) {
                if(isConnected[front][j] == 1 && visited[j] == false){
                    q.add(j);
                    visited[j] = true;
                }
            }
        }
    }
}

/*
    There are n cities. Some of them are connected, while some are not. If city a is connected directly 
    with city b, and city b is connected directly with city c, then city a is connected indirectly with city c.

    A province is a group of directly or indirectly connected cities and no other cities outside of the group.

    You are given an n x n matrix isConnected where isConnected[i][j] = 1 if the ith city and the jth city 
    are directly connected, and isConnected[i][j] = 0 otherwise.
*/