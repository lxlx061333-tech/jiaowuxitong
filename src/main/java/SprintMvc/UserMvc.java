package SprintMvc;

import Lei.User;
import MyBatis.UserDao;
import Tool.UserTool;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/User")
public class UserMvc {
    @Autowired
    UserTool userTool;
    /**
     * 登录判断用户是否存在
     * @param user
     * @param password
     * @return
     */
    @RequestMapping("/denLu")
    public String[] denLu(String user , String password){
        return userTool.denLu(user,password);
    }

    @RequestMapping("/queryReferenceId")
    public User queryReferenceId(String referenceId){
        return userTool.queryReferenceId(referenceId);
    }

    @RequestMapping("/queryUsername")
    public int queryUsername(String username){
        return userTool.queryUsername(username);
    }

}
