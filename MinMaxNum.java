import java.util.Scanner;

public class MinMaxNum{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tulis bilangan bulat pertama: ");
        int bilanganPertama = scanner.nextInt();
        System.out.print("Tulis bilangan bulat kedua: ");
        int bilanganKedua = scanner.nextInt();
        System.out.print("Tulis bilangan bulat ketiga: ");
        int bilanganKetiga = scanner.nextInt();
        System.out.print("Tulis bilangan bulat keempat: ");
        int bilanganKeempat = scanner.nextInt();

        if(bilanganPertama>bilanganKedua&&bilanganPertama>bilanganKetiga&&bilanganPertama>bilanganKeempat){
        System.out.println("Bilangan terbesar adalah " + bilanganPertama);
            if(bilanganKedua<bilanganKetiga&&bilanganKedua<bilanganKeempat){
            System.out.println("Bilangan terkecil adalah " + bilanganKedua);
            }
            else if(bilanganKetiga<bilanganKeempat){
            System.out.println("Bilangan terkecil adalah "+ bilanganKetiga);
            }
            else{
            System.out.println("Bilangan terkecil adalah "+ bilanganKeempat);
            }
        }
        else if (bilanganKedua>bilanganKetiga&&bilanganKedua>bilanganKeempat){
        System.out.println("Bilangan terbesar adalah " + bilanganKedua);
            if(bilanganPertama<bilanganKetiga&& bilanganPertama<bilanganKeempat){
            System.out.println("Bilangan terkecil adalah "+ bilanganPertama);
            }
            else if(bilanganKetiga<bilanganKeempat){
            System.out.println("Bilangan terkecil adalah "+ bilanganKetiga);
            }
            else{
            System.out.println("Bilangan terkecil adalah "+ bilanganKeempat);
            }
        }
        else if(bilanganKetiga>bilanganKeempat){
        System.out.println("Bilangan terbesar adalah " + bilanganKetiga);
            if(bilanganPertama<bilanganKedua&&bilanganPertama<bilanganKeempat){
            System.out.println("Bilangan terkecil adalah "+ bilanganPertama);
            }
            else if(bilanganKedua<bilanganKeempat){
            System.out.println("Bilangan terkecil adalah " + bilanganKedua);
            }
            else{
            System.out.println("Bilangan terkecil adalah "+ bilanganKeempat);
            }
        }
        else{
        System.out.println("Bilangan terbesar adalah "+ bilanganKeempat);
            if(bilanganPertama<bilanganKedua&&bilanganPertama<bilanganKetiga){
            System.out.println("Bilangan terkecil adalah "+ bilanganPertama);
            }
            else if(bilanganKedua<bilanganKetiga){
            System.out.println("Bilangan terkecil adalah "+ bilanganKedua);
            }
            else{
            System.out.println("Bilangan terkecil adalah "+ bilanganKetiga);
            }
        }    
    }
}