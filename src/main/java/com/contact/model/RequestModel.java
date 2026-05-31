package com.contact.model;

public class RequestModel {
		@Override
	public String toString() {
		return "RequestModel [name=" + name + ", email=" + email + ", message=" + message + "]";
	}
		String name;
		String email;
		String message;
		String status;
		
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getMessage() {
			return message;
		}
		public void setMessage(String message) {
			this.message = message;
		}
		public RequestModel(String name, String email, String message) {
			super();
			this.name = name;
			this.email = email;
			this.message = message;
			this.status = "active";
		}
		public RequestModel(String name, String email, String message, String status) {
			super();
			this.name = name;
			this.email = email;
			this.message = message;
			this.status = status;
		}
		
		
		
		
		
}
