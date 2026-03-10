package com.upiiz.Practica1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginaController {
    @GetMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/html")
    public String html(){
        return "html";
    }

    @GetMapping("/head")
    public String head(){
        return "head";
    }

    @GetMapping("/body")
    public String body(){
        return "body";
    }

    @GetMapping("/p")
    public String p(){
        return "p";
    }

    @GetMapping("/h1h6")
    public String h1h6() {return "h1h6";}

    @GetMapping("/span")
    public String span(){
        return "span";
    }

    @GetMapping("/strong")
    public String strong(){
        return "strong";
    }

    @GetMapping("/em")
    public String em(){
        return "em";
    }

    @GetMapping("/a")
    public String a(){
        return "a";
    }

    @GetMapping("/img")
    public String img(){
        return "img";
    }

    @GetMapping("/ul")
    public String ul(){
        return "ul";
    }

    @GetMapping("/ol")
    public String ol(){
        return "ol";
    }

    @GetMapping("/li")
    public String li(){
        return "li";
    }

    @GetMapping("/table")
    public String table(){
        return "table";
    }

    @GetMapping("/tr")
    public String tr(){
        return "tr";
    }

    @GetMapping("/td")
    public String td(){
        return "td";
    }

    @GetMapping("/th")
    public String th(){
        return "th";
    }

    @GetMapping("/form")
    public String form(){return "form";}

    @GetMapping("/input")
    public String input(){
        return "input";
    }

    @GetMapping("/label")
    public String label() { return "label"; }

    @GetMapping("/button")
    public String button() { return "button";}

    @GetMapping("/select")
    public String select() { return "select";}

    @GetMapping("/audio")
    public String audio() { return "audio";}

    @GetMapping("/video")
    public String video() { return "video";}

    @GetMapping("/header")
    public String header() { return "header";}

    @GetMapping("/footer")
    public String footer() { return "footer";}

    @GetMapping("/section")
    public String section() { return "section";}

    @GetMapping("/article")
    public String article() { return "article";}

    @GetMapping("/nav")
    public String nav() { return "nav";}
}
