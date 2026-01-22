package com.chat.app.model;

//import jakarta.persistence.Entity;

//import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
//@AllArgsConstructor
//@Entity
public class ChatMessage {
    private Long id;
    private String sender;
    private String content;
}
