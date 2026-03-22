package SprintMvc;

import Lei.ClassSchedule;
import Tool.ClassScheduleTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/ClassSchedule")
public class ClassScheduleMVC {
    @Autowired
    ClassScheduleTool classScheduleTool;

    @RequestMapping("/queryAll")
    public List<ClassSchedule> queryAll(){
        return classScheduleTool.queryAll();
    }

}
