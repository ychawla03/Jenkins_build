package com.example.jenkins_cron_demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class CronJobService {
    
    public List<Map<String, String>> getSpringCronJobs(){
           
        List<Map<String, String>> list =
        new ArrayList<>();

        list.add(Map.of(
            "expression", "0/10 * * * * *", 
            "meaning", "Runs every 10 seconds"
        ));

        return list;
    }

    public List<Map<String, String>> getJenkinsCronJobs(){

        List<Map<String, String>> list =
        new ArrayList<>();

        list.add(Map.of(
            //minute hour day-of-month month day-of-week
            "expression", "* * * * *", 
            "meaning", "Runs every minute"
        ));

        return list;

    }
}
