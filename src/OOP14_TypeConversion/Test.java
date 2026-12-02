package OOP14_TypeConversion;
public class Test
{
    static void main()
    {
        MethodOverload obj = new MethodOverload();
        obj.add();
        obj.add(5, 10);//any types automatically converts if preferred type not present , but double can't convert to other types
        obj.add(6.5, 1.5);
        obj.add(5, 10, 20);


    }
}
