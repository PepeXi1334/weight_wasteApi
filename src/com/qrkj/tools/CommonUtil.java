package com.qrkj.tools;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.apache.commons.codec.binary.Base64;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import com.sun.org.apache.bcel.internal.generic.SIPUSH;
//import com.sun.jmx.snmp.Timestamp;
import com.thoughtworks.xstream.XStream;

public class CommonUtil {

	public static String APP_NAME = "共享公磅";

	private static final String SEP = "&";

	/**
	 * 通过HttpServletRequest返回IP地址
	 * 
	 * @param request HttpServletRequest
	 * @return ip String
	 * @throws Exception
	 */
	public static String getIpAddr(HttpServletRequest request) throws Exception {
		String ip = request.getHeader("x-forwarded-for");
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("WL-Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_CLIENT_IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_X_FORWARDED_FOR");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		return ip;
	}

	/**
	 * 判断当前时间是否在[startTime, endTime]区间，注意时间格式要一致
	 * 
	 * @param nowTime   当前时间
	 * @param startTime 开始时间
	 * @param endTime   结束时间
	 * @return
	 * @author jqlin
	 */
	public static boolean isEffectiveDate(Date nowTime, Date startTime, Date endTime) {
		if (nowTime.getTime() == startTime.getTime() || nowTime.getTime() == endTime.getTime()) {
			return true;
		}

		Calendar date = Calendar.getInstance();
		date.setTime(nowTime);

		Calendar begin = Calendar.getInstance();
		begin.setTime(startTime);

		Calendar end = Calendar.getInstance();
		end.setTime(endTime);
		if (date.after(begin) && date.before(end)) {
			return true;
		} else {
			return false;
		}
	}

	public static synchronized String getPayNo() {
		String orderNo = getCurrDateF("yyyyMMddHHmmss");
		orderNo = "ZF" + orderNo;
		try {
			Random rm = new Random();
			int pross = (int) ((1 + rm.nextDouble()) * Math.pow(10, 4));
			orderNo += String.valueOf(pross);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return orderNo;
	}

	public static String getCurrDateF(String fmt) {
		SimpleDateFormat formatter = new SimpleDateFormat(fmt);
		return formatter.format(System.currentTimeMillis());
	}

	public static Long getLongTime() {

		return System.currentTimeMillis();

	}

	public static Object getObjectFromXML(String xml, Class tClass) {
		// 将从API返回的XML数据映射到Java对象
		XStream xStreamForResponseData = new XStream();
		xStreamForResponseData.alias("xml", tClass);
		xStreamForResponseData.ignoreUnknownElements();// 暂时忽略掉一些新增的字段
		return xStreamForResponseData.fromXML(xml);
	}

	// 获取时间抽
	// public static String getTimeStamp() {
	//
	// Timestamp d = new Timestamp(System.currentTimeMillis());
	//
	// return String.valueOf(d.getDateTime());
	// }

	/**
	 * yyyyMMddHHmmss
	 * 
	 * @return
	 */
	public static String getCurrentTime() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
		return formatter.format(System.currentTimeMillis());
	}

