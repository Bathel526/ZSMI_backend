package com.zmsi.dto;

import com.zmsi.persistence.enums.Producer;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductTO {

    private String name;

    private Producer producer;

    private String description;

    private Float price;

    private Float weight;

    private String imageName;

    private String embedding;

    private List<String> categoryNames;

}
