package SprintMvc;

import Lei.Teacher;
import Tool.TeacherTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/Teacher")
public class TeacherMVC {
    @Autowired
    TeacherTool teacherTool;
    @RequestMapping("/queryAll")
    public List<Teacher> queryAll(){
        try{
            return teacherTool.queryAllTool();
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @RequestMapping("/queryNameAndId")
    public List<Teacher> queryId(String zhi){
        try{
            return teacherTool.queryNameAndIdTool(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @RequestMapping("/queryTeacherId")
    public Teacher queryTeacherId(String teacherId){
        try{
            return teacherTool.queryTeacherId(teacherId);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    /**
     *
     *
     * 添加操作
     *
     *
     */

    @RequestMapping("/updateAdd")
    public String updateAdd(String[] zhi){
        try{
            return teacherTool.updateAdd(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }


    /**
     *
     *
     *
     * 修改操作
     *
     *
     *
     */
    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi,String teacherId){
        try{
            return teacherTool.updateUpdate(zhi, teacherId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }


    /**
     *
     *
     * 删除操作
     *
     *
     */
    @RequestMapping("/updateDelete")
    public String updateDelete(String teacherId){
        try {
            return teacherTool.updateDelete(teacherId);
        }catch (Exception e){
            return "no";
        }
    }
}
