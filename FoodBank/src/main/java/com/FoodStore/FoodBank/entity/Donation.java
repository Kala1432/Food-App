package com.FoodStore.FoodBank.entity;



import javax.persistence.*;

@Entity
@Table(name = "donations")
public class Donation {

    public Donation() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contributor_id")
    private Contributor contributor;

    public Donation(Long id, Contributor contributor, Food food, String quantity, String donationDate) {
		super();
		this.id = id;
		this.contributor = contributor;
		this.food = food;
		this.quantity = quantity;
		this.donationDate = donationDate;
	}
	@ManyToOne
    @JoinColumn(name = "food_id")
    private Food food;

    @Column(name = "quantity")
    private String quantity;

    @Column(name = "donation_date")
    private String donationDate;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Contributor getContributor() { return contributor; }
    public void setContributor(Contributor contributor) { this.contributor = contributor; }

    public Food getFood() { return food; }
    public void setFood(Food food) { this.food = food; }

    public String getQuantity() { return quantity; }
    public void setQuantity(String quantity) { this.quantity = quantity; }

    public String getDonationDate() { return donationDate; }
    public void setDonationDate(String donationDate) { this.donationDate = donationDate; }
}
