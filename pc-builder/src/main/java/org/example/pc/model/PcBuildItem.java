package org.example.pc.model;

import jakarta.persistence.*;

@Entity
@Table(name = "rpm_java_pc_build_items")
public class PcBuildItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "build_id")
    private PcBuild build;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private ProductModel product;

    @Enumerated(EnumType.STRING)
    @Column(name = "component_type", length = 20)
    private ComponentType componentType;

    public PcBuildItem() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public PcBuild getBuild() { return build; }
    public void setBuild(PcBuild build) { this.build = build; }
    public ProductModel getProduct() { return product; }
    public void setProduct(ProductModel product) { this.product = product; }
    public ComponentType getComponentType() { return componentType; }
    public void setComponentType(ComponentType componentType) { this.componentType = componentType; }
}