package OOP11_StaticBlock;

public class Demo
{
    static int id;
    static String name;

    //static block for initializing variable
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
    //for testing inside a single program
    /*
    static void main()
    {
        Demo.display();
    }
    */
}
