import java.util.*;
public class throwcharacteratlast {
    public static void main(String[] args) {
        char[] arr={'3','a','2','b','1','c','d','e','9'};
        char[] newarr=new char[arr.length];
        int b=0;
        for(int i=0;i<arr.length;i++)
        {

            if(arr[i]>='0' && arr[i]<='9')
            {
                newarr[b]=arr[i];
                b++;
            }
           
        }
        for(int i=0;i<arr.length;i++){
            if(Character.isLetter(arr[i])){
                newarr[b]=arr[i];
                b++;
            }
        }
        System.out.println(Arrays.toString(newarr));

    }
}
