package com.example.Queue.Managenmet.Ration.Shop.RationController;

import com.example.Queue.Managenmet.Ration.Shop.ModelRation.Citizen;
import com.example.Queue.Managenmet.Ration.Shop.ModelRation.Token;
import com.example.Queue.Managenmet.Ration.Shop.rationService.QueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/ration")
public class Controller
{
    @Autowired
    QueueService queueService;

    @PostMapping("/book")
    public Token book(@RequestBody Citizen citizen){
        return queueService.bookToken(citizen);
    }

    @GetMapping("/waiting")
    public int waiting(){
        return queueService.waitingTime();
    }


}
