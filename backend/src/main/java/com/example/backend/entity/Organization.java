package com.example.backend.entity;

import java.sql.Blob;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import com.example.backend.constant.OrganizationStatus;
import com.example.backend.entity.converter.OrganizationStatusConverter;
import lombok.Data;

@Data
@Table(name = "organization")
@Entity
public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "address")
    private String address;
    @Column(name = "phone")
    private String phone;
    @Column(name = "status")
    @Convert(converter = OrganizationStatusConverter.class)
    private OrganizationStatus status;

    @Lob
    @Column(name = "documentation", columnDefinition="BLOB")
    private byte[] documentation;

}
