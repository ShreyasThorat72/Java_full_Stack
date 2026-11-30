//2)	Write a program to print the area of a rectangle by creating a class named 'Area' having two methods.
 //First method named as 'setDim' takes length and breadth of rectangle as parameters
 // and the second method named as 'getArea' returns the area of the rectangle.
 //Length and breadth of rectangle are entered through keyboard


 class Area
 {
    
        int lenght;
        int breadth;
     double setDim(int length,int breadth)

     {
        
        

      double area_1 =(length*breadth);
     Area g= new Area();
     g.getArea(area_1);
     return area_1;
    }
     double getArea(double k)
     {

      return k;

     }
 }
 class Main
 {
    public static void main(String[] args) {
        
        int length=7;
        int breadth=8;

        Area d =new Area();
        double k=d.setDim(length, breadth);
        System.out.println("Area of the rectangle is :"+k);
    }
 }