package com.qrkj.service.impl;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.qrkj.dao.CardMapper;
import com.qrkj.dao.PriceMapper;
import com.qrkj.model.pojo.Card;
import com.qrkj.model.pojo.Price;
import com.qrkj.service.CardService;
import com.qrkj.tools.CommonUtil;
import com.qrkj.tools.FJsonUtil;
import com.qrkj.tools.MultiHelper;

@Service("cardServiceImpl")
public class CardServiceImpl implements CardService {

	private Logger logger = Logger.getLogger(CardServiceImpl.class);

	@Autowired
	CardMapper cardMapper;

	@Autowired
	PriceMapper priceMapper;

	@Override
	public void getCardNo(HttpServletRequest request, HttpServletResponse response) {
		Map resMap = new HashMap();
		String jsonStr = "";
		try {
			// 内部订单号
			String cardno = request.getParameter("cardno");
			logger.info("卡号:" + cardno);
			if (MultiHelper.isNull(cardno)) {

				resMap.put("return_code", "-1");
				resMap.put("return_msg", "参数为空");

				jsonStr = FJsonUtil.obj2String(resMap);
				CommonUtil.write(response, jsonStr);
				return;
			}

			Card card = cardMapper.getCardNo(cardno);
			if (card == null) {
				resMap.put("return_code", "-2");
				resMap.put("return_msg", "卡号错误");
				jsonStr = FJsonUtil.obj2String(resMap);
				CommonUtil.write(response, jsonStr);
				return;
			}

			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");// 注意月份是MM
//			Price price = priceMapper.getCardNo(cardno);

			resMap.put("SpareOne", card.getLargename());
			resMap.put("SpareTwo", card.getMediumname());
			resMap.put("SpareThree", card.getSmallname());
			resMap.put("Recepient", card.getRecepient());
			resMap.put("Supplier", card.getSupplier());

			Map qMap = new HashMap();
			qMap.put("smallgroup", card.getSmallgroup());
			List list = priceMapper.getpriceInfo(qMap);

			for (int i = 0; i < list.size(); i++) {
				Price price = (Price) list.get(i);
				boolean b = CommonUtil.belongCalendar(new Date(), simpleDateFormat.parse(price.getStarttime()),
						simpleDateFormat.parse(price.getEndtime()));
				if (b == true) {
					resMap.put("Price", price != null ? price.getPrice() : 0);
					resMap.put("StartTime", price != null ? price.getStarttime() : "");
					resMap.put("EndTime", price != null ? price.getEndtime() : "");
					resMap.put("BQMS", price != null ? price.getBqms() : 0);
					break;
				}
			}

			resMap.put("return_code", "0");
			resMap.put("return_msg", "success");
			jsonStr = FJsonUtil.obj2String(resMap);
			CommonUtil.write(response, jsonStr);
		} catch (Exception e) {
			logger.error(e);
			resMap.put("return_code", "-99");
			resMap.put("return_msg", "系统异常");
			jsonStr = FJsonUtil.obj2String(resMap);
			CommonUtil.write(response, jsonStr);
		}
	}

}
