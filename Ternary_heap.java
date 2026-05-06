
public class Ternary_heap {
    private int[] heap;
    private int size;

    public Ternary_heap(int capacity) {
        heap = new int[size];

        size = 0;
    }
    public void print(String heap[]){
        for (int i = 0 ; i< heap.length; i++){
            if (  heap[i] !=  null ){

                System.out.print ("Node " +  heap[ i ] +  " - > ");
                
                if ( i* 3 + 1  <  heap.length  && heap [ i*3+ 1 ]  !=  null ) {
                    System.out.print (heap[ i*3+1] + ", ") ;
                } else {
                    System.out.print("null, ") ;
                }
                if ( i*3+3 < heap.length && heap[i*3+3] != null){
                    System.out.print(heap[i*3+3]) ;
                } else {
                    System.out.print("null") ;
                }
                System.out.println();
            }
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


   