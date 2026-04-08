package com.example._0entitas.controller

import com.example._0entitas.entity.Semester
import com.example._0entitas.repository.SemesterRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/semester")
class SemesterController(val repo: SemesterRepository) {

    @GetMapping
    fun getAll(): List<Semester> = repo.findAll()

    @PostMapping
    fun add(@RequestBody s: Semester): Semester = repo.save(s)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody s: Semester): ResponseEntity<Semester> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Semester(existing.get().id, s.nama)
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