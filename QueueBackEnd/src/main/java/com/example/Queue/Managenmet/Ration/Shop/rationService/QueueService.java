package com.example.Queue.Managenmet.Ration.Shop.rationService;

import com.example.Queue.Managenmet.Ration.Shop.ModelRation.Citizen;
import com.example.Queue.Managenmet.Ration.Shop.ModelRation.Stock;
import com.example.Queue.Managenmet.Ration.Shop.ModelRation.Token;
import com.example.Queue.Managenmet.Ration.Shop.rationRepository.TokenRepo;
import com.example.Queue.Managenmet.Ration.Shop.rationRepository.citizenRepos;
import com.example.Queue.Managenmet.Ration.Shop.rationRepository.stockRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.PriorityQueue;


@Service
public class QueueService {
    PriorityQueue<Token> queue =
            new PriorityQueue<>(Comparator.comparingInt(Token::getPriority));
    @Autowired
    citizenRepos citizenRepository;

    @Autowired
    TokenRepo tokenRepository;

    @Autowired
    stockRepos stockRepository;
    int tokenCounter=1;
    public int getPriority(String category){
        if(category.equals("Disable")){
            return 3;
        } else if (category.equals("Senior") ) {
            return 2;
        }
        else {
            return 1;
        }
    }
    public boolean stockCheck(){

        Stock rice = stockRepository.findById("RICE").get();

        int maxTokens = rice.getQuantityAvailable()/5;

        if(queue.size()>=maxTokens)
            return false;

        return true;
    }
    public Token bookToken(Citizen citizen){

        //if(citizenRepository.existsByRationCardNo(citizen.getRationCardNo()))
        //throw new RuntimeException("Already booked");

        if(!stockCheck())
            throw new RuntimeException("Stock Over");

        citizenRepository.save(citizen);

        Token token=new Token();

        token.setTokenNumber(tokenCounter++);
        token.setPriority(getPriority(citizen.getCategory()));
        token.setStatus("WAITING");

        queue.add(token);

        return tokenRepository.save(token);
    }

    public int waitingTime(){
        int avgService=3;
        return queue.size()*avgService;
    }
}
