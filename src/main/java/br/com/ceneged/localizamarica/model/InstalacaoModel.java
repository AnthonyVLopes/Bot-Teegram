package br.com.ceneged.localizamarica.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "instalacao")
public class InstalacaoModel {

    @Id
    @Column(name = "instalacao")
    private long id;
    @Column(name="latitude")
    private double laitude;
    @Column(name = "longitude")
    private double longitude;

    public InstalacaoModel() {
    }

    public InstalacaoModel(long id, double laitude, double longitude) {
        this.id = id;
        this.laitude = laitude;
        this.longitude = longitude;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getLaitude() {
        return laitude;
    }

    public void setLaitude(double laitude) {
        this.laitude = laitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
