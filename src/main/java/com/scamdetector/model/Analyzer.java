package com.scamdetector.model;

public class Analyzer {
    
    public static int calculateScore(String message){
        int score = 0;
        String msg = message.toLowerCase();

        if (msg.contains("otp")) {
            score +=30;
        }

        if (msg.contains("urgent")) {
            score +=20;
        }

         if (msg.contains("click")) {
            score +=15;
        }

         if (msg.contains("win")) {
            score +=20;
        }
         if (msg.contains(".*http.*")) {
            score +=25;
        }
         if (msg.contains(".*\\d{10}.*")) {
            score +=10;
        }
        
        if (message.equals(message.toUpperCase())) {
            score +=10;
        }
        return score;
        
    }

    public static String getResult(int score){
        if (score > 60) {
            return "SCAM";

        }else if (score >30) {
            return "SUSPICIOUS";
        }else{
            return "SAFE";
        }
    }
}
