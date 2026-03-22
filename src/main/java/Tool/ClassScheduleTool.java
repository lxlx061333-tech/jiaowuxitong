package Tool;

import Lei.ClassSchedule;
import MyBatis.ClassScheduleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class ClassScheduleTool {
    @Autowired
    ClassScheduleDao classScheduleDao;

    public List<ClassSchedule> queryAll() {
        return classScheduleDao.queryAll();
    }
}
