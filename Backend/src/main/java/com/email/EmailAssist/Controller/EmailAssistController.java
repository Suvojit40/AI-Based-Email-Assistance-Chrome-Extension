package com.email.EmailAssist.Controller;

import com.email.EmailAssist.Service.EmailAssistService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins="*")
public class EmailAssistController {
    private final EmailAssistService emailAssistService;
    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest){
        String response = emailAssistService.generateEmailReply(emailRequest);
        return ResponseEntity.ok(response);
    }
}
