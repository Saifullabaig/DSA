/**
 * Problem: Find Median from Data Stream
 *          (https://leetcode.com/problems/find-median-from-data-stream/)
 * Approach: Two heaps: small is a max-heap for the lower half and large a min-heap for the upper
 *           half. Each new number passes through the opposite heap first (so the halves stay
 *           ordered) and the even flag alternates which heap grows, keeping small equal in size or
 *           one larger. The median is small's top, or the average of both tops when the count is
 *           even.
 * Time: O(log n) addNum, O(1) findMedian  Space: O(n)
 */
class MedianFinder {

    private PriorityQueue<Integer> small = new PriorityQueue<>(Collections.reverseOrder());
    private PriorityQueue<Integer> large = new PriorityQueue<>();
    private boolean even = true;
    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        if(even){
            // Route through large so small receives the smallest of the upper half
            large.offer(num);
            small.offer(large.poll());
        }else{
            small.offer(num);
            large.offer(small.poll());
        }
        even = !even;
    }
    
    public double findMedian() {
        if(even){
            return (small.peek() + large.peek())/2.0;
        }
        else{
            return small.peek();
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */

 //https://leetcode.com/problems/find-median-from-data-stream/