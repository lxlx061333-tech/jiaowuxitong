package SprintMvc;


import Lei.Admin;
import Tool.AdminTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/Admin")
public class AdminMVC {
    @Autowired
    AdminTool adminTool;

    @RequestMapping("/queryAdminId")
    public Admin queryAdminId(String adminId){
        return adminTool.queryAdminId(adminId);
    }

    /**
     *
     *
     *          修改
     *
     */

    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi,String adminId){
        try {
            return adminTool.updateUpdate(zhi,adminId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }
}
