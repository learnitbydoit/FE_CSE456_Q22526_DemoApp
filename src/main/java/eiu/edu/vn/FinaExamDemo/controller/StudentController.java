package eiu.edu.vn.FinaExamDemo.controller;

import eiu.edu.vn.FinaExamDemo.model.Major;
import eiu.edu.vn.FinaExamDemo.model.Student;
import eiu.edu.vn.FinaExamDemo.model.User;
import eiu.edu.vn.FinaExamDemo.service.MajorService;
import eiu.edu.vn.FinaExamDemo.service.StudentService;
import eiu.edu.vn.FinaExamDemo.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

/* UI (V) <--> Controller (C) [Đang ở đây] <-> Service <--> Repo <--> Model(M) <--> Spring Data JPA <--> MySQL DB*/
@Controller
public class StudentController {
    @Autowired
    StudentService studentService;

    @Autowired
    private MajorService majorService;

    @GetMapping("/students")
    /* Các việc cần làm:
     * Kiểm tra coi có ses user không => không có => đá về login
     * Kiểm tra coi keywork search có hôn => có => mang keyword đi tìm trong db
     * lấy danh sách trong db => Springboot model => thymeleaf*/
    public String students(Model model, HttpSession ses, @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        if (ses.getAttribute("user") == null) {
            return "redirect:/login";
        }

        List<Student> studentList;

        if (!keyword.isBlank()) {
            studentList = studentService.getStudentByName(keyword);
            System.out.println("Keyword: " + keyword);
        } else {
            studentList = studentService.getAllStudent();
        }

        //gởi danh sách student qua giao diện html
        model.addAttribute("students", studentList);
        return "student-list";
    }

    /* Xử lý logic thêm mới student khi admin hay staff bấm vào link "Add new"
     * #1. Hiển thị trang form-student
     * #2. Sau khi người dùng nhập thông tin => bấm Add/Save (Submit):
     * #2.1. Kiểm tra dữ liệu nhập (Xài pp Bean validation)
     *   2.1.1. Nếu có lỗi ở thông tin nào thì quay lại chính trang form + tb lỗi
     *   2.1.2. Nếu dữ liệu hoàn toàn đúng thì:
     *       2.1.2.1. Ghi xuống database
     *       2.1.2.2. Quay lại trang student-list với dữ liệu đã cập nhật.*/

    //#1 Hiển thị trang form
    @GetMapping("student/add")
    public String addStudent(Model model, HttpSession ses, RedirectAttributes redAttr) {
        User loggedUser = (User) ses.getAttribute("user");
        //Nếu chưa login mà gõ thẳng url /student/add là bị đá về login + lỗi.
        if (ses.getAttribute("user") == null) {
            redAttr.addFlashAttribute("errLogin", "You are not logged in.");
            return "redirect:/login";
        }
        //Login mà không phải admin hoặc staff thì cũng bị đá về login + lỗi
        //Để tránh người không có quyền gõ trực tiếp url có thể làm được việc này (add)
        System.out.println("Role: " + loggedUser.getRole());
        if (loggedUser.getRole() != 1 && loggedUser.getRole() != 2) {
            redAttr.addFlashAttribute("errLogin", "You are not authorized to access this page.");
            return "redirect:/login";
        }
        //Khi đẩy qua student-form thì gửi kèm danh sách major để làm combobox chọn.
        List<Major> majorList = majorService.getAllMajor();
        model.addAttribute("majors", majorList);

        //Tạo mới một obj student rỗng để đẩy qua form làm object mapping
        Student student = new Student();
        model.addAttribute("student", student);

        //Vì form là dùng chung cho edit và add nên có biến cờ hiệu để thymeleaf biết mà xử lý
        model.addAttribute("formMode", "add");

        return "student-form";
    }

