package com.zmsi.dto;

import lombok.Getter;
import lombok.Setter;




@Getter
@Setter
public class AddressTO {
    private Long id;

    private String city;

    private String addressLine1;

    private String addressLine2;

    private String postalCode;
}