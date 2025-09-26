package sibilski.rafal.spring_demo;

/*
Projekt Escape Room

Zaprojektuj program, w którym użytkownik będzie znajdował się w pokoju. Będą znajdować się w nim przedmioty: drzwi, okno i klucz.
Użytkownik może wykonać wielokrotnie interakcje z jednym z wybranych przedmiotów (użyj narzędzia Scanner).
Gra kończy się gdy uda mu się otworzyć drzwi.

Jeśli użytkownik użyje:
okno: - otworzy się lub zamknie
klucz: - użytkownik zabierze klucz i klucz nie będzie się już pojawiał jako jedna z opcji
drzwi: - otworzą się ale tylko jeśli użytkownik zabrał klucz, jeśli nie, pozostaną zamknięte

Przy każdej próbie użycia obiektu powinien wyświetlić się stosowny komunikat.

 */

public class EscapeRoom {
    public static void main(String[] args) {
        Pokoj pokoj = new Pokoj();
        Okno okno = new Okno("okno");
        Drzwi drzwi = new Drzwi("drzwi");
        Klucz klucz = new Klucz("klucz");
        pokoj.addPrzedmiot(okno);
        pokoj.addPrzedmiot(drzwi);
        pokoj.addPrzedmiot(klucz);

        Pokoj pokojTestowy = new Pokoj();
        pokojTestowy.addPrzedmiot(drzwi);
        pokojTestowy.addPrzedmiot(klucz);
        pokojTestowy.addPrzedmiot(klucz);

        Gra gra = new Gra(pokojTestowy);
        ConsoleController consoleController = new ConsoleController(gra);
        consoleController.startGame();
    }
}
