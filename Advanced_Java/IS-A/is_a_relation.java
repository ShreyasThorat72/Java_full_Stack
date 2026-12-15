

class bird
{
    void breeath()
    {
        System.out.println("breathing");
    }
}
class sparrow extends bird
{
    void chirp()
    {
        System.out.println("chirping");
    }
}

class is_a_relation
{
    public static void main(String[] args) {
        sparrow s=new sparrow();
        s.chirp();
        s.breeath();
    }
}