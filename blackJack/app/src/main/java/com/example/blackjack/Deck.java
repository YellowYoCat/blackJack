package com.example.blackjack;

import android.widget.Switch;

import java.util.Random;

public class Deck {
    private Card[] cards;
    private int cardCount = 0;
    public final int MAX_CARDS = 52;

    public Deck(){
        cards = new Card[52];
        createCards();
        shuffle();
    }

    private void createCards(){
        //13 cards per suit
        //4 suits

        for (int suit = 0; suit < 4; suit++) {
            for (int rank = 0; rank < 13; rank++) {
                Card newCard = new Card();
                switch (rank){
                    case 0:
                        newCard.setRank(Card.Rank.Ace);
                        break;
                    case 1:
                        newCard.setRank(Card.Rank._2);
                        break;
                    case 2:
                        newCard.setRank(Card.Rank._3);
                        break;
                    case 3:
                        newCard.setRank(Card.Rank._4);
                        break;
                    case 4:
                        newCard.setRank(Card.Rank._5);
                        break;
                    case 5:
                        newCard.setRank(Card.Rank._6);
                        break;
                    case 6:
                        newCard.setRank(Card.Rank._7);
                        break;
                    case 7:
                        newCard.setRank(Card.Rank._8);
                        break;
                    case 8:
                        newCard.setRank(Card.Rank._9);
                        break;
                    case 9:
                        newCard.setRank(Card.Rank._10);
                        break;
                    case 10:
                        newCard.setRank(Card.Rank.Jack);
                        break;
                    case 11:
                        newCard.setRank(Card.Rank.Queen);
                        break;
                    case 12:
                        newCard.setRank(Card.Rank.King);
                        switch (suit){
                            case 1:
                            newCard.setSuit(Card.Suit.Clubs);
                            break;
                            case 2:
                                newCard.setSuit(Card.Suit.Diamonds);
                                break;
                            case 3:
                                newCard.setSuit(Card.Suit.Hearts);
                                break;
                            case 4:
                                newCard.setSuit(Card.Suit.Spades);
                                break;

                        }
                        cards[cardCount++] = newCard;

                }
            }
        }


    }
    public Card drawCard(){
        Card returnCard = cards[0];
        Card[] newDeck = new Card[cardCount - 1];
        for (int i = 1; i < cardCount; i++) {
            newDeck[i -1] = cards[i];
        }
        cards = newDeck;
        cardCount = cards.length;
        return returnCard;
    }


    public  void shuffle(){
        Random random = new Random();

        for (int i = 0; i < cardCount - 1; i++) {
            int j = i + random.nextInt(cardCount - i);
            Card card = cards[j];
            cards[j] = cards[i];
            cards[i] = card;
        }

    }
}
