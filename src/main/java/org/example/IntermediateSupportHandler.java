package org.example;

public class IntermediateSupportHandler implements SupportHandler{

    private SupportHandler nextSupportHandler;

    @Override
    public void handleRequest(Request request) {
        if(request.getPriority()==Priority.INTERMEDIATE){
            System.out.println("Intermediate request has been served.");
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
