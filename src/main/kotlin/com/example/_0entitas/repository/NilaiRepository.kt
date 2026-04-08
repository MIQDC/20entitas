package com.example._0entitas.repository

import com.example._0entitas.entity.Nilai
import org.springframework.data.jpa.repository.JpaRepository

interface NilaiRepository : JpaRepository<Nilai, Long>