package Tool;

import Lei.Major;
import MyBatis.MajorDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class MajorTool {
    @Autowired
    MajorDao majorDao;

    public List<Major> queryAll() {
        return majorDao.queryAll();
    }

    public List<Major> queryNameAndId(String zhi) {
        System.out.println(zhi);
        if(majorDao.queryIdMoHu(zhi).size() != 0){
            return majorDao.queryIdMoHu(zhi);
        }else if(majorDao.queryNameMoHu(zhi).size() != 0){
            return majorDao.queryNameMoHu(zhi);
        }
        return null;
    }

    public Major queryMajorId(String majorId) {
        return majorDao.queryMajorId(majorId);
    }

    /**
     *
     *
     * 添加
     *
     *
     */


    public String updateAdd(String[] zhi) {
        if(majorDao.updateAdd(zhi) != 0){
            return "yes";
        }
        return "no";
    }

    public String updateUpdate(String[] zhi, String majorId) {
        if(majorDao.updateUpdate(zhi,majorId) != 0){
            return "yes";
        }
        return "no";
    }

    public String updateDelete(String majorId) {
        if(majorDao.updateDelete(majorId) != 0){
            return "yes";
        }
        return "no";
    }
}
