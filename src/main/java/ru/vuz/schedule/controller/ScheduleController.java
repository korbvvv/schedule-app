package ru.vuz.schedule.controller;

import ru.vuz.schedule.entity.Schedule;
import ru.vuz.schedule.repository.ScheduleRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleRepository scheduleRepository;

    public ScheduleController(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @GetMapping
    public List<Schedule> getAll() {
        return scheduleRepository.findAll();
    }

    @GetMapping("/{id}")
    public Schedule getOne(@PathVariable("id") Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
    }

    @PostMapping
    public Schedule create(@RequestBody Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    @PutMapping("/{id}")
    public Schedule update(@PathVariable("id") Long id, @RequestBody Schedule schedule) {
        schedule.setId(id);
        return scheduleRepository.save(schedule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        scheduleRepository.deleteById(id);
    }

    @GetMapping("/by-group/{groupId}")
    public List<Schedule> getByGroup(@PathVariable("groupId") Long groupId) {
        return scheduleRepository.findByGroupId(groupId);
    }

    @GetMapping("/by-teacher/{teacherId}")
    public List<Schedule> getByTeacher(@PathVariable("teacherId") Long teacherId) {
        return scheduleRepository.findByTeacherId(teacherId);
    }

    @GetMapping("/by-subject/{subjectId}")
    public List<Schedule> getBySubject(@PathVariable("subjectId") Long subjectId) {
        return scheduleRepository.findBySubjectId(subjectId);
    }

    @GetMapping("/by-group-semester")
    public List<Schedule> getByGroupAndSemester(
            @RequestParam("groupId") Long groupId,
            @RequestParam("semester") Integer semester) {
        return scheduleRepository.findScheduleByGroupAndSemester(groupId, semester);
    }
}