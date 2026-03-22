package SprintMvc;


import Lei.CourseSchedule;
import Lei.CourseSelection;
import Tool.CourseScheduleTool;
import ch.qos.logback.core.encoder.EchoEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/CourseSchedule")
public class CourseScheduleMVC {
    @Autowired
    CourseScheduleTool courseScheduleTool;
    @RequestMapping("/queryAll")
    public List<CourseSchedule> queryAll(){
        return courseScheduleTool.queryAllTool();
    }

    /**
     * 根据id和名字模糊查询
     * @param zhi
     * @return
     */
    @RequestMapping("/queryNameAndId")
    public List<CourseSchedule> queryId(String zhi){
        return courseScheduleTool.queryNameAndIdTool(zhi);
    }

    @RequestMapping("/queryScheduleId")
    public CourseSchedule queryScheduleId(int scheduleId){
        return courseScheduleTool.queryScheduleId(scheduleId);
    }

    @RequestMapping("/queryIdAndCourseSelectionStatusMoHu")
    public List<CourseSchedule> queryIdAndCourseSelectionStatusMoHu(String zhi){
        return courseScheduleTool.queryIdAndCourseSelectionStatusMoHu(zhi);
    }

    @RequestMapping("/queryTeacherId")
    public List<CourseSchedule> queryTeacherId(String teacherId){
        return courseScheduleTool.queryTeacherId(teacherId);
    }

    @RequestMapping("/queryStudentId")
    public List<CourseSchedule> queryStudentId(int studentId){
        return courseScheduleTool.queryStudentId(studentId);
    }

    @RequestMapping("/queryStudentAndNameAndId")
    public List<CourseSchedule> queryStudentAndNameAndId(int studentId,String zhi){
        return courseScheduleTool.queryStudentAndNameAndId(studentId,zhi);
    }

    @RequestMapping("/queryNotSelectionAll")
    public List<CourseSchedule> queryNotSelectionAll(){
        return courseScheduleTool.queryNotSelectionAll();
    }

    @RequestMapping("/queryInSelectionAll")
    public List<CourseSchedule> queryInSelectionAll(){
        return courseScheduleTool.queryInSelectionAll();
    }


    @RequestMapping("/queryNameAndIdAndNotSelectionMoHu")
    public List<CourseSchedule> queryNameAndIdAndNotSelectionMoHu(String zhi){
        return courseScheduleTool.queryNameAndIdAndNotSelectionMoHu(zhi);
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
        try {
            return courseScheduleTool.updateAdd(zhi);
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
    public String updateUpdate(String[] zhi,int scheduleId){
        try {
            return courseScheduleTool.updateUpdate(zhi, scheduleId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *
     * 删除
     *
     *
     */

    @RequestMapping("/updateDelete")
    public String updateDelete(int scheduleId){
        try{
            return courseScheduleTool.updateDelete(scheduleId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

}
