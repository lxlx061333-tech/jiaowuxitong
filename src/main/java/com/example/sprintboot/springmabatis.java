package com.example.sprintboot;

import Lei.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface springmabatis {
    @Select("select * from book")
     List<Student> requsetAll();
}
