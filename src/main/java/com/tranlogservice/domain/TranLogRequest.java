package com.tranlogservice.domain;

import com.tranlogservice.exceptions.StatusHandler;

public class TranLogRequest {
	
	private TranLogDTO tranLogDTO;
	private OTPRequest otpRequest;
	public TranLogDTO getTranLogDTO() {
		return tranLogDTO;
	}
	public void setTranLogDTO(TranLogDTO tranLogDTO) {
		this.tranLogDTO = tranLogDTO;
	}
	public OTPRequest getOtpRequest() {
		return otpRequest;
	}
	public void setOtpRequest(OTPRequest otpRequest) {
		this.otpRequest = otpRequest;
	}
	public TranLogRequest(TranLogDTO tranLogDTO, OTPRequest otpRequest) {
		super();
		this.tranLogDTO = tranLogDTO;
		this.otpRequest = otpRequest;
	}
	public TranLogRequest() {
		super();
	}
	@Override
	public String toString() {
		return "TranLogRequest [tranLogDTO=" + tranLogDTO + ", otpRequest=" + otpRequest + "]";
	}
	
	
}
