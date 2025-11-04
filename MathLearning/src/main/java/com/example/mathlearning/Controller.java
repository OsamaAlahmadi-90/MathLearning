package com.example.mathlearning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/Math/per")
    public String per(){
        return "To get percentege of something, Use the formula: percentage/100 = partial number/Whole number.";
    }

    @GetMapping("/Math/Algebra/Identities/id1")
    public String id1(){
        return "(a+b)^2 of numbers, Use the formula: a^2 + 2ab +b^2";
    }
    @GetMapping("/Math/Algebra/Identities/id2")
    public String id2(){
        return "(a-b)^2 of numbers, Use the formula: a^2 - 2ab +b^2";
    }
    @GetMapping("/Math/Geometry/Square/Area")
    public String sArea(){
        return " Square's Area = a^2 ";
    }
    @GetMapping("/Math/Geometry/Square/Perimeter")
    public String SPer(){
        return "Square's Perimeter =4a ";
    }
    @GetMapping("/Math/Geometry/Circle/Area")
    public String cArea(){
        return "Circle ara = PI * Radius";
    }
    @GetMapping("/Math/Geometry/Circle/Circumference")
    public String cCircumference(){
        return "Circle Circumference = 2* PI * Radius";
    }
    @GetMapping("/Math/Geometry/Rectangle/Area")
    public String rArea(){
        return "Rectangles's Area is length * width ";
    }
    @GetMapping("/Math/Geometry/Rectangle/Perimeter")
    public String rPer(){
        return "Rectangles's Perimeter is 2(length + width) ";
    }
    @GetMapping("/Math/Trigonometry/Sine")
    public String Trigonometry(){
        return "Sine (sin) = Opposite / Hypotenuse";
    }



}
