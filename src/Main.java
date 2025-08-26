import java19.models.Group;
import java19.models.Student;
import java19.enums.Gender;
import java19.enums.Languages;
import java19.service.GroupService;
import java19.service.impl.GroupServiceImpl;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
//
        Student student =  new Student(1L,"Askatbek","Niiazov",
                LocalDate.of(2003,5,6),
                Gender.MALE, Languages.KYRGYZ,996555699);
        Student[] students = {student};

        Group group1 = new Group(1L,"Java 19",students);
        Group group2 = new Group(2L,"JS 19");
        Group group3 = new Group(3L,"Java 18");


        GroupService groupService = new GroupServiceImpl();
        groupService.addGroup(group1);
        groupService.addGroup(group2);
        groupService.addGroup(group3);
        groupService.getAllGroups();

    }

}