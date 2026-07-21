package Graph;
import java.util.*;
class LC_841 {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean[] visited=new boolean[n];
        Queue<Integer> queue= new LinkedList<>();   

        queue.offer(0);
        visited[0]=true;

        while(!queue.isEmpty()){
            int room = queue.poll();  //room 0
            for(int key:rooms.get(room))
            {
                if(!visited[key]){
                    visited[key]=true;
                    queue.offer(key);
                }
            }
        }
        for(boolean v: visited){
            if(!v){
                return false;
            }
        }
        return true;
    }
}