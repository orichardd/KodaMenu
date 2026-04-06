package koda.kodamenu.models;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "shops")
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(nullable = false, name = "whatsapp_number")
    private String whatsappNumber;

    @Column(nullable = false, name = "logo_url")
    private String logoUrl;

    @Column(nullable = false, name = "primary_color")
    private String primary_color;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    public Shop(String name, String slug, String whatsappNumber, String logoUrl, String primary_color, String email, String password) {
        this.name = name;
        this.slug = slug;
        this.whatsappNumber = whatsappNumber;
        this.logoUrl = logoUrl;
        this.primary_color = primary_color;
        this.email = email;
        this.password = password;
    }

    public Shop() {

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getWhatsappNumber() {
        return whatsappNumber;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public String getPrimary_color() {
        return primary_color;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
