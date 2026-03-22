package Tool;

import Lei.Admin;
import Lei.Student;
import Lei.Teacher;
import Lei.User;
import MyBatis.AdminDao;
import MyBatis.StudentDao;
import MyBatis.TeacherDao;
import MyBatis.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class UserTool {
    Student student;
    Teacher teacher;
    @Autowired
    StudentDao studentDao;

    @Autowired
    UserDao userDao;

    Admin admin;

    @Autowired
    TeacherDao teacherDao;
    @Autowired
    AdminDao adminDao;


    public Student getStudent() {
        return student;
    }

    public String[] denLu(String user, String password){
        List<User> list = userDao.queryAll();
        String k[] = new String[3];
        for (User user1 : list) {
            if(user1.getUsername().equals(user) && user1.getPassword().equals(password)){
                k[0] = user1.getUserType();
                if(user1.getUserType().equals("学生")){
                    student = studentDao.queryId(Integer.valueOf(user1.getStudentId()));
                    k[1] = student.getName();
                    k[2] = student.getStudentId();
                }else if(user1.getUserType().equals("教师")){
                    teacher = teacherDao.queryTeacherId(user1.getTeacherId());
                    k[1] = teacher.getName();
                    k[2] = teacher.getTeacherId();
                }else if(user1.getUserType().equals("管理员")){
                    admin = adminDao.queryAdminId(user1.getAdminId());
                    k[1] = admin.getName();
                    k[2] = admin.getId();
                }
                return k;
            }
        }
        return null;
    }

    public User queryReferenceId(String referenceId) {
        return userDao.queryReferenceId(referenceId);
    }

    public int updateStudentAdd(String username, String password,String studentId) {
        return userDao.updateStudentAdd(username,password,studentId);
    }

    public int queryUsername(String username) {
        if(userDao.queryUsername(username) != null){
            return 1;
        }
        return 0;
    }

    public int updateStudentUpdate(String username, String password, String studentId) {
        if(userDao.updateStudentUpdate(username,password,studentId) !=0){
            return 1;
        }
        return 0;
    }

    public int updateTeacherAdd(String username, String password, String teacherId) {
        if(userDao.updateTeacherAdd(username,password,teacherId) != 0){
            return 1;
        }
        return 0;
    }

    public int updateTeacherUpdate(String username, String password, String teacherId) {
        return userDao.updateTeacherUpdate(username,password,teacherId);
    }

    public int updateAdminUpdate(String username, String password, String adminId) {
        if(userDao.updateAdminUpdate(username,password,adminId) !=0 ){
            return 1;
        }
        return 0;
    }
}
