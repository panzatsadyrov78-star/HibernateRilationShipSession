package org.example.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="orderitems")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Orderitem {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator ="customer_seq")
    @SequenceGenerator(name = "broker_seq",sequenceName = "broker_seq",allocationSize = 1)
    private Long id;
    private int quantity;
    @OneToMany
    private List<Product> products;
    @ManyToOne
    private Order order;
}
