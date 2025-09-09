package com.mitocode.mitobooks.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Book {

    @Id
    private int idBook;
    @Column(name="book_tittle",length=100,nullable=false)
    private String title;

    @ManyToOne
    @JoinColumn(name = "id_category",nullable=false)
    private Category category;

    @Column(nullable=false)
    private boolean enabled;
}
