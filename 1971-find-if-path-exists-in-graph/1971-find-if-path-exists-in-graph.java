class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean[] visited= new boolean[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e: edges){
            int u=e[0];
            int v=e[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visited[source]= true;
        while(!q.isEmpty()){
            int node= q.poll();
            if(node==destination)return true;
            for(int neighbour: adj.get(node)){
            if(!visited[neighbour]){
                visited[neighbour]=true;
                q.add(neighbour);
            }
        }
        }
        return false;
    }
}