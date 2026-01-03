package com.example.blackjack;
import java.util.Random;

public class Blackjack {
    Deck deck = new Deck();
    Player human, computer, currentPlayer;
    boolean isPlayerTurn = true;
    //end game variables
    boolean tieGame = false;
    boolean playerWon = false;
    public Blackjack(){
        human = new Player();
        computer = new Player();
    }



    public  void setupGame(int plyrBet){
        deck = new Deck();
        human.newHand();
        computer.newHand();

        human.setBet(plyrBet);
        currentPlayer = human;

        tieGame = false;
        playerWon = false;

        human.giveCard(deck.drawCard());
        human.giveCard(deck.drawCard());
        computer.giveCard(deck.drawCard());
        computer.giveCard(deck.drawCard());

    }

    public void takeAHit(){
        if(currentPlayer == human){
            human.giveCard(deck.drawCard());

        } else {
            computer.giveCard(deck.drawCard());
        }
    }

    public void stand(){
        if(currentPlayer == human){
            currentPlayer = computer;
        }else {
            currentPlayer = human;
        }

        //ternary operator
        // something = condition ? true : false;
        // currentPlayer = currentPlayer == human ? computer : human;

    }

    public boolean dealerTurn(){
        boolean dealerBusted = false;
        if(computer.getHandTotal() < 17){
            for(int i = 0; i < 200; i++){
                takeAHit();
                dealerBusted = computer.hasBusted();
                if(dealerBusted || computer.getHandTotal() >= 17 ){
                    break;
                }
            }
        }
        return dealerBusted;
    }


    public boolean checkForBust(){
        if(currentPlayer == human){
            return human.hasBusted();
        } else {
            //dealer
            return  computer.hasBusted();
        }
        //return currentPlayer == human ? human.hasBusted() : computer.hasBusted();
    }

    public String checkForWinner(){
        //player won, dealer won, push, 21
        int playerTotal = human.getHandTotal();
        int dealerTotal = human.getHandTotal();
        if(playerTotal == dealerTotal){
            tieGame = true;
            return "Game was a push";
        } else if (playerTotal > dealerTotal){
            playerWon = true;
            return "Player Won!";
        } else if (playerTotal < dealerTotal){
            playerWon = false;
            return "Dealer cheated, They Won!";
        }
        return "Game is broken!!!!!";
    }



    public void calculatePayout(){
        //tie = bet back
        //win = 2x
        //blackjack = 3x
        //lose = nothing
        if (playerWon) {
            human.payoutCash(currentPlayer.bet);

            if (human.hasBlackJack()) {
                human.payoutCash(human.bet * 3);
            } else {
                human.payoutCash(human.bet * 2);
            }
        }else if(tieGame){
            human.payoutCash(human.bet);
        } else {
            //Already subtracted bet
            //Do nothing
        }
    }




//    public int dealCards(int howManyCards){
//        Random random = new Random();
//        int totalValue = 0;
//        for(int i = 0; i < howManyCards; i ++){
//            //1/11 - ace | 1-10 | 12,13,14 Jack,King,Queen
//            int randomCard = random.nextInt((14 - 1) +1) + 1;
//            if(randomCard >= 12){
//                totalValue += 10;
//            }else {
//                totalValue += randomCard;
//            }
//
//            if(totalValue == 22){
//                return 12;
//            }
//        }
//        return totalValue;
//
//    }






}