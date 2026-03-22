package com.example.sprintboot;

import Lei.Score;
import MyBatis.*;
import Tool.AdminTool;
import Tool.MajorTool;
import Tool.StudentTool;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SprintbootApplicationTests {
    @Autowired
    StudentDao studentDao;
    @Autowired
    UserDao userDao;
    @Autowired
    TeacherDao teacherdao;
    @Autowired
    DepartmentDao departmentDao;
    @Autowired
    StudentCourseDao studentCourseDao;
    @Autowired
    CourseScheduleDao courseScheduleDao;
    @Autowired
    RoomDao roomDao;
    @Autowired
    StudentTool studentTool;
    @Autowired
    CourseSelectionDao courseSelectionDao;

    @Autowired
    AdminDao adminDao;

    @Autowired
    MajorDao majorDao;

    @Autowired
    ScoreDao scoreDao;
    @Test
    public void yi(){
        System.out.println(studentDao.queryAll());
    }

    @Test
    public void studentTest(){
    }

    @Test
    public void ScorcsTest(){
        List<Score> scores = scoreDao.queryStudentId("20230001");
        for (Score score : scores) {
            System.out.println(score);
        }
    }

    @Test
    public void courseSelectionTest(){
        System.out.println(courseSelectionDao.updateDelete(1));
    }

    @Test
    public void CourseScheduleTest(){
        System.out.println(courseScheduleDao.queryStudentAndNameMoHu(20230001,"艺术"));
    }

    @Test
    public void ScoreTest(){
        System.out.println(scoreDao.updateDelete(20230001,"MA201"));
    }

    @Test
    public void TeacherTest(){
        System.out.println(courseScheduleDao.queryTeacherId("T001"));
    }

    @Test
    public void AdminTest(){
        System.out.println(adminDao.queryAdminId("1"));
    }

    @Test
    public void UserTest(){
        System.out.println(userDao.queryUsername("T001"));
    }

    @Autowired
    MajorTool majorTool;
    @Test
    public void MajorTest(){
        System.out.println(majorTool.updateDelete("M008"));
    }

    @Test
    public void Department(){
        System.out.println(departmentDao.updateDelete("8"));
    }

    @Autowired
    AdminTool adminTool;
    @Test
    public void RoomTest(){
        String[] s = new String[3];
        s[0] = "溪溪";
        s[1] = "xixi";
        s[2] = "520520520";
        userDao.updateAdminUpdate("xixi","520520520","1");
    }

    @Test
    public void StudentCourseDaoTeSt(){
        System.out.println(studentCourseDao.updateDelete(20230001,"3"));
    }

}