    // #2. Sau khi người dùng nhập thông tin => bấm Add/Save (Submit):
    @PostMapping("/student/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult, HttpSession ses, RedirectAttributes redAttr, @RequestParam("formMode") String formMode, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("errStudent", "Please correct the errors.");
            model.addAttribute("student", student);
            model.addAttribute("formMode", formMode);
            model.addAttribute("majors", majorService.getAllMajor());
            return "student-form";
        }
        //Kiểm tra dữ liệu có trùng khóa chính không
        if (formMode.equals("add")) {
            if (studentService.checkExistsStudentById(student.getId())) {
                //Thông báo lỗi và quay lại trang form.
                model.addAttribute("errAddStudent", "Student ID already exists.");
                model.addAttribute("student", student);
                model.addAttribute("formMode", "add");
                return "student-form";
            }
            //TODO: HÔM TRƯỚC LỖI KO UPDATE ĐƯỢC LÀ DO BỎ ĐOẠN NÀY TRONG IF MODE = ADD! LOL
            /*System.out.println("\n formMode: " + formMode);
            //Nếu xuống được đây thì lưu
            studentService.saveStudent(student);
            redAttr.addFlashAttribute("message", "Student added successfully.");*/
        }
        //TODO: MANG RA NGOÀI
        System.out.println("\n formMode: " + formMode);
        //Nếu xuống được đây thì lưu
        studentService.saveStudent(student);
        redAttr.addFlashAttribute("message", "Student added successfully.");

        return "redirect:/students";
    }

    /* Sửa thông tin sinh viên:
     * #1: bấm vào link edit: chuyển qua form
     * #2: Sau khi sửa form -> submit: Kiểm tra + lưu*/
    @GetMapping("/student/edit/{id}")
    public String editStudent(@PathVariable("id") String id, Model model, HttpSession ses, RedirectAttributes redAttr) {
        User loggedUser = (User) ses.getAttribute("user");
        //Nếu chưa login mà gõ thẳng url /student/edit/id là bị đá về login + lỗi.
        if (ses.getAttribute("user") == null) {
            redAttr.addFlashAttribute("errLogin", "You are not logged in.");
            return "redirect:/login";
        }
        //Login mà không phải admin hoặc staff thì cũng bị đá về login + lỗi
        //Để tránh người không có quyền gõ trực tiếp url có thể làm được việc này (add)
        System.out.println("Role: " + loggedUser.getRole());
        if (loggedUser.getRole() != 1 && loggedUser.getRole() != 2) {
            redAttr.addFlashAttribute("errLogin", "You are not authorized to access this page.");
            return "redirect:/login";
        }

        Student foundStudent = studentService.getStudentById(id);
        model.addAttribute("student", foundStudent);
        model.addAttribute("formMode", "edit");
        model.addAttribute("majors", majorService.getAllMajor());
        return "student-form"; //file html
    }

    @GetMapping({"/", "/login"})
    public String login() {

        return "login";
    }


    @GetMapping("student/delete/{id}")
    public String deleteStudent(@PathVariable("id") String id, HttpSession ses, RedirectAttributes redAttr) {
        User loggedUser = (User) ses.getAttribute("user");
        //Nếu chưa login mà gõ thẳng url /student/delete/id là bị đá về login + lỗi.
        if (ses.getAttribute("user") == null) {
            redAttr.addFlashAttribute("errLogin", "You are not logged in.");
            return "redirect:/login";
        }
        //Login mà không phải admin hoặc staff thì cũng bị đá về login + lỗi
        //Để tránh người không có quyền gõ trực tiếp url có thể làm được việc này (add)
        System.out.println("Role: " + loggedUser.getRole());
        if (loggedUser.getRole() != 1 && loggedUser.getRole() != 2) {
            redAttr.addFlashAttribute("errLogin", "You are not authorized to access this page.");
            return "redirect:/login";
        }
        studentService.removeStudentById(id);

        return "redirect:/students";
    }

    @GetMapping("/logout")
    public String doLogout(HttpSession ses) {
        ses.setAttribute("user", null);
        return "redirect:/login";
    }
}
