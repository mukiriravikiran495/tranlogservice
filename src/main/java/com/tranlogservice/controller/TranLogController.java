package com.tranlogservice.controller;

import java.lang.invoke.MethodHandles;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tranlogservice.constants.AppConstants;
import com.tranlogservice.domain.TranLogRequest;
import com.tranlogservice.domain.TranLogResponse;
import com.tranlogservice.domain.TruckBookingTranLogRequest;
import com.tranlogservice.domain.VendorDetailsTranLog;
import com.tranlogservice.domain.VendorTranLogRequest;
import com.tranlogservice.exceptions.StatusHandler;
import com.tranlogservice.service.TranLogService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping(path = "/v1/api/transaction/log")
public class TranLogController {
	private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
	
	@Autowired
	TranLogService service;
	
	@PostMapping( value = "/create")
	public ResponseEntity<TranLogResponse> createCustomer(@RequestBody TranLogRequest tranLogRequest, HttpServletRequest httpServletRequest){
		logger.info("START : CREATE Transaction Controller : "+ tranLogRequest);
		TranLogResponse response = new TranLogResponse();
		StatusHandler statusHandler = new StatusHandler();
		try {
			Optional.ofNullable(tranLogRequest).orElseThrow(() -> new RuntimeException(AppConstants.INVALID_REQUEST));
			response = service.createTransaction(tranLogRequest, httpServletRequest, response, statusHandler);
			statusHandler.setStatusCode("200");
			statusHandler.setMessage(AppConstants.SUCCESS);
			response.setStatusHandler(statusHandler);
		}catch(RuntimeException ex){
			statusHandler.setStatusCode("400");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}catch(Exception ex){
			statusHandler.setStatusCode("500");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}
		
		ResponseEntity<TranLogResponse> cust = new ResponseEntity<>(response, HttpStatus.OK);
		logger.info("END : Create Transaction Controller : "+response);
		return cust;
	}
	
	
	@PostMapping( value = "/create/vendor/transaction")
	public ResponseEntity<TranLogResponse> createVendorTransaction(@RequestBody VendorDetailsTranLog tranLogRequest, HttpServletRequest httpServletRequest){
		logger.info("START : CREATE Transaction Controller : "+ tranLogRequest);
		TranLogResponse response = new TranLogResponse();
		StatusHandler statusHandler = new StatusHandler();
		try {
			Optional.ofNullable(tranLogRequest).orElseThrow(() -> new RuntimeException(AppConstants.INVALID_REQUEST));
			response = service.createVendorTransaction(tranLogRequest, httpServletRequest, response, statusHandler);
			statusHandler.setStatusCode("200");
			statusHandler.setMessage(AppConstants.SUCCESS);
			response.setStatusHandler(statusHandler);
		}catch(RuntimeException ex){
			statusHandler.setStatusCode("400");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}catch(Exception ex){
			statusHandler.setStatusCode("500");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}
		
		ResponseEntity<TranLogResponse> cust = new ResponseEntity<>(response, HttpStatus.OK);
		logger.info("END : Create Transaction Controller : "+response);
		return cust;
	}
	
	@PostMapping( value = "/create/tranlog/customer")
	public ResponseEntity<TranLogResponse> savetruckBookingTranLogFailure(@RequestBody TruckBookingTranLogRequest tranLogRequest, HttpServletRequest httpServletRequest){
		logger.info("START : CREATE Transaction Controller : "+ tranLogRequest);
		TranLogResponse response = new TranLogResponse();
		StatusHandler statusHandler = new StatusHandler();
		try {
			Optional.ofNullable(tranLogRequest).orElseThrow(() -> new RuntimeException(AppConstants.INVALID_REQUEST));
			response = service.savetruckBookingTranLogFailure(tranLogRequest, httpServletRequest, response, statusHandler);
			statusHandler.setStatusCode("200");
			statusHandler.setMessage(AppConstants.SUCCESS);
			response.setStatusHandler(statusHandler);
		}catch(RuntimeException ex){
			statusHandler.setStatusCode("400");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}catch(Exception ex){
			statusHandler.setStatusCode("500");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}
		
		ResponseEntity<TranLogResponse> cust = new ResponseEntity<>(response, HttpStatus.OK);
		logger.info("END : Create Transaction Controller : "+response);
		return cust;
	}
	
	@PostMapping( value = "/create/tranlog/truckbooking")
	public ResponseEntity<TranLogResponse> savetruckBookingTranLog(@RequestBody TruckBookingTranLogRequest tranLogRequest, HttpServletRequest httpServletRequest){
		logger.info("START : CREATE Transaction Controller : "+ tranLogRequest);
		TranLogResponse response = new TranLogResponse();
		StatusHandler statusHandler = new StatusHandler();
		try {
			Optional.ofNullable(tranLogRequest).orElseThrow(() -> new RuntimeException(AppConstants.INVALID_REQUEST));
			response = service.savetruckBookingTranLogFailure(tranLogRequest, httpServletRequest, response, statusHandler);
			statusHandler.setStatusCode("200");
			statusHandler.setMessage(AppConstants.SUCCESS);
			response.setStatusHandler(statusHandler);
		}catch(RuntimeException ex){
			statusHandler.setStatusCode("400");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}catch(Exception ex){
			statusHandler.setStatusCode("500");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}
		
		ResponseEntity<TranLogResponse> cust = new ResponseEntity<>(response, HttpStatus.OK);
		logger.info("END : Create Transaction Controller : "+response);
		return cust;
	}
	
	@PostMapping( value = "/create/tranlog/vendor")
	public ResponseEntity<TranLogResponse> vendorTranlogRequest(@RequestBody VendorTranLogRequest vendorTranLogRequest, HttpServletRequest httpServletRequest){
		logger.info("START : CREATE Transaction Controller : "+ vendorTranLogRequest);
		TranLogResponse response = new TranLogResponse();
		StatusHandler statusHandler = new StatusHandler();
		try {
			Optional.ofNullable(vendorTranLogRequest).orElseThrow(() -> new RuntimeException(AppConstants.INVALID_REQUEST));
			response = service.vendorTranlogRequest(vendorTranLogRequest, httpServletRequest, response, statusHandler);
			statusHandler.setStatusCode("200");
			statusHandler.setMessage(AppConstants.SUCCESS);
			response.setStatusHandler(statusHandler);
		}catch(RuntimeException ex){
			statusHandler.setStatusCode("400");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}catch(Exception ex){
			statusHandler.setStatusCode("500");
			statusHandler.setMessage(ex.getMessage());
			response.setStatusHandler(statusHandler);
		}
		
		ResponseEntity<TranLogResponse> cust = new ResponseEntity<>(response, HttpStatus.OK);
		logger.info("END : Create Transaction Controller : "+response);
		return cust;
	}
}
