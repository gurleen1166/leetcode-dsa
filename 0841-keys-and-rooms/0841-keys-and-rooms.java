class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        visited[0]=true;
        int count=1;
        while(!q.isEmpty()){
            int node = q.poll();
            for(int neighbour : rooms.get(node) ){
                if(!visited[neighbour]){
                    
                    visited[neighbour]=true;
                    count++;
                    q.add(neighbour);
                }
            }
        }
        return count==n;
    }
}