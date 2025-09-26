package sibilski.rafal.spring_demo;


import java.util.ArrayList;
import java.util.List;

// odpowiednik repository, klasa ktora ma przedmioty
public class Pokoj {


    private List<Przedmiot> przedmioty = new ArrayList<>();


    public Pokoj() {


    }

    public void addPrzedmiot(Przedmiot przedmiot) {
        przedmioty.add(przedmiot);
    }


    public List<Przedmiot> getPrzedmioty() {
        return przedmioty;
    }


}
