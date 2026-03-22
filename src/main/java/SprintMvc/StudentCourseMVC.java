package SprintMvc;

import Lei.StudentCourse;
import MyBatis.StudentCourseDao;
import Tool.StudentCourseTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/StudentCourse")
public class StudentCourseMVC {
    @Autowired
    StudentCourseTool studentCourseTool;

    @RequestMapping("/queryStudentId")
    List<StudentCourse> queryStudentId(String studentId){
        return studentCourseTool.queryStudentId(studentId);
    }

    /**
     *
     *
     * 添加
     *
     *
     */
    @RequestMapping("/updateAdd")
    public String updateAdd(int studentId,String courseId,int scheduleId){
        try {
            return studentCourseTool.updateAdd(studentId, courseId, scheduleId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *          删除
     *
     */
    @RequestMapping("/updateDelete")
    public String updateDelete(Integer studentId,String courseId){
        try {
            return studentCourseTool.updateDelete(studentId,courseId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }
}
