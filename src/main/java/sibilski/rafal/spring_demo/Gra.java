package sibilski.rafal.spring_demo;

import java.util.List;

public class Gra {

    private Pokoj pokoj;


    public Gra(Pokoj pokoj){
        this.pokoj = pokoj;
    }

    public List<Przedmiot> dajPrzedmioty() {
        return pokoj.getPrzedmioty();
    }

}
