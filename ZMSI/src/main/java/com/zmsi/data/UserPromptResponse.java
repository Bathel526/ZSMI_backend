package com.zmsi.data;

import com.zmsi.dto.ProductTO;
import lombok.Data;

import java.util.List;

@Data
public class UserPromptResponse {
    private String response;
    private List<ProductTO> products;
}
