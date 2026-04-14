import java.util.LinkedList;

class Student 
{
    Integer id;
    String name;
    String mob;
    Integer age;

    Student(int id, String name, String mob, int age) 
    {
        this.id = id;
        this.name = name;
        this.mob = mob;
        this.age = age;

    }

}

public class Main 
{

    public static void main(String[] args) 
    {

        LinkedList<Student> list = new LinkedList<>();

        list.add(new Student(1, "bhushan", "95296985", 22));
        list.add(new Student(2, "Vishal", "4324324369", 23));
        list.add(new Student(3, "Kiran", "9763522169", 21));
        list.add(new Student(4, "Pawan", "73646169", 22));
        list.add(new Student(5, "Abhimanu", "9598741269", 21));

        for (Student s : list) 
        {
            System.out.println("ID : " + s.id + " Name : " + s.name + " Mob : " + s.mob + " Age : " + s.age);
        }
    }

}