package com.example.bulsandcows;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
public class GameController {
    public User user= new User();
    public Game game=new Game();

    @GetMapping("/newgame")
    public ResponseEntity<String> newgame(){
        game.setMaxAttempts(10);
        game.setIskom((int) (Math.random()*(1000-100)+100));
        user.setCountattempt(0);
        return ResponseEntity.ok("Вы начали новую игру");
    }

    @GetMapping("/newgame/{chisl}")
    public ResponseEntity<String> attempt(@PathVariable("chisl") Integer chisl){
        int bulls=0;
        int cows=0;
        ArrayList<Integer> userchisl = new ArrayList<>();
        ArrayList<Integer> gamechisl = new ArrayList<>();
        if (user.getCountattempt() == game.getMaxAttempts()){
            return  ResponseEntity.ok("Вы проиграли");
        }
        user.setAttempt(chisl);
        user.setCountattempt(user.getCountattempt()+1);
        if(user.getAttempt()==game.getIskom()){
            return ResponseEntity.ok("Вы выйграли");
        }
        String userchis = String.valueOf(user.getAttempt());
        String gamechis = String.valueOf(game.getIskom());
        char[] user =userchis.toCharArray();
        char[]game =gamechis.toCharArray();
        for (int i =0; i<3;i=i+1){
            int digit1 = Character.getNumericValue(user[i]);
            int digit2 = Character.getNumericValue(game[i]);
            userchisl.add(digit1);
            gamechisl.add(digit2);
        }
        System.out.println("Игрок"+ userchisl+"Игра"+gamechisl);
        for(int i =0; i<3; i=i+1){
            if(gamechisl.get(i)==userchisl.get(i)){
                bulls=bulls+1;  
            }else if (gamechisl.contains(userchisl.get(i))) {
                cows=cows+1;
            }
        }
        String otv= "кол-во быков:"+bulls+" Кол-во коров:"+cows;
        return ResponseEntity.ok(otv);
    }
    @GetMapping("/otvey")
    public ResponseEntity<String> otvet(){
        String otvet= "Ответ:"+game.getIskom();
        return ResponseEntity.ok(otvet);
    }
}
