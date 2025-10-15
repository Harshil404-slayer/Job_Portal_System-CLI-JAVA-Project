package com.JobPortalSystem;
import java.io.Serializable;

public class Job implements Serializable{

    private String jobId,jobTitle,company,description;

    //Constructor to initialize values.
    public Job(String jobId,String jobTitle,String company,String description){
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.company = company;
        this.description = description;
    }

    //All methods are returning the data.this will help to search smoothly.
    public String getJobId(){return jobId;}
    public String getJobTitle(){return jobTitle;}
    public String getCompany(){return company;}
    public String getDescription(){return description;}

    @Override
    //This method is for displaying the Job data.
    public String toString(){
        System.out.println("===========================\n");
        return "Job ID: " + jobId + "\n Title: " + jobTitle + "\n Company: " + company + "\n Description: " + description + "\n";
    }
}

