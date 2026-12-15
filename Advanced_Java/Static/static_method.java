class converter
{
    static int kmtoMiles(int km)
    {
        return km*3;
    }
}

class static_method
{
    public static void main(String[] args) {
        System.out.println(converter.kmtoMiles(25));
    }
}