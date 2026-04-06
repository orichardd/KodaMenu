package koda.kodamenu.models;

import jakarta.persistence.*;

@Entity
@Table(name = "extras")
public class Extra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double price;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    public Extra(String name, Double price, Product product) {
        this.name = name;
        this.price = price;
        this.product = product;
    }

    public Extra() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Product getProduct() {
        return product;
    }
}