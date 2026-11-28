package StaticKeyword;

public class Student
{
    static String universityName = "AUST";
    String name;
    int id;

    Student(String n, int i)
    {
        name = n;
        id = i;
    }

    void displayInformation()
    {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("University Name: " + universityName);
    }
}
