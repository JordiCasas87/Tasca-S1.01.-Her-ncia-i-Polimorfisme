package main;

import model.*;

public class App {

    public static void main(String[] args) {



        Wind.prepare();
        Chordophone.prepare();
        Percusion.prepare();
        System.out.println();


        Wind newWind = new Wind("Trompet", 100);
        Chordophone newChordophone = new Chordophone("Violin", 400);
        Percusion newPercusion = new Percusion("xilophone", 300);

        newWind.play();
        newChordophone.play();
        newPercusion.play();

    }
}
