package com.example._0entitas.repository

import com.example._0entitas.entity.Dosen
import org.springframework.data.jpa.repository.JpaRepository

interface DosenRepository : JpaRepository<Dosen, Long>