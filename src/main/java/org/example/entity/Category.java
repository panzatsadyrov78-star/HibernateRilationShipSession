package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="categories")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator ="customer_seq")
    @SequenceGenerator(name = "broker_seq",sequenceName = "broker_seq",allocationSize = 1)
    private Long id;
    private String name;
    @ManyToMany(mappedBy = "categories")
    private List<Product> products;
}
