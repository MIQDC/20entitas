package com.example._0entitas.controller

import com.example._0entitas.entity.Dosen
import com.example._0entitas.repository.DosenRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/dosen")
class DosenController(val repo: DosenRepository) {

    @GetMapping
    fun getAll(): List<Dosen> = repo.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Dosen> {
        val data = repo.findById(id)
        return if (data.isPresent) {
            ResponseEntity.ok(data.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun add(@RequestBody d: Dosen): Dosen = repo.save(d)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody d: Dosen): ResponseEntity<Dosen> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Dosen(
                id = existing.get().id,
                nama = d.nama,
                nip = d.nip,
                jurusan = d.jurusan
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