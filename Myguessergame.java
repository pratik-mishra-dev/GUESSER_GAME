import java.util.*;
class Guesser{
    int GuesserNum;
    public int GuesserNumb(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Guesser Kindly Guess The Number: ");
        GuesserNum=sc.nextInt();
        return GuesserNum;
    }
}
class Player{
    int PlayerNum;
    public int PlayerNumb(){
        Scanner sc=new Scanner(System.in);
        PlayerNum=sc.nextInt();
        return PlayerNum;
    }
}
class Umpire{
    int Guessernum;
    int Playernum1;
    int Playernum2;
    int Playernum3;
    public void CollectNumFromGuesser(){
        Guesser gu=new Guesser();
        Guessernum=gu.GuesserNumb();
    }
    public void CollectNumFromPlayers(){
        System.out.print("Player 1 Kindly Enter a Number: ");
        Player p1=new Player();
        Playernum1=p1.PlayerNumb();

        System.out.print("Player 2 Kindly Guess The Number: ");
        Player p2=new Player();
        Playernum2=p2.PlayerNumb();

        System.out.print("Player 3 Kindly Guess The Number: ");
        Player p3=new Player();
        Playernum3=p3.PlayerNumb();

    }
    public void compare(){
        if(Guessernum==Playernum1){
            if(Guessernum==Playernum2 && Guessernum==Playernum3){
                System.out.println("All player won the Game");
            }
            else if(Guessernum==Playernum2)
                System.out.println("Player 1 and PLayer 2 won the game");
            else if(Guessernum==Playernum3)
                System.out.println("Player 1 and PLayer 3 won the game");
            else System.out.println("PLayer 1 will won");
        }
       else if(Guessernum==Playernum2){
            if(Guessernum==Playernum3)
                System.out.println("Player 2 and 3 won the Game");
            else System.out.println("PLayer 2 will won");
        }
       else if(Guessernum==Playernum3)
            System.out.println("Player 3 won the match");
       else System.out.println("All the player lost the Game");
    }
}

public class Myguessergame {
    public static void main(String[] args) {
     System.out.println("-----------GAME STARTED------------");
    Umpire um=new Umpire();
    um.CollectNumFromGuesser();
    um.CollectNumFromPlayers();
    um.compare();
        System.out.println("-----------GAME OVER--------------");
    }
}
