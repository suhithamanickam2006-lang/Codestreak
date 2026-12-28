class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        int[] indegree=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            ans.add(new ArrayList<>());
        }
        for(int[] num:prerequisites){
            int u=num[0];
            int v=num[1];
            ans.get(u).add(v);
            indegree[v]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }
        int visited=0;
        while(!q.isEmpty()){
            int node=q.poll();
            visited++;
            
            for(int num:ans.get(node)){
                indegree[num]--;
                if(indegree[num]==0){
                    q.offer(num);
                }
            }
        }
    return visited==numCourses;
    }
}