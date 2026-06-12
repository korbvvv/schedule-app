package ru.vuz.schedule.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    private Integer hoursTotal;
    private String description;

    @OneToMany(mappedBy = "subject")
    private List<Schedule> schedules = new ArrayList<>();

    public Subject() {}

    public Subject(String name, Integer hoursTotal, String description) {
        this.name = name;
        this.hoursTotal = hoursTotal;
        this.description = description;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getHoursTotal() { return hoursTotal; }
    public void setHoursTotal(Integer hoursTotal) { this.hoursTotal = hoursTotal; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<Schedule> getSchedules() { return schedules; }
    public void setSchedules(List<Schedule> schedules) { this.schedules = schedules; }
}