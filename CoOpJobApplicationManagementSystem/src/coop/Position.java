package coop;

import java.time.LocalDate;

public class Position {
    private String jobTitle;
    private String companyName;
    private LocalDate applicationDate;
    private boolean replied;
    private boolean hired;
    private boolean followUpEmailSent;

    public Position(String jobTitle, String companyName, LocalDate applicationDate,
                    boolean replied, boolean hired, boolean followUpEmailSent) {
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.applicationDate = applicationDate;
        this.replied = replied;
        this.hired = hired;
        this.followUpEmailSent = followUpEmailSent;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public boolean isReplied() {
        return replied;
    }

    public boolean isHired() {
        return hired;
    }

    public boolean isFollowUpEmailSent() {
        return followUpEmailSent;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    public void setReplied(boolean replied) {
        this.replied = replied;
    }

    public void setHired(boolean hired) {
        this.hired = hired;
    }

    public void setFollowUpEmailSent(boolean followUpEmailSent) {
        this.followUpEmailSent = followUpEmailSent;
    }

    public void displayPosition(int index) {
        System.out.println(
                "Position #" + index
                + " | Job Title: " + jobTitle
                + " | Company Name: " + companyName
                + " | Application Date: " + applicationDate
                + " | Replied: " + (replied ? "Yes" : "No")
                + " | Hired: " + (hired ? "Yes" : "No")
                + " | Follow-up Email Sent: " + (followUpEmailSent ? "Yes" : "No")
        );
    }

    public String toCSV() {
        return jobTitle + "," + companyName + "," + applicationDate + ","
                + (replied ? "Yes" : "No") + ","
                + (hired ? "Yes" : "No") + ","
                + (followUpEmailSent ? "Yes" : "No");
    }
}