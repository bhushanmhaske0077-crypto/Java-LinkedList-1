import java.util.LinkedList;

public class Linkedlist5 
{
    
    public static void main(String[] args) 
    {
        
        LinkedList<Integer> list = new LinkedList<>();

        list.add(54);
        list.add(33);
        list.add(93);
        list.add(32);
        
        System.out.println(list.isEmpty());
        //Remove first element
        list.remove();
         System.out.println(list);

        //Removing by index no
        list.remove(1);
         System.out.println(list);

    }
}
