package com.aptitudehub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public class ChatDTOs {

    public static class ChatRequest {
        @NotBlank(message = "Message cannot be empty")
        @Size(max = 2000, message = "Message too long")
        private String message;

        private String problemContext; // optional — sent when user clicks Ask AI on a problem

        public ChatRequest() {}
        public String getMessage()                  { return message; }
        public void setMessage(String v)            { this.message = v; }
        public String getProblemContext()           { return problemContext; }
        public void setProblemContext(String v)     { this.problemContext = v; }
    }

    public static class ChatResponse {
        private String reply;
        private boolean success;
        private String error;

        public ChatResponse() {}
        public String getReply()          { return reply; }
        public void setReply(String v)    { this.reply = v; }
        public boolean isSuccess()        { return success; }
        public void setSuccess(boolean v) { this.success = v; }
        public String getError()          { return error; }
        public void setError(String v)    { this.error = v; }

        public static ChatResponse ok(String reply) {
            ChatResponse r = new ChatResponse();
            r.reply = reply; r.success = true; return r;
        }
        public static ChatResponse fail(String error) {
            ChatResponse r = new ChatResponse();
            r.error = error; r.success = false; return r;
        }
    }

    // Internal Groq API request shape
    public static class GroqRequest {
        private String model;
        private List<GroqMessage> messages;
        private double temperature = 0.7;
        private int max_tokens = 1024;

        public GroqRequest(String model, List<GroqMessage> messages) {
            this.model = model; this.messages = messages;
        }
        public String getModel()               { return model; }
        public List<GroqMessage> getMessages() { return messages; }
        public double getTemperature()         { return temperature; }
        public int getMax_tokens()             { return max_tokens; }
    }

    public static class GroqMessage {
        private String role;
        private String content;

        public GroqMessage(String role, String content) {
            this.role = role; this.content = content;
        }
        public String getRole()    { return role; }
        public String getContent() { return content; }
    }
}
