package eiu.edu.vn.FinaExamDemo.service;

import eiu.edu.vn.FinaExamDemo.model.Major;
import eiu.edu.vn.FinaExamDemo.repository.MajorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MajorService {
    @Autowired
    MajorRepo majorRepo;

    //Lấy tất cả các major
    public List<Major> getAllMajor(){
        return majorRepo.findAll();
    }
    //Lưu major
    public void saveMajor(Major major){
        majorRepo.save(major);
    }
}
