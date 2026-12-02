package OOP09_StaticVariable;

public class Student
{
    //Use static to make program remember last count value after every function call
    static int count = 0;

    Student()
    {
        count++;
    }

    void totalStudent()
    {
        System.out.println("Total Student: " + count);
    }

}
