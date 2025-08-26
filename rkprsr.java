import java.util.*;
public class rkprsr {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Random rand=new Random();
        char p='y';
        System.out.println("======Welcome to Rock, Paper and Scissors Game======");
        do{
            System.out.println("1. Rock\n2. Paper\n3. Scissors\n");
            System.out.println("Enter your choice: ");
            int ch=sc.nextInt();
            if(ch<1 || ch>3){
                System.out.println("Invalid choice, select again");
                continue;
            }
            int cchoice=rand.nextInt(3);
            String compchoice="";
            if(cchoice==0){
                compchoice="Rock";
            }
            else if(cchoice==1){
                compchoice="Paper";
            }
            else{
                compchoice="Scissors";
            }
            System.out.println("Computer chose: "+compchoice);
            if((ch==1 && cchoice==2)||(ch==2 && cchoice==0)||(ch==3 && cchoice==1)){
                System.out.println("You Won!!!");
            }
            else if((ch==1 && cchoice==0)||(ch==2 && cchoice==1)||(ch==3 && cchoice==2)){
                System.out.println("Its a Draw!!!");
            }
            else{
                System.out.println("Computer Wins, You lose!!!\n");
            }
            System.out.println("Wanna Play Again? (y/n): ");
            p=sc.next().charAt(0);
            if (p == 'n' || p == 'N') {
                System.out.println("Thanks for playing!");
                break; 
            } 
            else if (p != 'y' && p != 'Y') {
                System.out.println("Invalid Choice! Exiting Program.");
                break;
            }
        }while(p=='y'|| p=='Y');
        sc.close();
    }
}
