package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        SupportHandler basic=new BasicSupportHandler();
        SupportHandler intermediate=new IntermediateSupportHandler();
        SupportHandler advanced=new AdvancedSupportHandler();
        basic.setNextSupportHandler(intermediate);
        intermediate.setNextSupportHandler(advanced);

        Request request=new Request(Priority.INTERMEDIATE);

        basic.handleRequest(request);

    }
}