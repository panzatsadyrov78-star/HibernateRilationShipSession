package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator ="customer_seq")
    @SequenceGenerator(name = "broker_seq",sequenceName = "broker_seq",allocationSize = 1)
    private Long id;
    private String name;
    @ManyToMany
    private List<Category> categories;

}
