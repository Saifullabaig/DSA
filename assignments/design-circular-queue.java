/**
 * Problem: Design Circular Queue (https://leetcode.com/problems/design-circular-queue/)
 * Approach: Ring buffer with front f and rear r indices, both -1 when empty. enQueue advances r
 *           modulo n; deQueue advances f, or resets both to -1 when removing the last element. The
 *           queue is full when the next slot after r is f.
 * Time: O(1) per operation  Space: O(k)
 */
class MyCircularQueue {
    int[] a;
    int f,r,n;
    public MyCircularQueue(int k) {
        a=new int[k];
        f=-1;
        r=-1;
        n=k;
    }
    
    public boolean enQueue(int value) {
        if(isFull())return false;
        r=(r+1)%n;
        a[r]=value;
        if(f==-1)f=0;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty())return false;
        if(f==r)f=r=-1;
        else f=(f+1)%n;
        return true;
    }
    
    public int Front() {
        return isEmpty()?-1:a[f];
    }
    
    public int Rear() {
        return isEmpty()?-1:a[r];
    }
    
    public boolean isEmpty() {
        return f==-1?true:false;
    }
    
    public boolean isFull() {
        return ((r+1)%n==f)?true:false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */
 //https://leetcode.com/problems/design-circular-queue/