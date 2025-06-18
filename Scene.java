package game;

public class Scene {
    private final String description;
    private final String[] options;
    private final Runnable[] actions;

    public Scene(String description, String[] options, Runnable[] actions) {
        this.description = description;
        this.options = options;
        this.actions = actions;
    }

    public void play() {
        System.out.println(description);
        for (int i = 0; i < options.length; i++) {
            System.out.println((char)('A' + i) + ". " + options[i]);
        }
    }

    public void executeChoice(char choice) {
        int index = choice - 'A';
        if (index >= 0 && index < actions.length) {
            actions[index].run();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }
}
