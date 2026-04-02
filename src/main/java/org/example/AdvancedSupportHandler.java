package org.example;

public class AdvancedSupportHandler implements SupportHandler{

    private SupportHandler nextSupportHandler;

    @Override
    public void handleRequest(Request request) {
        if(request.getPriority()==Priority.ADVANCE){
            System.out.println("Advanced request has been served.");
        }else{
            System.out.println("Moving to next handler.");
            nextSupportHandler.handleRequest(request);
        }
    }

    @Override
    public void setNextSupportHandler(SupportHandler supportHandler) {
        this.nextSupportHandler=supportHandler;
    }
}
