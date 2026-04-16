package com.example.jenkins_cron_demo.scheduler;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CronJobs {
    //second minute hour day-of-month month day-of-week
    @Scheduled(cron="0/10 * * * * *")
    public void runEvery10Seconds(){
        System.out.println("Job-1 - Runs every 10 seconds---" + LocalDateTime.now());
    }

    @Scheduled(cron="0 * * * * *")
    public void runEveryMinute(){
        System.out.println("Job-2 runs every minute---"+ LocalDateTime.now());
    }

    @Scheduled(cron="0 0 10 * * *")
    public void runDailyAt10AM(){
        System.out.println("Job-3 run everyday at 10AM---"+ LocalDateTime.now());
    }

    @Scheduled(cron="0 15 10 * * *")
    public void runEveryDayAt10AM(){
        System.out.println("Job-4 run everyday at 10:15AM---"+ LocalDateTime.now());
    }

    @Scheduled(cron="0 * 9 * * MON")
    public void runEveryMondayAt9AM(){
        System.out.println("Job-5 run every monday 9:15AM---"+ LocalDateTime.now());
    }

    @Scheduled(cron="0 0 0 1 * *")
    public void runsFirstDayOfEveryMonth(){
        System.out.println("Job-6 run first day of every month---"+ LocalDateTime.now());
    }

    @Scheduled(cron="0 0 18 * * MON-FRI")
    public void runsWeekDaysAt6PM(){
        System.out.println("Job-7 runs weekdays At 6PM---"+ LocalDateTime.now());
    }

    @Scheduled(cron="0 */5 * * * *")
    public void runsEvery5Minutes(){
        System.out.println("Job-8 runs every 5 Minutes---"+ LocalDateTime.now());
    }

    @Scheduled(cron="0 30 * * * *")
    public void runsHourlyAtMinute30(){
        System.out.println("Job-9 runs every hour At Minute30---"+ LocalDateTime.now());
    }


}
