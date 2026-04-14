package model;

public class Application {

    private int appId;
    private int userId;
    private int jobId;
    private String resumeText;

    // 🔹 Default Constructor
    public Application() {}

    // 🔹 Parameterized Constructor
    public Application(int appId, int userId, int jobId, String resumeText) {
        this.appId = appId;
        this.userId = userId;
        this.jobId = jobId;
        this.resumeText = resumeText;
    }

    // 🔹 Getters and Setters

    public int getAppId() {
        return appId;
    }

    public void setAppId(int appId) {
        this.appId = appId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public String getResumeText() {
        return resumeText;
    }

    public void setResumeText(String resumeText) {
        this.resumeText = resumeText;
    }
}