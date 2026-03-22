package Tool;

import Lei.Department;
import MyBatis.DepartmentDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Transactional
public class DepartmentTool {

    @Autowired
    DepartmentDao departmentDao;

    public List<Department> queryAllTool() {
        return departmentDao.queryAll();
    }

    public Department queryDepartmentId(int departmentId) {
        return departmentDao.queryId(departmentId);
    }

    public List<Department> queryNameAndId(String zhi) {
        Pattern pattern = Pattern.compile("^\\d+$");
        Matcher matcher = pattern.matcher(zhi);
        if(matcher.matches()){
            return departmentDao.queryIdMoHu(zhi);
        }else {
            return departmentDao.queryNameMoHu(zhi);
        }
    }

    public String updateAdd(String[] zhi) {
        if(departmentDao.updateAdd(zhi) != 0){
            return "yes";
        }
        return "no";
    }

    public String updateUpdate(String[] zhi, String departmentId) {
        if(departmentDao.updateUpdate(zhi,departmentId) != 0){
            return "yes";
        }
        return "no";
    }

    public String updateDelete(String departmentId) {
        if(departmentDao.updateDelete(departmentId) != 0){
            return "yes";
        }
        return "no";
    }
}
