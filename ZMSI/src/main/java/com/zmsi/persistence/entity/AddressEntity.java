package com.zmsi.persistence.entity;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "ADDRESS")
public class AddressEntity {

    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false, length = 255)
    private String city;

    @Column(nullable = false, length = 255)
    private String addressLine1;

    private String addressLine2;

    @Column(nullable = false, length = 255)
    private String postalCode;

    @ManyToMany(mappedBy = "addresses")
    private List<UserEntity> users;

}
