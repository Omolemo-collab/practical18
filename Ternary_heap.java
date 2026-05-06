
//build a ternary heap minimizing heap that prints all three children in the format "Node X -> child1, child2, child3" and if the child is null print "null" instead of the value.
public class Ternary_heap {
    private int[] heap;
    private int size;

    public Ternary_heap(int capacity) {
        heap = new int[size];

        size = 0;
    }
    public void print(String heap[]) {
        for (int i = 0; i < heap.length; i++) {
            String node = "Node " + heap[i].trim() + " -> ";
            int leftChildIndex = i * 3 + 1;
            int middleChildIndex = i * 3 + 2;
            int rightChildIndex = i * 3 + 3;

            node +=  ( leftChildIndex  <  heap.length && heap[leftChildIndex] != null) ? heap[leftChildIndex].trim() : "null";
            node  += ", ";
            node  +=  ( middleChildIndex <  heap.length  &&   heap[middleChildIndex]  !=  null) ? heap[middleChildIndex].trim() : "null";
            node += ", ";
            node += (rightChildIndex < heap.length && heap[rightChildIndex] != null) ?  heap[rightChildIndex].trim() : "null";

            System.out.println(node);
        }
    }
     public boolean validate(String heap[]){
        for ( int i  = 0; i  < heap.length ;  i++){
            if (heap[i]  != null){
                int leftChildIndex =  i * 3   + 1 ;

                int middleChildIndex = i * 3 + 2;
                
                int rightChildIndex =  i * 3 +  3 ;

                if ( leftChildIndex  < heap.length  &&  heap[leftChildIndex] !=   null ) {
                    if ( Integer.parseInt(heap[i].trim())  >   Integer.parseInt(heap[leftChildIndex].trim())) {
                        return false;
                    }
                }
                if  (middleChildIndex <  heap.length  && heap[middleChildIndex]  !=  null ) {
                    if ( Integer.parseInt(heap[i].trim()) > Integer.parseInt(heap[middleChildIndex].trim())) {
                        
                        return false;
                    }
                }
                if ( rightChildIndex < heap.length &&  heap[rightChildIndex]   != null) {
                    
                  
                    if ( Integer.parseInt(heap[i].trim( ))  >   Integer.parseInt(heap[rightChildIndex].trim() )) {
                         
                        return false; 
                    }
                }
            }
        }
        return true;
    }
}


   