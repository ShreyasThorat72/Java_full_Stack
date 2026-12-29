    import java.util.ArrayList;
import java.util.Arrays;
class Remove_ele
{
    public static void main(String[] args) {
    

ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 10,40));

    list.remove(Integer.valueOf(10));
    System.out.println(list);
    }
}