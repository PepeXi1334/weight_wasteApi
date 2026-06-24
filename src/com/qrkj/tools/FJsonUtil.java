package com.qrkj.tools;

import com.fasterxml.jackson.databind.ObjectMapper;

public class FJsonUtil {

	private static ObjectMapper objectMapper = new ObjectMapper();

	/**
	 * Object转json字符串
	 * 
	 * @param obj
	 * @param <T>
	 * @return
	 */
	public static <T> String obj2String(T obj) {
		if (obj == null) {
			return null;
		}
		try {
			return obj instanceof String ? (String) obj : objectMapper
					.writeValueAsString(obj);
		} catch (Exception e) {
			System.out.println("Parse object to String error");
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * Object转json字符串并格式化美化
	 * 
	 * @param obj
	 * @param <T>
	 * @return
	 */
	public static <T> String obj2StringPretty(T obj) {
		if (obj == null) {
			return null;
		}
		try {
			return obj instanceof String ? (String) obj : objectMapper
					.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
		} catch (Exception e) {
			System.out.println("Parse object to String error");
			e.printStackTrace();
			return null;
		}
	}

}
