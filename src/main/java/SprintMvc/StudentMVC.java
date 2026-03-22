package SprintMvc;

import Lei.Student;
import Tool.StudentTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@ResponseBody
@Controller
@CrossOrigin(origins = "*")
@RequestMapping("/Student")
public class StudentMVC {
    @Autowired
    StudentTool studentTool;

    /**
     * 返回所有的学生
     * @return
     */
    @RequestMapping("/queryAll")
    public List<Student> queryAll(){
        return studentTool.queryAllTool();
    }

    /**
     * 返回根据名字或者studentId查找的学生
     * @param zhi
     * @return
     */
    @RequestMapping("/queryNameAndId")
    public List<Student> queryNameAndId(String zhi){
        if(zhi.equals("优秀") || zhi.equals("良好") ||
                zhi.equals("一般") || zhi.equals("及格") || zhi.equals("不及格")
                    || zhi.equals("待考试")
        ){
            return studentTool.queryGradeLevel(zhi);
        }else if(studentTool.queryNameAndIdTool(zhi) == null){
            if(studentTool.queryNameAndCourseScheduleNameTool(zhi) != null){
                return studentTool.queryNameAndCourseScheduleNameTool(zhi);
            }else {
                return null;
            }
        }else {
            return studentTool.queryNameAndIdTool(zhi);
        }
    }

    @RequestMapping("/queryStudentAndNameAndId")
    public List<Student> queryStudentAndNameAndId(Integer studentId,String zhi){
        List<Student> list = queryNameAndId(zhi);
        List<Student> k = new ArrayList<>();
        for (Student student : list) {
            if(student.getStudentId().equals(String.valueOf(studentId))){
                k.add(student);
            }
        }
        return k;
    }

    @RequestMapping("/queryId")
    public int queryId(String studentId){
        return studentTool.queryId(studentId);
    }

    @RequestMapping("/queryStudentId")
    public Student queryStudentId(String studentId){
        return studentTool.queryStudentId(studentId);
    }



    /**
     *
     *
     * 添加
     *
     *
     */
    @RequestMapping("/updateAdd")
    public String updateAdd(String[] zhi){
        try{
            return studentTool.updateAdd(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     * 修改
     *
     *
     */
    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi,String studentId){
        try{
            return studentTool.updateUpdate(zhi, studentId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     * 删除
     *
     */
    @RequestMapping("/updateDelete")
    public String updateDelete(String studentId){
        try{
            return studentTool.updateDelete(studentId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }
}
