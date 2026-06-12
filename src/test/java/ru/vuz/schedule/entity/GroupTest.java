package ru.vuz.schedule.entity;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class GroupTest {

    @Test
    public void testGroupBuilder() {
        Group group = new Group();
        group.setId(1L);
        group.setName("ИВТ-31");
        group.setFaculty("ФИТ");
        group.setYearOfStudy(3);

        assertThat(group.getId()).isEqualTo(1L);
        assertThat(group.getName()).isEqualTo("ИВТ-31");
        assertThat(group.getFaculty()).isEqualTo("ФИТ");
        assertThat(group.getYearOfStudy()).isEqualTo(3);
    }

    @Test
    public void testGroupConstructor() {
        Group group = new Group("ИВТ-41", "ФИТ", 4);

        assertThat(group.getName()).isEqualTo("ИВТ-41");
        assertThat(group.getFaculty()).isEqualTo("ФИТ");
        assertThat(group.getYearOfStudy()).isEqualTo(4);
    }
}