class Count_digits
{
    public static void main(String[] args) {
        
        Long n=876988787878l;
        int digits=0;

        do{
            digits++;
            n=n/10;
        }while(n!=0);

        System.out.println(digits);




    }
}