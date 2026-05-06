// create a main method that test ternary heap with at mock heap 
public class main { 

    public static void main (String args[]){
        Ternary_heap  heap  = new Ternary_heap(10);

        String[] mock_heap = {  "1 ", "2 ", "3", "4", "5", "6", "7", "8", "9", "10" };

        heap.print(mock_heap ) ;
    }
}