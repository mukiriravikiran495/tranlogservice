package com.tranlogservice.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tranlogservice.domain.TranLogRequest;
import com.tranlogservice.domain.TranLogResponse;
import com.tranlogservice.domain.TruckBookingTranLogRequest;
import com.tranlogservice.domain.VendorDetailsTranLog;
import com.tranlogservice.domain.VendorTranLogRequest;
import com.tranlogservice.entity.TranLog;
import com.tranlogservice.exceptions.StatusHandler;
import com.tranlogservice.repository.TranLogRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service("TranLogService")
public class TranLogServiceImpl implements TranLogService{
	
	@Autowired
    private ObjectMapper objectMapper;
	
	@Autowired
	TranLogRepository tranLogRepository;
	
	@Override
	@Transactional
	public TranLogResponse createTransaction(TranLogRequest tranLogRequest, HttpServletRequest request,
			TranLogResponse response, StatusHandler statusHandler) {
		TranLog tranLog = new TranLog();
		tranLog.setTokenUuid(tranLogRequest.getTranLogDTO().getTokenUuid());
		tranLog.setCorrelationId(tranLogRequest.getTranLogDTO().getCorrelationId());
		tranLog.setCustId(tranLogRequest.getTranLogDTO().getCustId());
		tranLog.setVendorId(tranLogRequest.getTranLogDTO().getVendorId());
		tranLog.setBookingId(tranLogRequest.getTranLogDTO().getBookingId());
		tranLog.setAction(tranLogRequest.getTranLogDTO().getAction());
		try {
			tranLog.setRequestPayload(objectMapper.writeValueAsString(tranLogRequest.getOtpRequest()));
			tranLog.setResponsePayload(objectMapper.writeValueAsString(""));
		} catch (JsonProcessingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		tranLog.setStatus(tranLogRequest.getTranLogDTO().getStatus());
		tranLog.setCreatedAt(LocalDateTime.now());
		TranLog saved = tranLogRepository.save(tranLog);
		response.setTranlogId(saved.getTranlogId());
		response.setTokenUuid(saved.getTokenUuid());
		response.setCorrelationId(saved.getCorrelationId());
		response.setAction(saved.getAction());
		response.setCustId(saved.getCustId());
		response.setRequestPayload(saved.getRequestPayload());
		response.setStatus(saved.getStatus());
		response.setErrorMessage(saved.getErrorMessage());
		response.setCreatedAt(saved.getCreatedAt());
		return response;
	}

	@Override
	@Transactional
	public TranLogResponse createVendorTransaction(VendorDetailsTranLog tranLogRequest,
			HttpServletRequest httpServletRequest, TranLogResponse response, StatusHandler statusHandler) {
		System.out.println("Entered into Vendor Transaction Service..!!");
		TranLog saved = null;
		TranLog tranLog = new TranLog();
		tranLog.setTokenUuid(tranLogRequest.getTokenUuid());
		tranLog.setCorrelationId(tranLogRequest.getCorrelationId());
	
		tranLog.setVendorId(tranLogRequest.getVendorId());
		
		tranLog.setAction(tranLogRequest.getAction());
		
		tranLog.setStatus(tranLogRequest.getStatus());
		tranLog.setCreatedAt(LocalDateTime.now());
		System.out.println(tranLog);
		try {
			saved = tranLogRepository.save(tranLog);
		}catch(Exception e ) {
			e.printStackTrace();
		}
		
		response.setTranlogId(saved.getTranlogId());
		response.setTokenUuid(saved.getTokenUuid());
		response.setCorrelationId(saved.getCorrelationId());
		response.setAction(saved.getAction());
		response.setCustId(saved.getCustId());
		response.setRequestPayload(saved.getRequestPayload());
		response.setStatus(saved.getStatus());
		response.setErrorMessage(saved.getErrorMessage());
		response.setCreatedAt(saved.getCreatedAt());
		return response;
	}

	@Override
	public TranLogResponse savetruckBookingTranLogFailure(TruckBookingTranLogRequest tranLogRequest,
			HttpServletRequest httpServletRequest, TranLogResponse response, StatusHandler statusHandler) {
		System.out.println("Entered into Vendor Transaction Service..!!");
		TranLog saved = null;
		TranLog tranLog = new TranLog();
		tranLog.setTokenUuid(tranLogRequest.getTokenUuid());
		tranLog.setCorrelationId(tranLogRequest.getCorrelationId());
		tranLog.setStatus(tranLogRequest.getStatus());
		tranLog.setCustId(tranLogRequest.getCustId());
		tranLog.setErrorMessage(tranLogRequest.getErrorMessage());
		tranLog.setAction(tranLogRequest.getAction());
		
		tranLog.setCreatedAt(LocalDateTime.now());
		System.out.println(tranLog);
		try {
			saved = tranLogRepository.save(tranLog);
		}catch(Exception e ) {
			e.printStackTrace();
		}
		
		response.setTranlogId(saved.getTranlogId());
		response.setTokenUuid(saved.getTokenUuid());
		response.setCorrelationId(saved.getCorrelationId());
		response.setAction(saved.getAction());
		response.setCustId(saved.getCustId());
		response.setRequestPayload(saved.getRequestPayload());
		response.setStatus(saved.getStatus());
		response.setErrorMessage(saved.getErrorMessage());
		response.setCreatedAt(saved.getCreatedAt());
		return response;
	}

	@Override
	public TranLogResponse vendorTranlogRequest(VendorTranLogRequest vendorTranLogRequest,
			HttpServletRequest httpServletRequest, TranLogResponse response, StatusHandler statusHandler) {
		System.out.println("Entered into Vendor Transaction Service..!!");
		TranLog saved = null;
		TranLog tranLog = new TranLog();
		tranLog.setTokenUuid(vendorTranLogRequest.getTokenUuid());
		tranLog.setCorrelationId(vendorTranLogRequest.getCorrelationId());
	
		tranLog.setVendorId(vendorTranLogRequest.getVendorId());
		
		tranLog.setAction(vendorTranLogRequest.getAction());
		
		tranLog.setStatus(vendorTranLogRequest.getStatus());
		tranLog.setCreatedAt(LocalDateTime.now());
		System.out.println(tranLog);
		try {
			saved = tranLogRepository.save(tranLog);
		}catch(Exception e ) {
			e.printStackTrace();
		}
		
		response.setTranlogId(saved.getTranlogId());
		response.setTokenUuid(saved.getTokenUuid());
		response.setCorrelationId(saved.getCorrelationId());
		response.setAction(saved.getAction());
		response.setCustId(saved.getCustId());
		response.setRequestPayload(saved.getRequestPayload());
		response.setStatus(saved.getStatus());
		response.setErrorMessage(saved.getErrorMessage());
		response.setCreatedAt(saved.getCreatedAt());
		return response;
	}

}
