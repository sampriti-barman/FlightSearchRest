package com.flight.booking.searchRest.com.flight.booking.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GeneratorType;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "routes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Routes implements Serializable {


@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long id;

@Column(name = "source", nullable = false , length = 10)
private String source;

@Column(name = "destination", nullable = false, length = 10)
private String destination;

@Column(name = "distance_km")
private Long distance;

@Column(name = "duration_min")
private Long durationInMinutes;

}
