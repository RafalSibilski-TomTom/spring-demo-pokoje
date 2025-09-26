package sibilski.rafal.spring_demo;

import java.util.List;

public class ConsoleController {

    private Gra gra;

    public ConsoleController(Gra gra){
        this.gra= gra;
    }


    public void startGame() {
        System.out.println("Jestes w pokoju");
        List<Przedmiot> przedmioty = gra.dajPrzedmioty();

        System.out.println("Przedmioty lista: ");
        for (Przedmiot przedmiot : przedmioty) {
            System.out.println(przedmiot.getNazwa());
        }


    }

}
