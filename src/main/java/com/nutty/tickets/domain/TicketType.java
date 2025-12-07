package com.nutty.tickets.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ticket_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TicketType {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "price", nullable = false)
    private Double price;

//    2:32:47 -> CONTINUE AT THIS
    @Column(name = "total_available")
    private Integer totalAvailable;
}

