package com.zmsi.persistence.entity;


import com.zmsi.persistence.enums.Producer;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name="PRODUCT")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Producer producent;

    private String description;

    @NonNull
    private Float price;

    private Float weight;

    private String imageName;

    @Column(columnDefinition = "LONGTEXT")
    private String embedding;

    @ManyToMany
    @JoinTable(
            name = "PRODUCT_TO_CATEGORY",
            joinColumns = @JoinColumn(name = "PRODUCT_ID"),
            inverseJoinColumns = @JoinColumn(name = "CATEGORY_ID")
    )
    private List<CategoryEntity> categories;

}
