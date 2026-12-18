class Stored_by_value
{
    public static void main(String[] args) {
        
        int a=10;
        int b=a;  //copies actual value
        b=25;

        System.out.println(a);
        System.out.println(b);
    }
}