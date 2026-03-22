package SprintMvc;

import Lei.Department;
import Tool.DepartmentTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/Department")
public class DepartmentMVC {
    @Autowired
    DepartmentTool departmentTool;

    @RequestMapping("/queryAll")
    public List<Department> queryAll(){
        return departmentTool.queryAllTool();
    }

    @RequestMapping("/queryDepartmentId")
    public Department queryDepartmentId(int departmentId){
        return departmentTool.queryDepartmentId(departmentId);
    }

    @RequestMapping("/queryNameAndId")
    public List<Department> queryNameAndId(String zhi){
        return departmentTool.queryNameAndId(zhi);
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
            return departmentTool.updateAdd(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *      修改
     *
     *
     */
    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi,String departmentId){
        try {
            return departmentTool.updateUpdate(zhi,departmentId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *      删除
     *
     *
     */
    @RequestMapping("/updateDelete")
    public String updateDelete(String departmentId){
        try {
            return departmentTool.updateDelete(departmentId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }
}
