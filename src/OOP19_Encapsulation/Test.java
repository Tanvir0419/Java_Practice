package OOP19_Encapsulation;
public class Test
{
    static void main()
    {
        Person p1 = new Person();
        p1.setName("Tanvir");
        System.out.println(p1.getName());
        p1.setAge(22);
        System.out.println(p1.getAge());
    }
}
