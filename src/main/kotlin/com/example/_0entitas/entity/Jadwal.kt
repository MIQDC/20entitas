package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "jadwal")
data class Jadwal(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val hari: String = "",
    val jam: String = "",

    @ManyToOne
    @JoinColumn(name = "matakuliah_id")
    val matakuliah: MataKuliah? = null,

    @ManyToOne
    @JoinColumn(name = "dosen_id")
    val dosen: Dosen? = null,

    @ManyToOne
    @JoinColumn(name = "ruangan_id")
    val ruangan: Ruangan? = null,

    @ManyToOne
    @JoinColumn(name = "semester_id")
    val semester: Semester? = null
)