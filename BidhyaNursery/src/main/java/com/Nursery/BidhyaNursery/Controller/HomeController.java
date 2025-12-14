package com.Nursery.BidhyaNursery.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("Home")
    public String home(){
        return "html/Home";
    }

    @GetMapping("/OurServices")
    public String ourservices(){
        return "html/OurServices";
    }

    @GetMapping("/AboutUs")
    public String aboutus(){
        return "html/AboutUs";
    }

    @GetMapping("/Career")
    public String career(){
        return "html/Career";
    }

    @GetMapping("/Contact")
    public String contact(){
        return "html/Contact";
    }

    @GetMapping("/Login")
    public String login(){
        return "html/Login";
    }

    @GetMapping("/Blog")
    public String blog(){
        return "html/Blog";
    }

    @GetMapping("/BuyPlants")
    public String buyplants(){
        return "html/BuyPlants";
    }

    @GetMapping("/FAQ")
    public String faq(){
        return "html/FAQ";
    }

    @GetMapping("/Fruits")
    public String fruits(){
        return "html/Fruits";
    }

    @GetMapping("/Indoor")
    public String indoor(){
        return "html/Indoor";
    }

    @GetMapping("/Outdoor")
    public String outdoor(){
        return "html/Outdoor";
    }

    @GetMapping("/Policy")
    public String policy(){
        return "html/Policy";
    }

    @GetMapping("/Pots")
    public String pots(){
        return "html/Pots";
    }


    @GetMapping("/Rare")
    public String rare(){
        return "html/Rare";
    }

    @GetMapping("/TermsAndConditions")
    public String termsAndConditions(){
        return "html/TermsAndConditions";
    }

    @GetMapping("/TreeInstallation")
    public String treeinstallation(){
        return "html/TreeInstallation";
    }

    @GetMapping("/AddPlants")
    public String addplants(){
        return "html/AddPlants";
    }

    @GetMapping("/Cart")
    public String cart(){
        return "html/Cart";
    }
}
