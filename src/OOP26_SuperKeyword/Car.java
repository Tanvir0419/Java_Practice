package OOP26_SuperKeyword;
public class Car extends Vehicle
{
    int gear;
    Car(String c, double w, int g)
    {
        super(c, w);//calling super class constructor
        gear = g;
    }
    @Override
    void attribute()
    {
        super.attribute();
        System.out.println("Gear: " + gear);
    }
}
