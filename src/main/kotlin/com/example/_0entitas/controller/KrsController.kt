package com.example._0entitas.controller

import com.example._0entitas.entity.Krs
import com.example._0entitas.repository.KrsRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/krs")
class KrsController(val repo: KrsRepository) {

    // ✅ GET ALL
    @GetMapping
    fun getAll(): List<Krs> = repo.findAll()

    // ✅ GET BY ID
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Krs> {
        val data = repo.findById(id)
        return if (data.isPresent) {
            ResponseEntity.ok(data.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    // ✅ POST (CREATE)
    @PostMapping
    fun add(@RequestBody k: Krs): Krs = repo.save(k)

    // ✅ PUT (UPDATE)
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody k: Krs): ResponseEntity<Krs> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Krs(
                id = existing.get().id,
                mahasiswa = k.mahasiswa,
                matakuliah = k.matakuliah
            )
            ResponseEntity.ok(repo.save(updated))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    // ✅ DELETE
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