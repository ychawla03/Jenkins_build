package com.example.jenkins_cron_demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.jenkins_cron_demo.service.CronJobService;

@RestController
public class CronController {
    private final CronJobService cronJobService;

    public CronController(CronJobService cronJobService){
        this.cronJobService = cronJobService;
    }

    @GetMapping("/spring-cron-example")
    public List<Map<String, String>> getSpringCronExample(){
        return cronJobService.getSpringCronJobs();
    }

    @GetMapping("/jenkin-cron-example")
    public List<Map<String, String>> getJenkinCronExample(){
        return cronJobService.getJenkinsCronJobs();
    }
}
