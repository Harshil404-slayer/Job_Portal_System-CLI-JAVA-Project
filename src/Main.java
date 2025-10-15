import java.util.*;
import com.JobPortalSystem.User;
import com.JobPortalSystem.Job;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;


class Main{
    private ArrayList<Job> jobList = new ArrayList<>();
    private ArrayList<User> userList = new ArrayList<>();

    public static void main(String[] args) {
        Main system = new Main();
        system.loadData();
        system.menu();
        system.saveData();
    }

    //CLI Menu
    public void menu(){
        int choice=-1;
        Scanner prompt = new Scanner(System.in);


        do{
            System.out.println("||-------Job Portal-------||");
            System.out.println("1.Search Job");
            System.out.println("2.Post Job");
            System.out.println("3.View Jobs");
            System.out.println("4.Apply for Job");
            System.out.println("5.Register User");
            System.out.println("6.View Users");
            System.out.println("7.Exit");
            System.out.print("Enter you preference:-");

            String input = prompt.nextLine();
            try {
                choice= Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input,Try Again");
            }

            switch(choice) {
                case 1 -> searchJobs(prompt);
                case 2 -> postJob(prompt);
                case 3 -> viewJobs();
                case 4 -> applyForJob(prompt);
                case 5 -> userRegistration(prompt);
                case 6 -> viewUsers();
                case 7 -> System.out.println("Exiting....");
                default -> System.out.println("Invalid input,Try Again..");
            }
        }
        while(choice!=7);
        prompt.close();
    }

    //This method is for searching Jobs for users.
    private void searchJobs(Scanner sc){
        System.out.print("Enter Job title or Company to search:-");
        String search = sc.nextLine().toLowerCase();
        boolean found = false;

        for (Job job : jobList) {
            if(job.getJobTitle().toLowerCase().contains(search) || job.getCompany().toLowerCase().contains(search)){
                System.out.println(job);
                found = true;
            }
        }

        if(!found)System.out.println("No Jobs matching search criteria,Try Again");
    }

    //This method is for post job,each employer can post their job using UserId and other details.
    private void postJob(Scanner sc){
        System.out.print("Enter Employer User ID: ");
        String userId = sc.nextLine();
        User employer = getUserById(userId);
        if (employer == null || !employer.isEmployer()) {
            System.out.println("Employer not found or not authorized.");
            return;
        }
        System.out.print("Enter Job ID: ");
        String jobId = sc.nextLine();
        if (getJobById(jobId) != null){
            System.out.println("Duplicate Job ID.");
            return;
        }
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Company: ");
        String company = sc.nextLine();
        System.out.print("Enter Description: ");
        String desc = sc.nextLine();
        jobList.add(new Job(jobId, title, company, desc));
        System.out.println("Job posted successfully.");
    }

    // Method to view jobs
    private void viewJobs(){
        if (jobList.isEmpty()){
            System.out.println("No jobs available.");
        } else {
            for (Job job : jobList) System.out.println(job);
        }
    }

    //Method to apply for a job.
    private void applyForJob(Scanner sc){
        System.out.print("Enter Candidate User ID: ");
        String userId = sc.nextLine();
        User candidate = getUserById(userId);
        if (candidate == null || candidate.isEmployer()){
            System.out.println("Candidate not found or not authorized.");
            return;
        }
        System.out.print("Enter Job ID to apply: ");
        String jobId = sc.nextLine();
        Job job = getJobById(jobId);
        if (job == null){
            System.out.println("Job not found.");
            return;
        }
        // Here you could implement actual application persistence (to file)
        System.out.println("Application for job " + job.getJobTitle() + " submitted.");
    }

    //Method for registration by user and candidates.
    private void userRegistration(Scanner sc){
        System.out.print("Enter User ID: ");
        String userId = sc.nextLine();
        if (getUserById(userId) != null) {
            System.out.println("Duplicate User ID.");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Are you employer (y/n): ");
        boolean isEmployer = sc.nextLine().equalsIgnoreCase("y");
        userList.add(new User(userId, name, email, isEmployer));
        System.out.println("User registered successfully.");
    }

    //View user-candidate details.
    private void viewUsers(){
        if(userList.isEmpty()){
            System.out.println("No users registered.");
            return;
        }

        System.out.println("========All Users========");
        for(User user : userList){
            System.out.println(user);
        }

        System.out.println("\n========Candidates========");

        boolean candidate = false;
        for(User user : userList){
            if(!user.isEmployer()){
                System.out.println(user);
                candidate = true;
            }
        }
        if(!candidate){
            System.out.println("No Candidates Registered.");
        }
    }

    private void viewEmployers(){

    }


    //This method is for searching userId while posting a job/apply for a job.
    private User getUserById(String  userId){

        //loop will search userId and check whether it is employer or user.
        for (User user : userList) {
            if(user.getUserId().equals(userId)) return user;
        }
        return null;
    }

    private Job getJobById(String  jobId){
        for (Job job : jobList) {
            if(job.getJobId().equals(jobId)) return job;
        }
        return null;
    }

    @SuppressWarnings("unchecked")

    //This method is for load data.all saved data will load(User.dat/Job.dat) first then the execution starts.
    private void loadData(){
        try (ObjectInputStream inputJob = new ObjectInputStream(new FileInputStream("jobList.dat"));
             ObjectInputStream inputUser = new ObjectInputStream(new FileInputStream("userList.dat"))) {
            jobList = (ArrayList<Job>) inputJob.readObject();
            userList = (ArrayList<User>) inputUser.readObject();
            System.out.println("Loaded jobs: " + jobList.size() + ", users: " + userList.size());
        } catch (Exception e) {
            System.out.println("Data could not load: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }

    //This method is for searching jobId while posting a job/apply for a job.
    //After completing,this method will save the entered data to appropriate file(User.dat/Job.dat).
    private void saveData(){
        try (ObjectOutputStream outputJob = new ObjectOutputStream(new FileOutputStream("jobList.dat"));
             ObjectOutputStream outputUser = new ObjectOutputStream(new FileOutputStream("userList.dat"))) {
            outputJob.writeObject(jobList);
            outputUser.writeObject(userList);
            System.out.println("Saved jobs: " + jobList.size() + ", users: " + userList.size());
        } catch (Exception e) {
            System.out.println("Error on saving data: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }
}
