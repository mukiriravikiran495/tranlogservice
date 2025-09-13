package com.tranlogservice.service;

import com.tranlogservice.domain.TranLogRequest;
import com.tranlogservice.domain.TranLogResponse;
import com.tranlogservice.domain.TruckBookingTranLogRequest;
import com.tranlogservice.domain.VendorDetailsTranLog;
import com.tranlogservice.domain.VendorTranLogRequest;
import com.tranlogservice.exceptions.StatusHandler;

import jakarta.servlet.http.HttpServletRequest;

public interface TranLogService {

	TranLogResponse createTransaction(TranLogRequest tranLogRequest, HttpServletRequest request, TranLogResponse response,
			StatusHandler statusHandler);

	TranLogResponse createVendorTransaction(VendorDetailsTranLog tranLogRequest, HttpServletRequest httpServletRequest,
			TranLogResponse response, StatusHandler statusHandler);

	TranLogResponse savetruckBookingTranLogFailure(TruckBookingTranLogRequest tranLogRequest, HttpServletRequest httpServletRequest,
			TranLogResponse response, StatusHandler statusHandler);

	TranLogResponse vendorTranlogRequest(VendorTranLogRequest vendorTranLogRequest,
			HttpServletRequest httpServletRequest, TranLogResponse response, StatusHandler statusHandler);

}
