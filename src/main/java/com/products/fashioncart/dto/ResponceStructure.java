package com.products.fashioncart.dto;

public class ResponceStructure <T> {

    
    private int status;
    private String message;
    private T data;

    // getters and setters


    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

	public ResponceStructure(int status, String message, T data) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
	}

	public ResponceStructure() {
		super();
	}

	@Override
	public String toString() {
		return "ResponceStructure [status=" + status + ", message=" + message + ", data=" + data + "]";
	}
    
    
}

