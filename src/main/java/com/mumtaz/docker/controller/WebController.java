package com.mumtaz.docker.controller;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WebController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Dockerized Web Application Deployment");
        model.addAttribute("subtitle", "A Java web app containerized with Docker for reliable deployment.");
        return "index";
    }

    @GetMapping("/api/info")
    @ResponseBody
    public Map<String, String> info() {
        Map<String, String> response = new LinkedHashMap<>();
        response.put("project", "Dockerized Web Application Deployment");
        response.put("stack", "Docker, Linux, Java, HTML, CSS, Git");
        response.put("status", "Container ready");
        return response;
    }
}
