package com.example._0entitas.controller

import com.example._0entitas.entity.Ruangan
import com.example._0entitas.repository.RuanganRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/ruangan")
class RuanganController(val repo: RuanganRepository) {

    @GetMapping
    fun getAll(): List<Ruangan> = repo.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Ruangan> {
        val data = repo.findById(id)
        return if (data.isPresent) ResponseEntity.ok(data.get())
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun add(@RequestBody r: Ruangan): Ruangan = repo.save(r)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody r: Ruangan): ResponseEntity<Ruangan> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Ruangan(existing.get().id, r.nama, r.kapasitas)
            ResponseEntity.ok(repo.save(updated))
        } else ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (repo.existsById(id)) {
            repo.deleteById(id)
            ResponseEntity.noContent().build()
        } else ResponseEntity.notFound().build()
    }
}