public class perfect {
    public static void main(String[] args) {
        int n=28;
        int sum=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;
            }

        }
        // System.out.println(sum);
        if(sum==n){
            System.out.println("Perfecttttttt");
        }
        else{
            System.out.println("Not a perfect");
        }
    }
}
