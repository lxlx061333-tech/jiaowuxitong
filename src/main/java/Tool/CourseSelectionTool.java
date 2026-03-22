package Tool;

import Lei.CourseSelection;
import MyBatis.CourseSelectionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Component
public class CourseSelectionTool {
    @Autowired
    CourseSelectionDao courseSelectionDao;

    /**
     * 查询选课表中的所有信息
     * @return
     */
    public List<CourseSelection> queryAll() {
        return courseSelectionDao.queryAll();
    }

    public CourseSelection queryScheduleId(int scheduleId) {
        return courseSelectionDao.queryScheduleId(scheduleId);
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

    public String updateUpdate(String[] zhi) {
        System.out.println("我没有进来");
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        format.setLenient(false);
        Date startTime;
        Date endTime;
        try {
            startTime = format.parse(zhi[0]);
            endTime = format.parse(zhi[1]);
        } catch (ParseException e) {
            return "no";
        }
        if(courseSelectionDao.updateUpdate(zhi,startTime,endTime) != 0 )
            return "yes";
        return "no";
    }



    /**
     *
     *
     * 添加
     *
     *
     */



    public String updateAdd(String[] zhi) {
        try{
            if(courseSelectionDao.queryAdd(zhi) != 0)
                return "yes";
            return "no";
        }catch (Exception e){
            return "no";
        }

    }


    /**
     *
     *
     * 删除
     *
     *
     *
     */
    public String updateDelete(int scheduleId) {
        if(courseSelectionDao.updateDelete(scheduleId) != 0){
            return "yes";
        }else {
            return "no";
        }
    }
}
