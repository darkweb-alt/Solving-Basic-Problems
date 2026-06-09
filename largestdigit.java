public class largestdigit{
    public static void main(String[] args) {
        int n=1876;
        int count=String.valueOf(n).length();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<count;i++){
            if(n%10>max){
                max=n%10;
            }
            n/=10;
        }
        System.out.println("The maximum digit is " + max);
    }
}
