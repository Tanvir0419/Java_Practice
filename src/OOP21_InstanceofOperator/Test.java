package OOP21_InstanceofOperator;
public class Test
{
    static void main()
    {
        Animal a = new Animal();
        Person p = new Person();
        Teacher t = new Teacher();
        System.out.println(t instanceof Person);
        System.out.println(p instanceof Animal);
        System.out.println(t instanceof Animal);
        System.out.println(a instanceof Animal);
        System.out.println(p instanceof Teacher);
    }
}
