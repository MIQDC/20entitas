package com.example._0entitas.repository

import com.example._0entitas.entity.Mahasiswa
import org.springframework.data.jpa.repository.JpaRepository

interface MahasiswaRepository : JpaRepository<Mahasiswa, Long>