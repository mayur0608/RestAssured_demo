package Serialization;

import java.util.List;

public class ImplementationClass {

    public static void main(String[] args) {
        GetCourse gc=new GetCourse();

       String courseTitle =gc.getCourses().getWebAutomation().get(1).getCourseTitle();



     List<WebAutomation> webCourses=  gc.getCourses().getWebAutomation();

     for(int i=0;i<webCourses.size();i++){
         if(webCourses.get(i).getCourseTitle().equalsIgnoreCase("Mayur")){
             webCourses.get(i).getPrice();
         }
     }
    }
}
