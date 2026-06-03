package com.zmsi.data.completions;

import lombok.Data;

@Data
public class ChatGPTMessage {
    private String role;
    private String content;
}