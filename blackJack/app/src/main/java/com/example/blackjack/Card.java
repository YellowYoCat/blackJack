package com.example.blackjack;

public class Card {
    public  enum Rank {
        _2,_3,_4,_5,_6,_7,_8,_9,_10,
        Jack,Queen, King, Ace
    }

    public enum Suit{
        Diamonds, Clubs, Spades, Hearts
    }

    private Suit suit;
    private Rank rank;

    public int getValue(){
        switch (rank){
            case Ace:
                return 1;
            case _2:
                return 2;
            case _3:
                    return 3;
            case _4:
                return 4;
            case _5:
                return 5;
            case _6:
                return 6;
            case _7:
                return 7;
            case _8:
                return 8;
            case _9:
                return 9;
            case _10:
            case Jack:
            case King:
            case Queen:
                return 10;
        }
        return -1;
    }


    public Suit getSuit() {
        return suit;
    }

    public void setSuit(Suit suit) {
        this.suit = suit;
    }

    public Rank getRank() {
        return rank;
    }

    public void setRank (Rank rank){
        if(rank == null ){
            throw new IllegalArgumentException("rank cannot be null");
        }
        this.rank = rank;
    }

   public String toString(){
        return getRank().toString().replace("_", "") + " " + getSuit().toString();
   }
}
