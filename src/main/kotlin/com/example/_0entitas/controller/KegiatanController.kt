package com.example._0entitas.controller

import com.example._0entitas.entity.Kegiatan
import com.example._0entitas.repository.KegiatanRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/kegiatan")
class KegiatanController(val repo: KegiatanRepository) {

    @GetMapping
    fun getAll(): List<Kegiatan> = repo.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Kegiatan> =
        repo.findById(id).map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun add(@RequestBody data: Kegiatan): Kegiatan = repo.save(data)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody data: Kegiatan): ResponseEntity<Kegiatan> {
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