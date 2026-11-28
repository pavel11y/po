package org.example.pc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rpm_java_suppliers")
public class SupplierModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_suppliers")
    private Long idSuppliers;

    @NotBlank(message = "Название организации не может быть пустым")
    @Size(min = 2, max = 200, message = "Название должно быть от 2 до 200 символов")
    @Column(nullable = false, length = 200)
    private String name;

    @Size(max = 100, message = "Контактное лицо не может превышать 100 символов")
    @Column(name = "contact_person", length = 100)
    private String contactPerson;

    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Некорректный номер телефона")
    @Column(length = 20)
    private String phone;

    @Email(message = "Некорректный формат email")
    @Column(length = 100)
    private String email;

    @Size(max = 255, message = "Адрес не может превышать 255 символов")
    @Column(length = 255)
    private String address;

    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductModel> products = new ArrayList<>();

    public SupplierModel() {}

    public SupplierModel(Long idSuppliers, String name, String contactPerson, String phone, String email, String address) {
        this.idSuppliers = idSuppliers;
        this.name = name;
        this.contactPerson = contactPerson;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public Long getIdSuppliers() { return idSuppliers; }
    public void setIdSuppliers(Long idSuppliers) { this.idSuppliers = idSuppliers; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<ProductModel> getProducts() { return products; }
    public void setProducts(List<ProductModel> products) { this.products = products; }
}