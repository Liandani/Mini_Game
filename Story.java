package game;

import java.util.Scanner;

public class Story {
    private final Character player;
    private Scanner scanner;

    public Story(Character player) {
        this.player = player;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Kamu adalah rekrutan baru di Night's Watch, di atas The Wall.");
        System.out.println("Malam pertama bertugas, kamu mendengar suara mencurigakan dari luar dinding.");
        Scene scene1 = new Scene(
            "Apa yang akan kamu lakukan?",
            new String[]{"Laporkan suara", "Menyelidiki sendiri", "Mengabaikan"},
            new Runnable[]{
                this::reportSound,
                this::investigateAlone,
                this::ignoreSound,
            }
        );
        playScene(scene1);
    }

    private void playScene(Scene scene) {
        scene.play();
        System.out.print("\nPilihan kamu (A/B/C atau INFO): ");
        String input = scanner.nextLine().trim().toUpperCase();
        if (input.equals("INFO")) {
            showInfo();
            playScene(scene); // ulangi scene
        } else if (input.length() == 1) {
            scene.executeChoice(input.charAt(0));
        } else {
            System.out.println("Input tidak dikenali!");
            playScene(scene);
        }
    }

    private void showInfo() {
        System.out.println("Nama: " + player.getName());
        System.out.println("XP: " + player.getXp());
        System.out.println("Health: " + player.getHealth());
        System.out.println("Status: " + (player.isAlive() ? "Hidup" : "Mati"));
    }

    private void reportSound() {
        System.out.println("Kamu melaporkan suara tersebut dan dikirim bersama dua ranger lain untuk menyelidiki.");
        player.addXp(10);
        Scene scene = new Scene(
            "Kamu dan ranger lainnya menyusuri jalan menuju suara.",
            new String[]{"Menyusuri hutan", "Masuk reruntuhan", "Berjaga di luar"},
            new Runnable[]{
                this::exploreForest,
                this::enterRuins,
                this::standGuard,
            }
        );
        playScene(scene);
    }

    private void investigateAlone() {
        System.out.println("Kamu memilih untuk menyelidiki sendiri, berisiko menghadapi bahaya.");
        player.addXp(5);
        Scene scene = new Scene(
            "Kamu berjalan sendirian di hutan gelap.",
            new String[]{"Menyusuri hutan", "Masuk reruntuhan", "Kembali ke camp"},
            new Runnable[]{
                this::exploreForest,
                this::enterRuins,
                this::returnToCamp,
            }
        );
        playScene(scene);
    }

    private void ignoreSound() {
        System.out.println("Kamu mengabaikan suara tersebut dan kembali tidur.");
        System.out.println("Tiba-tiba, kamu diserang oleh White Walker dan mati.");
        player.setAlive(false);
        end();
    }

    private void exploreForest() {
        System.out.println("Kamu menyusuri hutan dan menemukan jejak yang mencurigakan.");
        player.addXp(10);
        Scene scene = new Scene(
            "Apa yang akan kamu lakukan?",
            new String[]{"Ikuti jejak", "Kembali", "Periksa sekitar"},
            new Runnable[]{
                this::followTracks,
                this::returnToCamp,
                this::checkSurroundings,
            }
        );
        playScene(scene);
    }

    private void enterRuins() {
        System.out.println("Kamu memasuki reruntuhan dan menemukan beberapa artefak kuno.");
        player.addXp(20);
        Scene scene = new Scene(
            "Apa yang akan kamu lakukan?",
            new String[]{"Ambil artefak", "Periksa lebih lanjut", "Kembali"},
            new Runnable[]{
                this::takeArtifact,
                this::investigateFurther,
                this::returnToCamp,
            }
        );
        playScene(scene);
    }

    private void standGuard() {
        System.out.println(" Kamu berjaga di luar dan melihat sesuatu bergerak di kegelapan.");
        Scene scene = new Scene(
            "Apa yang akan kamu lakukan?",
            new String[]{"Periksa", "Panggil ranger lain", "Tunggu"},
            new Runnable[]{
                this::checkDarkness,
                this::callRangers,
                this::waitForAction,
            }
        );
        playScene(scene);
    }

    private void followTracks() {
        System.out.println("Kamu mengikuti jejak dan menemukan sebuah gua.");
        player.addXp(15);
        Scene scene = new Scene(
            "Kamu berdiri di depan gua yang gelap.",
            new String[]{"Masuk", "Periksa sekitar", "Kembali"},
            new Runnable[]{
                this::enterCave,
                this::checkAround,
                this::returnToCamp,
            }
        );
        playScene(scene);
    }

    private void takeArtifact() {
        System.out.println("Kamu mengambil artefak dan merasakan kekuatan misterius.");
        player.addXp(30);
        player.setAlive(true); // Player survives with full health
        player.setHealth(100); // Reset health to 100
        end();
    }

    private void investigateFurther() {
        System.out.println("Saat kamu menyelidiki lebih lanjut, kamu terjebak dalam jebakan.");
        player.setAlive(false);
        end();
    }

    private void checkSurroundings() {
        System.out.println("Kamu memeriksa sekitar dan menemukan Dragonglass.");
        player.addXp(20);
        end();
    }

    private void enterCave() {
        System.out.println("Di dalam gua, kamu diserang oleh wight!");
        player.takeDamage(50); // Apply damage
        if (!player.isAlive()) {
            System.out.println("Kamu tidak selamat dan mati terbunuh.");
            end();
        } else {
            System.out.println("Kamu berhasil melawan wight, tetapi terluka.");
            end();
        }
    }

    private void checkDarkness() {
        System.out.println("Kamu mendekati kegelapan dan tiba-tiba diserang oleh White Walker.");
        player.takeDamage(100); // Apply damage
        if (!player.isAlive()) {
            System.out.println("Kamu tidak selamat dan mati.");
            end();
        } else {
            System.out.println("Kamu berhasil melarikan diri, tetapi terluka parah.");
            end();
        }
    }

    private void callRangers() {
        System.out.println("Kamu memanggil ranger lain dan bersama-sama kalian berhasil mengusir makhluk itu.");
        player.addXp(25);
        end();
    }

    private void waitForAction() {
        System.out.println("Kamu menunggu terlalu lama dan diserang oleh makhluk malam.");
        player.setAlive(false);
        end();
    }

    private void returnToCamp() {
        System.out.println("Kamu kembali ke camp dengan selamat.");
        player.setAlive(true); // Player survives with full health
        player.setHealth(100); // Reset health to 100
        end();
    }

    private void checkAround() {
        System.out.println("Kamu memeriksa sekitar dan menemukan beberapa jejak yang mencurigakan.");
        player.addXp(10);
        end();
    }

    private void end() {
        System.out.println("\nPetualangan selesai!");
        System.out.println("Nama: " + player.getName());
        System.out.println("Total XP kamu: " + player.getXp());
        System.out.println("Health akhir: " + player.getHealth());
        System.out.println("Status akhir: " + (player.isAlive() ? "Hidup" : "Mati"));
    }
}