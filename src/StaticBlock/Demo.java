package StaticBlock;

public class Demo
{
    static int id;
    static String name;

    static
    {
        id = 101;
        name = "Tanvir";
    }

    static void display()
    {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
    }
    /*static void main()
    {
        Demo.display();
    }*/
    //for using a single program
}
