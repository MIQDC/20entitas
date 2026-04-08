package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "krs")
data class Krs(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mahasiswa_id")
    val mahasiswa: Mahasiswa? = null,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "matakuliah_id")
    val matakuliah: MataKuliah? = null
)