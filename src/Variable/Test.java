package Variable;

public class Test
{
    static void main()
    {
        Teacher teacher1 = new Teacher();
        teacher1.name = "Md. Tanvir Hossain";
        teacher1.gender = "Male";
        teacher1.number = 1977817102;
        System.out.println("Name: " + teacher1.name);
        System.out.println("Gender: " + teacher1.gender);
        System.out.println("Number: " + teacher1.number);

        Teacher teacher2 = new Teacher();
        teacher2.name = "Tanvir Hossain";
        teacher2.gender = "Ma";
        teacher2.number = 977817102;
        System.out.println("Name: " + teacher2.name);
        System.out.println("Name: " + teacher2.gender);
        System.out.println("Name: " + teacher2.number);
    }
}
