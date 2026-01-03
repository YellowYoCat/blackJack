package com.example.blackjack;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    TextView tvPlayerMoney, etPlayersBet, tvGameFeed, tvDealerTotal, tvPlayerTotal;
    Button btnDeal, btnHitMe, btnStand;
    Blackjack blackJackGame;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        blackJackGame = new Blackjack();
        onInit();
        tvGameFeed.setText("How much do you wnat to bet?");


    }


    public void onDealCards(View v) {

        String betString = etPlayersBet.getText().toString();
        if(betString.isEmpty()) {
            tvGameFeed.setText("Bet was Empty, Provide a Bet.");
        }else{
            int betAmount = Integer.parseInt(betString);
            if(betAmount > blackJackGame.human.Cash) ||blackJackGame.human.Cash <= 0){
                updateView("bet is higher than your cash amount");
                return;
            }
            blackJackGame.setupGame(betAmount);


            blackJackGame.setupGame(Integer.parseInt(betString));
            boolean dealerHas21 = blackJackGame.checkForBlackjack(blackJackGame.playerTotal);
            boolean playerHas21 = blackJackGame.checkForBlackjack(blackJackGame.dealerTotal);
            if(dealerHas21 && playerHas21){
                blackJackGame.tieGame = true;
                blackJackGame.calculatePayout();
                updateView("Game is a Push!");

            }else if(playerHas21){
                blackJackGame.playerWon = true;
                blackJackGame.calculatePayout();
                updateView("Player got a Natural 21! They Win!");

            } else if(dealerHas21){
                blackJackGame.playerWon = false;
                blackJackGame.calculatePayout();
                updateView("Dealer got 21. Total BS");

            } else {
                updateView("Player turn, Hit or Stand");
            }
        }






    }

    public void updateView(String gameFeedText){
        tvGameFeed.setText(gameFeedText);
        tvPlayerMoney.setText("$" + blackJackGame.human.Cash);
        tvDealerTotal.setText(blackJackGame.computer.getHandTotal() + "");
        tvPlayerTotal.setText(blackJackGame.human.getHandTotal() + "");

    }

    public void toggleUI(boolean showdealButton, boolean){
    }
}



    public void onInit(){
        tvDealerTotal = findViewById(R.id.tvDealerTotal);
        tvGameFeed = findViewById(R.id.tvGameFeed);
        etPlayersBet = findViewById(R.id.etPlayersBet);
        tvPlayerMoney = findViewById(R.id.tvPlayerMoney);
        tvPlayerTotal = findViewById(R.id.tvPlayerTotal);
        btnDeal = findViewById(R.id.btnDeal);
        btnHitMe = findViewById(R.id.btnHitMe);
        btnStand= findViewById(R.id.btnStand);
    }


    public void onHit(View v){
        blackJackGame.takeAHit();

        if(blackJackGame.checkForBust()){
            updateView("Busted Game over!");
            takeDealerTurn();
        } else {
            updateView("Player took a card");
        }
    }

    public void onStand(View v){
        blackJackGame.stand();
        updateView("Player decided to stand, dealers turn");
        takeDealerTurn();
    }

    public void takeDealerTurn(){
        boolean dealerBusted = blackJackGame.dealerTurn();

        if(dealerBusted){
            String viewText = "Dealer busted ("+ blackJackGame.computer.cardsTaken +"), you Win!";
            blackJackGame.playerWon = true;
            blackJackGame.calculatePayout();
            updateView(viewText);
        } else {
            String viewText = blackJackGame.checkForWinner() + " (" + blackJackGame.computer.cardsTaken + "), ";
            blackJackGame.calculatePayout();
            updateView(viewText);
        }
    }