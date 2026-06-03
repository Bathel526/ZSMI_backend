package com.zmsi.data.completions;

import lombok.Data;

@Data
public class ChatGPTChoice {
    private int index;
    private ChatGPTMessage message;
}
