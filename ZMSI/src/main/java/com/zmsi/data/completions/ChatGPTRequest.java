package com.zmsi.data.completions;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

import java.util.List;

@Data
public class ChatGPTRequest {
    private String model = "gpt-4o-mini";
    private List<ChatGPTMessage> messages;
    private double temperature = 0.1;

    @SerializedName(value="max_completion_tokens")
    private int maxTokens = 400;
}
