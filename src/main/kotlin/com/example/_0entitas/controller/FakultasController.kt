package com.example._0entitas.controller

import com.example._0entitas.entity.Fakultas
import com.example._0entitas.repository.FakultasRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/fakultas")
class FakultasController(val repo: FakultasRepository) {

    @GetMapping
    fun getAll(): List<Fakultas> = repo.findAll()

    @PostMapping
    fun add(@RequestBody f: Fakultas): Fakultas = repo.save(f)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Fakultas> {
        val data = repo.findById(id)
        return if (data.isPresent) {
            ResponseEntity.ok(data.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody f: Fakultas): ResponseEntity<Fakultas> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Fakultas(
                id = existing.get().id,
                nama = f.nama
            )
            ResponseEntity.ok(repo.save(updated))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (repo.existsById(id)) {
            repo.deleteById(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}