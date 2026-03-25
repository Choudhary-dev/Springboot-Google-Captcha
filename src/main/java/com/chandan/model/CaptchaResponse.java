package com.chandan.model;

import lombok.Data;

@Data
public class CaptchaResponse {
	
	private boolean success;
	private String challenge_ts;
	private String hostname;

}
