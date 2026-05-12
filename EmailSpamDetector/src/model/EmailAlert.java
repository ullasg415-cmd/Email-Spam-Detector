package model;

public class EmailAlert implements Comparable<EmailAlert> {

    private String emailId;
    private String alertType;
    private String content;

    // Constructor
    public EmailAlert(String emailId, String fullMessage) {

        this.emailId = emailId;

        parseMessage(fullMessage);
    }

    // Extract type using substring()
    private void parseMessage(String msg) {

        int colonIndex = msg.indexOf(":");

        if (colonIndex != -1) {

            this.alertType =
                    msg.substring(0, colonIndex).trim();

            this.content =
                    msg.substring(colonIndex + 1).trim();

        } else {

            this.alertType = "UNKNOWN";

            this.content = msg;
        }
    }

    // Getters
    public String getEmailId() {
        return emailId;
    }

    public String getAlertType() {
        return alertType;
    }

    public String getContent() {
        return content;
    }

    // StringBuffer formatting
    public String getFormattedAlert() {

        StringBuffer sb = new StringBuffer();

        sb.append("[")
                .append(alertType.toUpperCase())
                .append("] ")
                .append(emailId)
                .append(" -> ")
                .append(content);

        return sb.toString();
    }

    // Sorting
    @Override
    public int compareTo(EmailAlert other) {

        return this.alertType
                .compareToIgnoreCase(other.alertType);
    }

    // toString()
    @Override
    public String toString() {

        return getFormattedAlert();
    }
}