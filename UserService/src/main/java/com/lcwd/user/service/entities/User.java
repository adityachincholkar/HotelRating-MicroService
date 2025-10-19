package com.lcwd.user.service.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "micro_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @Column(name = "ID")
    private String userId;
    @Column(name = "NAME" , length = 50)
    private String name;
    @Column(name = "EMAIL")
    private String email;
    private String about;

    @Transient
    private List<Ratings> ratings = new ArrayList<>()       ;

}
