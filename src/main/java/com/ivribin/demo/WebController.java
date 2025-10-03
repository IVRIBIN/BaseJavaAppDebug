package com.ivribin.demo;


import com.ivribin.demo.dao.entities.DbTable;
import com.ivribin.demo.dao.jdbc.DbTableJdbc;
import com.ivribin.demo.email.EmailSender;
import com.ivribin.demo.email.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;




@Controller
public class WebController {
    private EmailService emailService;
    private final EmailSender emailSender;
    @Autowired
    DbTableJdbc dbTableJdbc;
    DbTable dbTable;

    public WebController(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @GetMapping(value = "/page1")
    public String GoToPage1(Model model) {
        try {
            System.out.println("/page1");
            dbTableJdbc.Update();
            return "page1";
        }catch (Exception ex){
            System.out.println(ex);
            return "page1";
        }
    }

    @GetMapping(value = "/page2")
    public String GoToPage2(Model model) {
        try {
            emailSender.send("asd@sf.ru","asd@sf.ru");
            System.out.println("/page2");
            return "page2";
        }catch (Exception ex){
            System.out.println(ex);
            return "page2";
        }
    }

}
