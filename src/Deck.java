import java.util.ArrayList;
import java.util.Random;
enum Suits {
    Hearts,
    Diamonds,
    Clubs,
    Spades
}
enum Ranks {
    One,
    Two,
    Three,
    Four,
    Five,
    Six,
    Seven,
    Eight,
    Nine,
    Ten,
    Jack,
    Queen,
    King,
    Ace
}


public class Deck {
    ArrayList<String> cards = new ArrayList <String>();


    Deck(){
        for (Suits suit : Suits.values()){
            for (Ranks rank : Ranks.values()){
                cards.add(new Card(suit, rank));
            }
        }
    }


}
