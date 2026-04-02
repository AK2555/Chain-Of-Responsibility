package org.example;

public interface SupportHandler {
     void handleRequest(Request request);
     void setNextSupportHandler(SupportHandler supportHandler);
}
