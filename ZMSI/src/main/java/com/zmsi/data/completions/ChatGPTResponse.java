package com.zmsi.data.completions;

import lombok.Data;

import java.util.List;

@Data
public class ChatGPTResponse {
    private List<ChatGPTChoice> choices;
}
