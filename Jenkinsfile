pipeline {
    agent: any

    triggers: {
        //Jenkins cron job frmat - minute hour day-of-month month day-of-week
        //Runs every 5 mins
        cron("H/5 * * * *")
    }

    stages{
        stage{
            echo 'Building Spring Boot Project'
            bat 'mvn clean install'
        }
    }
}