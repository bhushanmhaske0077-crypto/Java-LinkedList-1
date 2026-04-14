import java.util.LinkedList;

public class Linkedlist2 
{
    public static void main(String[] args) 
    {
        LinkedList<String> list = new LinkedList<>();

        list.add("Rahul");
        list.add("Tushar");
        list.add("Pawan");
        list.add("Shivam");
        list.add("Akash");

        //sorting linklist
        list.sort(null);
        System.out.println(list);
    }
}
