package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="orders")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Order {
    @Id
    @GeneratedValue(strategy =GenerationType.SEQUENCE,generator ="customer_seq")
    @SequenceGenerator(name = "broker_seq",sequenceName = "broker_seq",allocationSize = 1)
    private Long id;
    private LocalDate date;
    @ManyToOne
    private Customer customer;
    @OneToMany(mappedBy = "order")
    private List<Orderitem> orderitems;

}
