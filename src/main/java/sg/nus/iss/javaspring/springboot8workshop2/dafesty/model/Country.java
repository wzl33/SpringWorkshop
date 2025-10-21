package sg.nus.iss.javaspring.springboot8workshop2.dafesty.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Country")
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String countryCode;
    private String countryName;
    @OneToMany(mappedBy = "country",cascade = CascadeType.ALL)
    private List<Customer> customers;
    public Country() {}

    public int getId() {
        return id;
    }
    public void setId(int id) {
      this.id = id;
    }
    public String getCountryCode() {
        return countryCode;
    }
    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }
    public String getCountryName() {
        return countryName;
    }
    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }
    public List<Customer> getCustomer() {
        return customers;
    }
    public void setCustomer(List<Customer> customers) {
        this.customers = customers;
    }
    @Override
    public String toString() {
        return "id=" + id + ", countryCode=" + countryCode + ", countryName=" + countryName;
    }

}
