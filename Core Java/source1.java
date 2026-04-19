class Date
{
    int day, month, year;

    void setDay(int x)
    {
        day = x;
    }

    void printDate()
    {
        System.out.println("Day = " + day);
    }
}

class Test
{
    public static void main(String[] a)
    {
        Date d1 = new Date();  // object create
        System.out.println(a.length); // correct usage of a (array hai)

        System.out.println(d1); // object reference print hogi

        d1.setDay(31);  // store 31
        d1.setDay(5);   // overwrite → day = 5

        d1.printDate(); // output : Day = 5
    }
}
