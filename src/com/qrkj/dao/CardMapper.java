package com.qrkj.dao;

import com.qrkj.model.pojo.Card;

public interface CardMapper {
	int deleteByPrimaryKey(Integer id);

	int insert(Card record);

	int insertSelective(Card record);

	Card selectByPrimaryKey(Integer id);

	int updateByPrimaryKeySelective(Card record);

	int updateByPrimaryKey(Card record);

	Card getCardNo(String cardno);
}