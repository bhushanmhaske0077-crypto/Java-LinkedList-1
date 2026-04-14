import java.util.LinkedList;

public class Linkedlist4 
{
    
    public static void main(String[] args) 
    {
        LinkedList<Integer> list = new LinkedList<>();

        list.add(98);
        list.add(39);
        list.add(14);
        list.add(54);
        list.add(32);

        System.out.println(list);
         LinkedList<Integer> list1 = new LinkedList<>();
         //one list copy to unather linkedlist
         list1.addAll(list);
         //sorting linklist
         list1.sort(null);
         System.out.println(list1);
    }
}
