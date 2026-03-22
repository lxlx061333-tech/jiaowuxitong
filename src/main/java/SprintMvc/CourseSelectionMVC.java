package SprintMvc;

import Lei.CourseSelection;
import Tool.CourseSelectionTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/CourseSelection")
public class CourseSelectionMVC {
    @Autowired
    CourseSelectionTool courseSelectionTool;

    @RequestMapping("/queryAll")
    public List<CourseSelection> queryAll(){
        System.out.println("asdfasf我撒发");
        return  courseSelectionTool.queryAll();
    }

    @RequestMapping("/queryScheduleId")
    public CourseSelection queryScheduleId(int scheduleId){
        return courseSelectionTool.queryScheduleId(scheduleId);
    }

    /**
     *
     * 更新  update
     * @param zhi
     * @return
     */

    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi){
        try{
            return courseSelectionTool.updateUpdate(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }


    /**
     *
     *
     * 添加操作
     *
     */
    @RequestMapping("/updateAdd")
    public String updateAdd(String[] zhi){
        try {
            return courseSelectionTool.updateAdd(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }


    /**
     *
     *
     *
     * 删除操作
     *
     *
     */
    @RequestMapping("/updateDelete")
    public String updateDelete(int scheduleId){
        try {
            return courseSelectionTool.updateDelete(scheduleId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

}
