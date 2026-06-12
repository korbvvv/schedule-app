package ru.vuz.schedule.controller;

import ru.vuz.schedule.entity.Subject;
import ru.vuz.schedule.repository.SubjectRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    private final SubjectRepository subjectRepository;

    public SubjectController(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @GetMapping
    public List<Subject> getAll() {
        return subjectRepository.findAll();
    }

    @GetMapping("/{id}")
    public Subject getOne(@PathVariable("id") Long id) {
        return subjectRepository.findById(id).orElseThrow(() -> new RuntimeException("Subject not found"));
    }

    @GetMapping("/by-name/{name}")
    public Subject getByName(@PathVariable("name") String name) {
        return subjectRepository.findByName(name).orElseThrow(() -> new RuntimeException("Subject not found" + name));
    }

    @PostMapping
    public Subject create(@RequestBody Subject subject) {
        return subjectRepository.save(subject);
    }

    @PutMapping("/{id}")
    public Subject update(@PathVariable("id") Long id, @RequestBody Subject subject) {
        subject.setId(id);
        return subjectRepository.save(subject);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        subjectRepository.deleteById(id);
    }
}
