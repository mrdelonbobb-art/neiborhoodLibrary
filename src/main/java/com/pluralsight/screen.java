package com.pluralsight;

public class screen {
}
public static void showBookMenu(){
    String prompt = """
                
                          BOOK MENU
                Choose a type of Book by Number:
            1:The Bible \\n" +
            2:"The Quran \\n" +
            3:"The Little Red Book\\n" +
            4:"Don Quixote\\n" +
            5:"Selected Articles of Chairman Mao \\n" +
            6:"A Tale of Two Cities \\n" +
                            "The Lord of the Rings  \\n" +
                            "Scouting for Boys\\n" +
                            "The Book of Mormon \\n" +
                            "The Little Prince \\n" +
                            "Harry Potter and the Sorcerer's Stone\\n" +
                            "The Truth that Leads to Eternal Life\\n" +
                            "Alice in Wonderland \\n" +
                            "Dream of the Red Chamber \\n" +
                            "The Lion, the Witch and the Wardrobe \\n" +
                            "The Da Vinci Code \\n" +
                            "Think and Grow Rich  \\n" +
                            "Harry Potter and the Chamber of Secrets \\n" +
                            "The Hobbit by  \\n" +
                            "And Then There Were None\s
                A. Mammal
                B. Bird
                C. Lizard
                X. No, thank you; I'm done!
                
                your choice: """;

    boolean done = false;

    do {
        System.out.println(prompt);
        String input = scanner.nextLine().trim();

        switch (input) {
            case "A", "a":
                showMammalsMenu();
                break;
            case "B", "b":
                showBirdsMenu();
                break;
            case "C", "c":
                showLizardsMenu();
                break;
            case "X", "x":
                done = true;
                break;
            default:
                printErrorMessage();
                break;
        }
    } while (!done);

}