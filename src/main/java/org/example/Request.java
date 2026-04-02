package org.example;

public class Request {
    private Priority priority;

    public Request(Priority priority){
        this.priority=priority;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}