	/**
	 * yyyy-MM-dd HH:mm:ss
	 * 
	 * @return
	 */
	public static String getCurrTime() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		return formatter.format(System.currentTimeMillis());
	}

	public static String getCurrTime1() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy/M/d HH:mm:ss");
		return formatter.format(System.currentTimeMillis());
	}

	/**
	 * yyyyMMdd
	 * 
	 * @return
	 */
	public static String getCurrDate() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		return formatter.format(System.currentTimeMillis());
	}

	public static String getTimeByMinute(int minute) {

		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.MINUTE, minute);
		return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(calendar.getTime());
	}

	/**
	 * 
	 * 描述:获取下一个月.
	 * 
	 * @return
	 */
	public static String getPreMonth() {
		Calendar cal = Calendar.getInstance();
		cal.add(cal.MONTH, 1);
		SimpleDateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
		String preMonth = dft.format(cal.getTime());
		return preMonth;
	}

	/**
	 * 
	 * 描述:获取指定几个月.
	 * 
	 * @return
	 */
	public static String getPreMonth(int day) {
		Calendar cal = Calendar.getInstance();
		cal.add(cal.MONTH, day);
		SimpleDateFormat dft = new SimpleDateFormat("yyyy-MM-dd");
		String preMonth = dft.format(cal.getTime());
		return preMonth;
	}

	public static String getNextDate(int day) {

		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DATE, day);
		return new SimpleDateFormat("yyyyMMdd").format(calendar.getTime());
	}

	public static String randomNum(int length) {
		String LETTER_UPPER = "0123456789";
		StringBuffer buf = new StringBuffer("");
		while (buf.length() < length) {
			buf.append(LETTER_UPPER.charAt((int) (Math.random() * LETTER_UPPER.length())));
		}
		// System.out.println(buf.toString());
		return buf.toString();
	}

	public static String getOrderNo() {

		return getCurrentTime() + randomNum(6);
	}

	public static void write(HttpServletResponse response, String content) {
		try {
			response.setCharacterEncoding("UTF-8");
			response.setContentType("text/json;charset=UTF-8");
			PrintWriter writer = response.getWriter();
			writer.println(content);
			writer.flush();
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static String transferLongToDate(String dateFormat, Long millSec) {
		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		Date date = new Date(millSec);
		return sdf.format(date);
	}

	public static String getPreDate(int day) {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		Calendar c = Calendar.getInstance();
		c.add(Calendar.DATE, -day);
		Date monday = c.getTime();
		return sdf.format(monday);
	}

	public static String getRandomStringByLength(int length) {
		String base = "abcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < length; i++) {
			int number = random.nextInt(base.length());
			sb.append(base.charAt(number));
		}
		return sb.toString();
	}

	public static String getRandomIntByLength(int length) {
		String base = "0123456789";
		Random random = new Random();
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < length; i++) {
			int number = random.nextInt(base.length());
			sb.append(base.charAt(number));
		}
		return sb.toString();
	}

	/**
	 * 转换日期时间长整形为“yyyy-MM-dd HH:mm:ss"”格式的字符串
	 * 
	 * @author
	 */
	public static long parseLongStrToMillis(long date) throws ParseException {
		if (date == 0)
			return 0;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		return sdf.parse(String.valueOf(date)).getTime();
	}

	/**
	 * 转换yyyy-MM-dd格式日期字符串转换成为yyyyMMdd的长整形
	 */
	public static long parseDateStrToLong2(String date) throws ParseException {
		if (null == date || date.trim().equals(""))
			return 0;
		SimpleDateFormat sdfStr = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdfLong = new SimpleDateFormat("yyyyMMdd");
		date = sdfLong.format(sdfStr.parse(date));
		return Long.parseLong(date);
	}

	// 导出 格式化
	public static String tempForamt(String date) {

		if (date == null || "".equals(date)) {
			return "";
		}
		String result = "";
		if (date.length() == 8) {
			result = date.substring(0, 4) + "-" + date.substring(4, 6) + "-" + date.substring(6);
		} else if (date.length() == 14) {
			result = date.substring(0, 4) + "-" + date.substring(4, 6) + "-" + date.substring(6, 8) + " "
					+ date.substring(8, 10) + ":" + date.substring(10, 12) + ":" + date.substring(12);
		} else {
			result = date;
		}
		return result;
	}

	/**
	 * 
	 * @Description: 生成长度为32的字符串
	 * 
	 * @Author: 王炳荣
	 * 
	 * 			@Date： 2015-5-18 下午03:40:38
	 * 
	 * 			@Param： @return
	 * 
	 * 			@Teturn： String
	 * 
	 * @Throws
	 */
	public static String getRandomStrBy32() {
		return getRandomStringByLength(32);
	}

	/**
	 * 截取字符串 每两位插入：符号
	 * 
	 * @param str
	 * @return
	 */
	public static String setString(String str) {
		String s = "";
		String regex = "(.{2})";
		s = str.replaceAll(regex, "$1:");
		if (s.endsWith(":")) {
			s = s.substring(0, s.length() - 1);
		}
		return s.toUpperCase();// 全部转大写
	}

	public static long getCurLong() {
		SimpleDateFormat sdfLong = new SimpleDateFormat("yyyyMMddHHmmss");
		String date = sdfLong.format(new Date());
		return Long.parseLong(date);
	}

	/**
	 * 获取当前日期的字符串 yyyy-MM-dd
	 * 
	 * @author
	 */
	public static String getCurDateStr() {
		SimpleDateFormat sdfStr = new SimpleDateFormat("yyyy-MM-dd");
		return sdfStr.format(new Date());
	}

	public static String getCurDateStr2() {
		SimpleDateFormat sdfStr = new SimpleDateFormat("yyyy-MM-dd hh:mm");
		return sdfStr.format(new Date());
	}

	/**
	 * 随机8位数
	 * 
	 * @return
	 */
	public static String getRandom() {
		StringBuffer buffer = new StringBuffer();
		Random random = new Random();
		for (int i = 0; i < 8; i++) {
			buffer.append(random.nextInt(10));
		}
		return buffer.toString();
	}

	public static String getShopNo(int no) {
		String str = "";
		if (no < 10) {
			str = "000" + no;
		}
		if (no < 100 && no > 9) {
			str = "00" + no;
		}
		if (no > 99) {
			str = "0" + no;
		}
		if (no > 999) {
			str = "" + no;
		}
		return str;
	}

	/**
	 * 随机字符串
	 * 
	 * @param length
	 * @return
	 */
	public static String getRandomString(int length) {
		// 随机字符串的随机字符库
		String KeyString = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		StringBuffer sb = new StringBuffer();
		int len = KeyString.length();
		for (int i = 0; i < length; i++) {
			sb.append(KeyString.charAt((int) Math.round(Math.random() * (len - 1))));
		}
		return sb.toString();
	}

	/**
	 * Json字符串转List<HashMap<String, Object>>
	 * 
	 * @param pics
	 * @return
	 */
	public static List<HashMap<String, Object>> getPics(String pics) {
		List<HashMap<String, Object>> res = new ArrayList<HashMap<String, Object>>();
		JSONArray jsons = JSONArray.fromObject(pics);
		JSONObject json = null;
		HashMap<String, Object> map = null;
		JSONObject goodsJson = null;
		// Goods goods = null;
		String buynum = null;
		String goodsName = null;
		String outline = null;
		String salePrice = null;
		String id = null;
		String img = null;
		for (int i = 0; i < jsons.size(); i++) {
			json = jsons.getJSONObject(i);
			// JSON转Bean
			// goodsJson = json.getJSONObject("goods");
			// goods = (Goods) JSONObject.toBean(goodsJson, Goods.class);
			buynum = json.getString("buynum");
			goodsName = json.getString("goodsName");
			outline = json.getString("outline");
			salePrice = json.getString("salePrice");
			id = json.getString("id");
			img = json.getString("img");
			map = new HashMap<String, Object>();
			map.put("buynum", buynum);
			map.put("goodsName", goodsName);
			map.put("outline", outline);
			map.put("salePrice", salePrice);
			map.put("id", id);
			map.put("img", img);
			res.add(map);
		}
		return res;
	}

	public static String getBeforeDay() {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date date = new Date();
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.DAY_OF_MONTH, -1);
		date = calendar.getTime();
		return sdf.format(date);
	}

	/**
	 *      * 判断时间是否在时间段内      *       * @param nowTime      * @param beginTime     
	 * * @param endTime      * @return     
	 */
	public static boolean belongCalendar(Date nowTime, Date beginTime, Date endTime) {
		Calendar date = Calendar.getInstance();
		date.setTime(nowTime);
		Calendar begin = Calendar.getInstance();
		begin.setTime(beginTime);
		Calendar end = Calendar.getInstance();
		end.setTime(endTime);
		if (date.after(begin) && date.before(end)) {
			return true;
		} else if (nowTime.compareTo(beginTime) == 0 || nowTime.compareTo(endTime) == 0) {
			return true;
		} else {
			return false;
		}
	}

	public static String DayCompareTo() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(Calendar.HOUR, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DAY_OF_YEAR, 0);
		cal.set(Calendar.HOUR_OF_DAY, 10);
		cal.set(Calendar.MINUTE, 30);
		cal.set(Calendar.SECOND, 0);
		boolean flag = belongCalendar(new Date(), calendar.getTime(), cal.getTime());
		if (flag) {
			Calendar calendar2 = Calendar.getInstance();
			calendar2.setTime(new Date());
			calendar2.add(Calendar.DAY_OF_YEAR, -2);
			return sdf.format(calendar2.getTime());
		} else {
			Calendar calendar2 = Calendar.getInstance();
			calendar2.setTime(new Date());
			calendar2.add(Calendar.DAY_OF_YEAR, -1);
			return sdf.format(calendar2.getTime());
		}
	}

	/**
	 * 生成包含corpid在内的MD5字符串 将corpid插入一个随机12位字符串的随机位置后,进行md5编译
	 * 
	 * @param corpid
	 * @return
	 */
	public static String getRandomStr(String corpid) {

		String str = getRandomStringByLength(12);
		StringBuffer stringBuffer = new StringBuffer(str);
		Random random = new Random();
		int randNumber = random.nextInt(12 - 1 + 1) + 1;
		stringBuffer.insert(randNumber, corpid);
		// String md = MD5.MD5Encode(stringBuffer.toString());
		return stringBuffer.toString();
	}



}
