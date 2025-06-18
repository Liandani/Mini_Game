package game;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String playAgain;

        do {
            System.out.println("\n=== THE NIGHT’S WATCH: THE SHADOW BEYOND THE WALL ===");
            System.out.println("Petualanganmu dimulai di utara... di balik dinding es.");
            System.out.print("Masukkan nama karaktermu: ");
            String name = scanner.nextLine();

            Character player = new Character(name, 100);
            Story story = new Story(player);
            story.start();

            System.out.print("\nIngin bermain lagi? (Y/N): ");
            playAgain = scanner.nextLine().trim().toUpperCase();
        } while (playAgain.equals("Y"));

        System.out.println("\nSemoga malam panjangmu berakhir dengan selamat.");
        System.out.println("=== Terima kasih telah menjaga The Wall. ===");
        scanner.close();
    }
}