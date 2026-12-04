//circular queue using array
// approach :
// 1. one array location is always left empty ---- sacrifice
// bcoz : to avoid ambiguti of empty or full
// 2. front points to the loc bfr the first element (front == 0)
// 3. rear points to the last inserted element
// empty cond : front == rear
// full cond : (rear + 1) % size == front
// bcoz one location is always empty, an array of size N can store only N - 1 elements
// TimeCoplexity O(1) --> DeQ enQ
// space complexity O(n)

package CircularQueue;

public class CircularQueue
{
    
}
