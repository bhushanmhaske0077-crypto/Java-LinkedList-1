import java.util.LinkedList;

public class Linkedlist3 
{
    

    public static void main(String[] args) 
    {
        
        LinkedList<String> list = new LinkedList<>();

        list.add("Ramesh");
        list.add("Tanuja");
        list.add("Pooja");
        list.add("Shubham");
        //update linklist
        list.set(2, "Komal");

        System.out.println(list);
        
    }
}
