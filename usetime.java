public class usetime{
    static boolean isPalindrome(int h, int m){
      int h1=h/10;
       int h2=h%10;
       int m1=m/10;
       int m2=m%10;
       return h1==m2 && h2==m1;
    }
    static int Palindrome(int h, int m){
        int min=0;
        while(!isPalindrome(h, m)){
            m++;
            if(m==60){
                m=0;
                h=(h+1)%24;
            }
            min++;
        }
    return min;
    }
    public static void main(String[] args) {
        String a="06:39";
        int h=Integer.parseInt(a.substring(0,2 ));
    //     System.out.println(h);
        int m=Integer.parseInt(a.substring(3,5));
        System.out.println(Palindrome(h, m));
    //     System.out.println(m);
    //    int min=0;
    //    int h1=h/10;
    //    int h2=h%10;
    //    int m1=m/10;
    //    int m2=m%10;
    //    while(h1!=m2 && h2!=m1){
    //    }



    }
}