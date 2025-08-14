package net._coderboy.controller;

import net._coderboy.bean.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {


    //http://localhost:8081/student
    @GetMapping("/student")
    public Student getStudent(){
        Student student = new Student("Guddu",1,"Kumar") ;
        return student ;
    }

    @GetMapping("/list-students")
    public List<Student> getList(){
        List<Student> list = new ArrayList<>() ;
        list.add(new Student("Sachin",2,"Kumar")) ;
        list.add(new Student("Manu",3,"Kumar")) ;
        list.add(new Student("Kumar",4,"Kumar")) ;
        list.add(new Student("Sanu",5,"Kumar")) ;
        list.add(new Student("Chirag",6,"Kumar")) ;
        list.add(new Student("Saroj",7,"Kumar")) ;
        return list ;
    }


    /*
    * Spring boot rest api with path variable
    * {id} - URI template variable
    * http://localhost:8081/students/1
    * */

    @GetMapping("/students/{id}")
    public Student studentPathVariable(@PathVariable int id) {
        return new Student("Rohit",id,"ChadarMor") ;
    }

    /*
    * Access the url: http://localhost:8081/students/2/Sachin/Kumar
    * */
    @GetMapping("/students/{id}/{firstName}/{lastName}")
    public Student getFullStudent(@PathVariable("id") int id,@PathVariable("firstName") String firstName,@PathVariable("lastName") String lastName) {
        return new Student(firstName,id,lastName) ;
    }


    /*
    * Accessing the value from the request params
    * url: http://localhost:8081
    *
    * */
    @GetMapping("/StudentId")
    public Student getFromRequestParams(@RequestParam("id") int id){
        return new Student("Sehnaz",id,"Ali") ;
    }

    @GetMapping("/Student")
    public Student getFromRequestParam(@RequestParam("id") int id, @RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName) {
        return new Student(firstName,id,lastName) ;
    }

    @GetMapping("/idGenerator/{val}")
    public List<Integer> generateInteger(@PathVariable int val) {
        List<Integer> res = new ArrayList<>() ;
        for(int i = 0 ; i<val ; i++) {
            res.add(i+1) ;
        }

        return res ;
    }
}
