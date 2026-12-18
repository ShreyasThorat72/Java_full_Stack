class smartphone
{
    static String ram;
    static 
    {
        ram="24gb"; 
    }
}

class static_block
{
    public static void main(String[] args) {
        System.out.println(smartphone.ram);
    }
}