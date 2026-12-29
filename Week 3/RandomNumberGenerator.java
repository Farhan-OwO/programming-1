public class RandomNumberGenerator {

    public static void main(String[] args){
        int[] randomNumber = new int[20];
        int a=12,m=1000,c=27;
        randomNumber[0] = 34;

        System.out.println(randomNumber[0]);
        
        for(int i=1; i<20; i++){
            randomNumber[i] = (a*randomNumber[i-1]+c)%m;
            System.out.println(randomNumber[i]);
        }
    
    }
    
}