package Tool;

import Lei.Admin;
import MyBatis.AdminDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
public class AdminTool {
    @Autowired
    AdminDao adminDao;

    @Autowired
    UserTool userTool;

    public Admin queryAdminId(String adminId) {
        return adminDao.queryAdminId(adminId);
    }

    /**
     *
     *
     *      修改
     *
     *
     */

    public String updateUpdate(String[] zhi, String adminId) {
        if(adminDao.updateUpdate(zhi[0],adminId) != 0 && userTool.updateAdminUpdate(zhi[1],zhi[2],adminId) != 0){
            return "yes";
        }
        return "no";
    }
}
