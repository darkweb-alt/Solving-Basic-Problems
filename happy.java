public class happy{
    public static void main(String[] args) {
        int n=19;
        int sum=0;
        while(n!=1 && n!=4){
            sum=0;
            while(n!=0){
                // sum+=(n%10 *n%10);
                int digit = n % 10;
                sum += digit * digit;
                n=n/10;
            }
            n=sum;
        }
        if(n==1){
            System.out.println("Happppppyyyyyyy");
        }
        else{
            System.out.println("SAD X  NOT HAPPY");
        }
    }
}