package com.example._0entitas.repository

import com.example._0entitas.entity.Pengumuman
import org.springframework.data.jpa.repository.JpaRepository

interface PengumumanRepository : JpaRepository<Pengumuman, Long>