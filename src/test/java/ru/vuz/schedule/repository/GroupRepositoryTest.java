package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class GroupRepositoryTest {

    @Autowired
    private GroupRepository groupRepository;

    @BeforeEach
    public void setUp() {
        groupRepository.deleteAll();
    }

    @Test
    public void testSaveGroup() {
        Group group = new Group();
        group.setName("ИВТ-31" + System.currentTimeMillis());
        group.setFaculty("ФИТ");
        group.setYearOfStudy(3);

        Group saved = groupRepository.save(group);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("ИВТ-31_TEST");
        assertThat(saved.getFaculty()).isEqualTo("ФИТ");
        assertThat(saved.getYearOfStudy()).isEqualTo(3);
    }

    @Test
    public void testFindById() {
        Group group = new Group();
        group.setName("ИВТ-41");
        group.setFaculty("ФИТ");
        group.setYearOfStudy(4);
        Group saved = groupRepository.save(group);

        Group found = groupRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("ИВТ-41");
    }

    @Test
    public void testFindAllGroups() {
        Group group1 = new Group();
        group1.setName("ГРУППА-1");
        groupRepository.save(group1);

        Group group2 = new Group();
        group2.setName("ГРУППА-2");
        groupRepository.save(group2);

        assertThat(groupRepository.findAll()).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    public void testUpdateGroup() {
        Group group = new Group();
        group.setName("Старое имя");
        Group saved = groupRepository.save(group);

        saved.setName("Новое имя");
        Group updated = groupRepository.save(saved);

        assertThat(updated.getName()).isEqualTo("Новое имя");
    }

    @Test
    public void testDeleteGroup() {
        Group group = new Group();
        group.setName("Удаляемая группа");
        Group saved = groupRepository.save(group);

        groupRepository.deleteById(saved.getId());

        assertThat(groupRepository.findById(saved.getId())).isEmpty();
    }
}