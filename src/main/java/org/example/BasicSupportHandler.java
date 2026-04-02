package org.example;

public class BasicSupportHandler implements SupportHandler{
    private SupportHandler nextSupportHandler;

    @Override
    public void handleRequest(Request request) {
        if(request.getPriority()==Priority.BASIC){
            System.out.println("Basic request has been served.");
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
