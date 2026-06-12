package ru.vuz.schedule.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "schedules")
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer semester;
    private String academicYear;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "class_time_id")
    private ClassTime classTime;

    public Schedule() {}

    public Schedule(Integer semester, String academicYear, Group group, Teacher teacher, Subject subject, ClassTime classTime) {
        this.semester = semester;
        this.academicYear = academicYear;
        this.group = group;
        this.teacher = teacher;
        this.subject = subject;
        this.classTime = classTime;
    }

    // Гетеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public Group getGroup() { return group; }
    public void setGroup(Group group) { this.group = group; }
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }
    public ClassTime getClassTime() { return classTime; }
    public void setClassTime(ClassTime classTime) { this.classTime = classTime; }
}