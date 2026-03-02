package org.example;
import java.util.Scanner;

public class Main {
    static void main() {

        Lutador l[] = new Lutador[6];
        l[0] = new Lutador("Pretty Boy",
                "França", 31, 1.75, 68.9, 11, 3, 1);

        l[1] = new Lutador("Putscript",
                "Brasil", 29, 1.68, 57.8, 14, 2, 3);

        l[2] = new Lutador("Matheus", "Venezuela",
                22, 1.90, 83.5, 20, 6, 1);


        l[3] = new Lutador("Stephen Curry",
                "Canada", 33, 1.91, 88.8, 18, 8, 5);

        l[4] = new Lutador("Sonic Ouriço",
                "Estados Unidos", 19, 1.83, 75.6, 5, 0, 0);

        l[5] = new Lutador("SnapShadow",
                "Italia", 24, 1.75, 84.5, 12, 2, 2);

        Luta uec01 = new Luta();



    }
}
