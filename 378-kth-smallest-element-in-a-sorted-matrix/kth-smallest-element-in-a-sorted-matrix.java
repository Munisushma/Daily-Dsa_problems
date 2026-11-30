class Solution {
    public int kthSmallest(int[][] matrix, int k) {
      PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(b,a));
      for(int[] m:matrix){
        for(int num:m){
        pq.add(num);
        }
      }  
      while(pq.size()>k){
        pq.poll();
      }
      return pq.peek();
    }
}