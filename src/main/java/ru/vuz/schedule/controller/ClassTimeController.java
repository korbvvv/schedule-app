package ru.vuz.schedule.controller;

import ru.vuz.schedule.entity.ClassTime;
import org.springframework.web.bind.annotation.*;
import ru.vuz.schedule.repository.ClassTimeRepository;

import java.util.List;

@RestController
@RequestMapping("/api/class-times")
public class ClassTimeController {

    private final ClassTimeRepository classTimeRepository;

    public ClassTimeController(ClassTimeRepository classTimeRepository) {
        this.classTimeRepository = classTimeRepository;
    }

    @GetMapping
    public List<ClassTime> getAll() {
        return classTimeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ClassTime getOne(@PathVariable("id") Long id) {
        return classTimeRepository.findById(id).orElseThrow(() -> new RuntimeException("ClassTime not found"));
    }

    @GetMapping("/by-day/{dayOfWeek}")
    public List<ClassTime> getByDay(@PathVariable("dayOfWeek") Integer dayOfWeek) {
        return classTimeRepository.findByDayOfWeek(dayOfWeek);
    }

    @PostMapping
    public ClassTime create(@RequestBody ClassTime classTime) {
        return classTimeRepository.save(classTime);
    }

    @PutMapping("/{id}")
    public ClassTime update(@PathVariable("id") Long id, @RequestBody ClassTime classTime) {
        classTime.setId(id);
        return classTimeRepository.save(classTime);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        classTimeRepository.deleteById(id);
    }
}
