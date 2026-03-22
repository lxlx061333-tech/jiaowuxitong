package Tool;

import Lei.Student;
import MyBatis.StudentDao;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Transactional
public class StudentTool {
    @Autowired
    StudentDao studentDao;

    @Autowired
    UserTool userTool;

    public List<Student> queryAllTool(){
        return studentDao.queryAll();
    }

    public List<Student> queryNameAndIdTool(String zhi){
        Pattern pattern = Pattern.compile("^\\d+$");
        Matcher matcher = pattern.matcher(zhi);
        if(zhi.equals("")){
            return null;
        }else if(matcher.matches()){
            if(studentDao.queryIdMoHu(Integer.valueOf(zhi)).size() == 0)
                return null;
            return studentDao.queryIdMoHu(Integer.valueOf(zhi));
        }else {
            if(studentDao.queryNameMoHu(zhi).size() != 0)
                return studentDao.queryNameMoHu(zhi);
            return null;
        }
    }

//    public List<Student> queryStudentAndNameAndId(Integer studentId, String zhi) {
//        Pattern pattern = Pattern.compile("^\\d+$");
//        Matcher matcher = pattern.matcher(zhi);
//        if(zhi.equals("")){
//            return null;
//        }else if(matcher.matches()){
//            if(studentDao.queryStudentAndIdMoHu(Integer.valueOf(zhi),studentId).size() == 0)
//                return null;
//            return studentDao.queryStudentAndIdMoHu(Integer.valueOf(zhi),studentId);
//        }else {
//            if(studentDao.queryStudentAndNameMoHu(zhi,studentId).size() != 0)
//                return studentDao.queryStudentAndNameMoHu(zhi,studentId);
//            return null;
//        }
//        return studentDao.queryStudentAndNameAndId(studentId,zhi);
//    }

    public List<Student> queryGradeLevel(String zhi) {
        return studentDao.queryGradeLevel(zhi);
    }
    public List<Student> queryStudentIdGradeLevel(String zhi, Integer studentId) {
        return studentDao.queryStudentIdGradeLevel(zhi,studentId);
    }


    public List<Student> queryNameAndCourseScheduleNameTool(String zhi) {
        if(zhi.equals("")){
            return null;
        }
            if(studentDao.queryNameAndCourseScheduleName(zhi).size() != 0)
                return studentDao.queryNameAndCourseScheduleName(zhi);
            return null;
    }

    public Student queryStudentId(String studentId) {
        System.out.println(studentId);
        if(studentId.equals(""))
            return null;
        return studentDao.queryId(Integer.valueOf(studentId));
    }


    /**
     *
     *
     * 添加
     *
     */
    public String updateAdd(String[] zhi) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date parse;
        Date parse2;
        String username = zhi[11];
        String password = zhi[12];
        String studentId = zhi[0];
        zhi[3] = zhi[3].replaceAll("/","-");
        zhi[8] = zhi[8].replaceAll("/","-");
        try {
            parse = simpleDateFormat.parse(zhi[3]);
            parse2 = simpleDateFormat.parse(zhi[8]);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        if(studentDao.updateAdd(zhi,parse,parse2) != 0 && userTool.updateStudentAdd(username,password,studentId) != 0){
            return "yes";
        }else {
            return "no";
        }
    }


    /**
     *
     *
     *
     * 修改
     *
     *
     *
     */
    public String updateUpdate(String[] zhi, String studentId) {
        try{
            if (studentDao.updateUpdate(zhi, studentId) != 0 && userTool.updateStudentUpdate(zhi[11], zhi[12], studentId) != 0) {
                return "yes";
            }
            return "no";
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *删除
     *
     *
     *
     */

    public String updateDelete(String studentId) {
        if(studentDao.updateDelete(studentId) != 0)
            return "yes";
        return "no";
    }

    public int queryId(String studentId) {
        if(studentDao.queryId(Integer.valueOf(studentId)) != null){
            return 1;
        }
        return 0;
    }



}
