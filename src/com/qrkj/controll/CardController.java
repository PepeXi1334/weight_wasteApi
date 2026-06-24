package com.qrkj.controll;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.qrkj.anotation.LogNote;
import com.qrkj.service.CardService;

@Controller
@RequestMapping("/CardController")
public class CardController {

	@Resource
	CardService cardServiceImpl;

	@LogNote(operationType = "select操作", operationName = "获取卡号信息")
	@RequestMapping("/getCardNo.action")
	public void getReceiveBill(HttpServletRequest request, HttpServletResponse response) {
		cardServiceImpl.getCardNo(request, response);
	}
}
