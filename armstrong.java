public class armstrong{
    public static void main(String[] args) {
        int n=153;
        int temp=n;
        int count=String.valueOf(n).length();
        int sum=0;
        while(temp!=0){
            sum +=Math.pow(temp%10,count);
            temp/=10;


        }
        
if(sum==n){
    System.out.println("WOOWO Armstrong!!!");
}
else{
    System.out.println("Not an Armstrong");
}

    }

}