package koda.kodamenu.models;

import jakarta.persistence.*;

@Entity
@Table(name = "images")
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    @Column(nullable = false, name = "image_url")
    private String imageUrl;

    @Column(nullable = false)
    private Integer position;

    public Image(Product product, String imageUrl, Integer position) {
        this.product = product;
        this.imageUrl = imageUrl;
        this.position = position;
    }

    public Image() {
    }
}
