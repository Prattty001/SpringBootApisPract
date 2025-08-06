package org.cfs.SpringbootPract.controllers;

import org.cfs.SpringbootPract.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Studentcon {

    @Autowired
    private StudentService studentService;
    @GetMapping("/wel")
    public  String fetchdatafromdb(){
//        return  "hello ji Welcome ji ....";
return  studentService.getstudentData();
    }
}
