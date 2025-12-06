/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ujianrpl2.entity;

/**
 *
 * @author USER
 */
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "todo")
public class Todo {

    public enum Prioritas {
        Tinggi, Sedang, Rendah
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String judul;
    private String deskripsi;
    private String status;

    @Enumerated(EnumType.STRING)
    private Prioritas prioritas;

    @Column(name = "deadline")
    private LocalDate deadline;

    // getter setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Prioritas getPrioritas() { return prioritas; }
    public void setPrioritas(Prioritas prioritas) { this.prioritas = prioritas; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
}
