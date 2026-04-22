package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
@Entity
@Table(name="customers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Customer {
    @Id
    @GeneratedValue(strategy =GenerationType.SEQUENCE,generator ="customer_seq")
    @SequenceGenerator(name = "broker_seq",sequenceName = "broker_seq",allocationSize = 1)
    private Long id;
    private String name;
    @OneToMany(mappedBy ="customer")
    private List<Order> orders;
    @OneToMany(mappedBy = "customer")
    private List<Cart>carts;
}
