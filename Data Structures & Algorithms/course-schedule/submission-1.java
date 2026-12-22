class Solution {
    private Map<Integer,List<Integer>> mp = new HashMap<>();
    private Set<Integer> visiting = new HashSet<>();
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        for(int i = 0; i < numCourses; i++){
            mp.put(i, new ArrayList<>());
        }
        for(int[] prereq : prerequisites){
            mp.get(prereq[0]).add(prereq[1]);
        }
        for(int c = 0; c<numCourses; c++){
            if(!dfs(c)){
                return false;
            }
        }
        return true;
    }
    private boolean dfs(int i){
        if(visiting.contains(i)){
            return false;
        }
        if(mp.get(i).isEmpty()){
            return true;
        }
        visiting.add(i);
        for(int pre : mp.get(i)){
            if(!dfs(pre)){
                return false;
            }
        }
        visiting.remove(i);
        mp.put(i, new ArrayList<>());
        return true;
    }
}
