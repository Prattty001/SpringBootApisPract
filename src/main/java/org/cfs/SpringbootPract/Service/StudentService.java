package org.cfs.SpringbootPract.Service;


import org.cfs.SpringbootPract.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;
public  String getstudentData(){
return  studentRepo.getstudentData();
}

}
