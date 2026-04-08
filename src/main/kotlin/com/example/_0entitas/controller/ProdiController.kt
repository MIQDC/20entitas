package com.example._0entitas.controller

import com.example._0entitas.entity.Prodi
import com.example._0entitas.repository.ProdiRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/prodi")
class ProdiController(val repo: ProdiRepository) {

    @GetMapping
    fun getAll(): List<Prodi> = repo.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Prodi> =
        repo.findById(id).map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun add(@RequestBody data: Prodi): Prodi = repo.save(data)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody data: Prodi): ResponseEntity<Prodi> {
        return if (repo.existsById(id)) {
            ResponseEntity.ok(repo.save(data.copy(id = id)))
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