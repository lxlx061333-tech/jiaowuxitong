package Tool;

import Lei.Teacher;
import MyBatis.TeacherDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Transactional
public class TeacherTool {
    @Autowired
    TeacherDao teacherDao;
    @Autowired
    UserTool userTool;
    public List<Teacher> queryAllTool(){
        return teacherDao.queryAll();
    }

    public List<Teacher> queryNameAndIdTool(String zhi){
        Pattern pattern = Pattern.compile("^T\\d+$");
        Matcher matcher = pattern.matcher(zhi);
        System.out.println(zhi);
        if(zhi.equals("")){
            return null;
        }else if(matcher.matches()){
            if(teacherDao.queryIdMoHu(zhi).size() != 0)
                return teacherDao.queryIdMoHu(zhi);
            return null;
        }else {
            if(teacherDao.queryNameMoHu(zhi).size() != 0)
                return teacherDao.queryNameMoHu(zhi);
            return  null;
        }
    }


    /**
     *
     *
     *      添加
     *
     *
     */
    public String updateAdd(String[] zhi) {
        try{
            if (teacherDao.updateAdd(zhi) != 0 && userTool.updateTeacherAdd(zhi[7], zhi[8], zhi[0]) != 0) {
                return "yes";
            } else {
                return "no";
            }
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    public String updateUpdate(String[] zhi, String teacherId) {
        try{
            System.out.println(teacherId);
            if(teacherDao.updateUpdate(zhi,teacherId) != 0 && userTool.updateTeacherUpdate(zhi[7],zhi[8],teacherId) != 0){
                return "yes";
            }
            return "no";
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }

    }

    public Teacher queryTeacherId(String teacherId) {
        return teacherDao.queryTeacherId(teacherId);
    }

    public String updateDelete(String teacherId) {
        try{
            if (teacherDao.updateDelete(teacherId) != 0) {
                return "yes";
            }
            return "no";
        }catch (Exception e){
            e.printStackTrace();
            return"no";
        }
    }
}
