package Method;

public class Test
{
    static void main()
    {
        Teacher teacher1 = new Teacher();
        teacher1.name = "Tanvir Hossain";
        teacher1.gender = "Male";
        teacher1.number = 1977817102;
        teacher1.displayInformation();

        Teacher teacher2 = new Teacher();
        teacher2.name = "Tanvir";
        teacher2.gender = "Ma";
        teacher2.number = 977817102;
        teacher2.displayInformation();
    }
}
