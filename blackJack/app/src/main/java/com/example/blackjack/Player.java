package com.example.blackjack;

public class Player {
    Card[] hand;
    int cardsTaken = 0;
    int bet = 0;
    int Cash = 2000;
    boolean hasAce = false;

    public boolean hasBusted() {
        return getHandTotal() > 21;
    }


    public Player() {
        hand = new Card[50];
    }

    public void newHand(){
        bet = 0;
        hand = new Card[50];
        cardsTaken = 0;
        hasAce = false;
    }

    public void setBet(int bet) {
        this.bet = bet;
        this.Cash -= bet;
    }

    public void giveCard(Card card) {
        if (card.getRank() == Card.Rank.Ace) {
            hasAce = true;
        }
        hand[cardsTaken++] = card;

    }

    public boolean hasBlackJack() {
        return getHandTotal() == 21;
    }

    public void payoutCash(int amount) {
        this.Cash += amount;
    }


    public int getHandTotal() {
        //TODO: fix for ace
        int totalWith11Ace = 0;
        int totalWith1Ace = 0;

        int total = 0;
        boolean hasAccountForAce = false;

        for (int i = 0; i < cardsTaken; i++) {
            Card c = hand[i];
            if (c.getRank() == Card.Rank.Ace) {
                totalWith11Ace += 1;
                if (hasAccountForAce) {
                    totalWith1Ace += 1;


                } else {
                    totalWith11Ace += 11;
                    hasAccountForAce = true;
                }
            } else {
                totalWith11Ace += c.getValue();
                totalWith1Ace += c.getValue();
            }

        }
        if (totalWith11Ace > 21) {
            return totalWith1Ace;
        } else if (totalWith11Ace > totalWith1Ace) {
            return totalWith11Ace;
        } else {
            return totalWith1Ace;
        }


    }
}
