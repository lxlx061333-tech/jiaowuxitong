package SprintMvc;

import Lei.Major;
import Tool.MajorTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/Major")
public class MajorMVC {
    @Autowired
    MajorTool majorTool;

    @RequestMapping("/queryAll")
    public List<Major> queryAll(){
        return majorTool.queryAll();
    }

    @RequestMapping("/queryNameAndId")
    public List<Major> queryNameAndId(String zhi){
            return majorTool.queryNameAndId(zhi);
    }

    @RequestMapping("/queryMajorId")
    public Major queryMajorId(String majorId){
        return majorTool.queryMajorId(majorId);
    }


    /**
     *
     *
     *          添加
     *
     */
    @RequestMapping("/updateAdd")
    public String updateAdd(String[] zhi){
        try {
            return majorTool.updateAdd(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *     修改
     *
     */
    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi,String majorId){
        try {
            return majorTool.updateUpdate(zhi,majorId);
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
     *
     */
    @RequestMapping("/updateDelete")
    public String updateDelete(String majorId){
        try {
            return majorTool.updateDelete(majorId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }
}
