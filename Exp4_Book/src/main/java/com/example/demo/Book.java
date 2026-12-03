package com.example.demo;

import jakarta.persistence.*;
@Entity
public class Book {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String author;
	private String title;
	private String edition;
	private String publication;
	private int price;
	
	public Book() {
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id=id;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public void setAuthor(String author) {
		this.author=author;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title=title;
	}

	public String getEdition() {
        return edition;
   }

    public void setEdition(String edition) {
        this.edition = edition;
   }

   public String getPublication() {
        return publication;
    }

   public void setPublication(String publication) {
        this.publication = publication;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
         this.price = price;
    }
}
