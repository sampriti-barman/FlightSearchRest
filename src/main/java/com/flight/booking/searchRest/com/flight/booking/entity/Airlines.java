package com.flight.booking.searchRest.com.flight.booking.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Timestamp;

@Entity(name = "airlines")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Airlines implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "name", nullable = false , length = 100)
    private String name;

    @Column(name = "code" , nullable = false, length = 10 )
    private String code;

    @Column(name="country" , length = 50)
    private String country;

    @Column(name = "created_at")
    private Timestamp createdAt ;

}
