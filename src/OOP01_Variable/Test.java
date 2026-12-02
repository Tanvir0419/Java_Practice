package OOP01_Variable;

public class Test
{
    static void main()
    {
        //object declare and create
        Teacher teacher1 = new Teacher();
        //define values to variables
        teacher1.name = "Md. Tanvir Hossain";
        teacher1.gender = "Male";
        teacher1.number = 1977817102;
        //print
        System.out.println("Name: " + teacher1.name);
        System.out.println("Gender: " + teacher1.gender);
        System.out.println("Number: " + teacher1.number);
    }
}
