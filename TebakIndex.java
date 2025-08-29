import java.util.Scanner;
import java.util.Random;

public class TebakIndex{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = scanner.nextLine();
        int randomIndex1= random.nextInt(kalimat.length()-1);
        int randomIndex2 = random.nextInt(randomIndex1,kalimat.length());

        String correctAnswer = kalimat.substring(randomIndex1,randomIndex2);
        System.out.println("Apa substring dari indeks"+ randomIndex1+ "hingga" + randomIndex2+"?");
        String jawabanIndex = scanner.nextLine();

        if(jawabanIndex.equals(correctAnswer)){
            System.out.println("Benar! Keren, kamu jago String!");
        }
        else{
            System.out.println("Kurang tepat. Jawaban yang benar adalah "+ correctAnswer);
        }
    }
}