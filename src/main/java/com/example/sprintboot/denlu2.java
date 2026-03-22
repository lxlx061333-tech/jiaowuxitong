//package com.example.sprintboot;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.Banner;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//import java.util.List;
//
//@Controller
//public class denlu2 {
//    @Autowired
//    private springmabatis mabatis;
//    @RequestMapping("/nihao2")
//    @ResponseBody
//    public String nihao(Model model){
//        List<Book> books = mabatis.requsetAll();
//        for (Book book : books) {
//            System.out.println(book);
//        }
//        return "niha33o";
//    }
//
//    @RequestMapping("/hello")
//    public String hello(){
//        return "nihao";
//    }
//}
