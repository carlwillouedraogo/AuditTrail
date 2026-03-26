package org.heg.audit;


import java.util.Date;

public class AuditEvent {

    private String message;

    private ActionType actionType;

    private String applicationSource;

    private Date creationDate;

    public AuditEvent(final String message, final ActionType actionType, final String applicationSource) {
        this.message = message;
        this.actionType = actionType;
        this.applicationSource = applicationSource;
        this.creationDate = new Date();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ActionType getActionType() {
        return actionType;
    }

    public void setActionType(ActionType actionType) {
        this.actionType = actionType;
    }

    public String getApplicationSource() {
        return applicationSource;
    }

    public void setApplicationSource(String applicationSource) {
        this.applicationSource = applicationSource;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
}
