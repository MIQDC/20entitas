package com.example._0entitas.controller

import com.example._0entitas.entity.Nilai
import com.example._0entitas.repository.NilaiRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/nilai")
class NilaiController(val repo: NilaiRepository) {

    @GetMapping
    fun getAll(): List<Nilai> = repo.findAll()

    @PostMapping
    fun add(@RequestBody n: Nilai): Nilai = repo.save(n)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody n: Nilai): ResponseEntity<Nilai> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Nilai(
                id = existing.get().id,
                nilai = n.nilai,
                krs = n.krs
            )
            ResponseEntity.ok(repo.save(updated))
        } else ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = repo.deleteById(id)
}