package com.company.gateway.dto.response;

public class ToolResponse {
    private boolean success;
    private String tool;
    private Object data;
    private String message;

    public ToolResponse() {}

    public ToolResponse(boolean success, String tool, Object data, String message) {
        this.success = success;
        this.tool = tool;
        this.data = data;
        this.message = message;
    }

    public static ToolResponse success(String tool, Object data, String message) {
        return new ToolResponse(true, tool, data, message);
    }

    public static ToolResponse failure(String tool, String message) {
        return new ToolResponse(false, tool, null, message);
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getTool() { return tool; }
    public void setTool(String tool) { this.tool = tool; }
    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
