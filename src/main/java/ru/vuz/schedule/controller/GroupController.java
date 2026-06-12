package ru.vuz.schedule.controller;

import ru.vuz.schedule.entity.Group;
import ru.vuz.schedule.repository.GroupRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupRepository groupRepository;

    public GroupController(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @GetMapping
    public List<Group> getAll() {
        return groupRepository.findAll();
    }

    @GetMapping("/{id}")
    public Group getOne(@PathVariable("id") Long id) {
        return groupRepository.findById(id).orElseThrow(() -> new RuntimeException("Group not found"));
    }

    @PostMapping
    public Group create(@RequestBody Group group) {
        return groupRepository.save(group);
    }

    @PutMapping("/{id}")
    public Group update(@PathVariable("id") Long id, @RequestBody Group group) {
        group.setId(id);
        return groupRepository.save(group);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        groupRepository.deleteById(id);
    }
}
