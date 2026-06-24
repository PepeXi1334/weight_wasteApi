package com.qrkj.dao;

import java.util.List;
import java.util.Map;

import com.qrkj.model.pojo.Price;

public interface PriceMapper {
	int deleteByPrimaryKey(Integer id);

	int insert(Price record);

	int insertSelective(Price record);

	Price selectByPrimaryKey(Integer id);

	int updateByPrimaryKeySelective(Price record);

	int updateByPrimaryKey(Price record);

	Price getCardNo(String cardno);

	List getpriceInfo(Map map);
}