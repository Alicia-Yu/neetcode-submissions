class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] pointAt = new int[numCourses];
        List<List<Integer>> pointOut = new ArrayList<>();
        for (int i = 0; i < numCourses; i ++) {
            pointOut.add(new ArrayList<>()); 
        }
        for (int[] pre : prerequisites) {
            int source = pre[0];
            int end = pre[1];
            pointAt[end] ++;
            pointOut.get(source).add(end); 
        }

        Queue <Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i ++) {
            if (pointAt[i] == 0) {
                q.add(i); 
            }
        }

        int finish = 0;
        int[] output = new int[numCourses];
        while (!q.isEmpty()) {
            int n = q.poll();
            output[finish] = n;
            finish ++;
            for (int nei : pointOut.get(n)) {
                pointAt[nei] --;
                if (pointAt[nei] == 0) {
                    q.add(nei); 
                }
            }
        }

        if (finish != numCourses) {
            return new int[0]; 
        }

        int[] result = new int[numCourses];
        for (int i = 0; i < numCourses; i ++) {
            result[i] = output[numCourses - 1 - i]; 
        }
        return result; 

        
    }
}
