package com.qrkj.tools;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.TimeZone;
import java.util.UUID;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.RandomStringUtils;

public class tools {
	private static double EARTH_RADIUS = 6378.137;

	private static double rad(double d) {
		return d * Math.PI / 180.0;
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
	
	/*
	 * 随机产生不重复的数字
	 */
	public static String getUuidRandom() {
		return UUID.randomUUID().toString().replaceAll("-", "")
				+ RandomStringUtils
						.random(Math.abs(new Random().nextInt(10) + 1),
								"0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ");
	}

	/*
	 * 
	 * 
	 * 随机产生６位数不同的验证码
	 */
	public static String getRandomCode() {
		String code = "";
		Random r = new Random();
		for (int i = 1; i <= 4; i++) {
			code += r.nextInt(10);
		}
		return code;
	}

	/*
	 * 
	 * 时间转化为date类型
	 */

	/**
	 * @description: 获取日期格式转换工具类(yyyyMMddHHmmss)
	 */
	public static SimpleDateFormat getSDF(String format) {
		return new SimpleDateFormat(format);
	}

	/**
	 * @description: 获取日期格式转换工具类(yyyyMMddHHmmss)
	 */
	public static SimpleDateFormat getYyyyMMddHHmmssSDF() {
		return new SimpleDateFormat("yyyyMMddHHmmss");
	}

	/**
	 * @description: 获取日期格式转换工具类(yyMMddHHmmss)
	 */
	public static DateFormat getYyMMddHHmmssSDF() {
		return new SimpleDateFormat("yyMMddHHmmss");
	}

	/**
	 * @description: 获取日期格式转换工具类(yyMMddHHmmssSSS)
	 */
	private static DateFormat getYyMMddHHmmssSSS_SDF() {
		return new SimpleDateFormat("yyMMddHHmmssSSS");
	}

	/**
	 * @description: 获取日期格式转换工具类(yyyy_MM_dd)
	 */
	public static DateFormat getYyyy_MM_dd() {
		return new SimpleDateFormat("yyyy_MM_dd");
	}

	/**
	 * 
	 * @description: 获取(yyyy_MM_dd)格式的当前日期
	 * @return String:(yyyy_MM_dd)格式的当前日期
	 */
	public static String getYyyy_Mm_DdDate() {
		return getYyyy_MM_dd().format(new Date());
	}

	/**
	 * 
	 * @description: 18位代码生成器
	 * @param date
	 *            当前日期
	 * @return String ：18位代码[前15位：yyMMddHHmmssSSS，最后3位:随机]
	 */
	public static String codeGenerator18(Timestamp date) {
		if (date == null) {
			date = new Timestamp(System.currentTimeMillis());
		}
		Double d1 = Math.random() * 10;
		Double d2 = Math.random() * 100 % 10;
		Double d3 = Math.random() * 10;
		return String.format("%s%d%d%d", getYyMMddHHmmssSSS_SDF().format(date),
				d1.intValue(), d2.intValue(), d3.intValue());
	}

	/**
	 * 
	 * @description:根据目标对像和方法对象返回【className.methodName】
	 * @param target
	 *            :目标对象
	 * @param method
	 *            :方法对象
	 * @return String
	 */
	public static String getClassAndMethodName(Object target, Method method) {
		return String.format("%s.%s", target.getClass().getName(),
				method.getName());
	}

	/**
	 * 
	 * @description: 对用户的身份证信息进行处理,*代替
	 * @param idNumber
	 * @return
	 */
	public static Object getIDNumber(String idNumber) {
		String tmp = "";
		if (idNumber != null && idNumber.length() > 4) {
			int length = idNumber.length();
			for (int i = 0; i < length - 4; i++) {
				tmp += "*";
			}
			tmp += idNumber.substring(length - 4);
		} else {
			tmp = idNumber;
		}
		return tmp;
	}

	/**
	 * 获取两个时间的相差分
	 * 
	 * @param sTime
	 * @param eTime
	 * @return
	 * @throws Exception
	 */
	public static Integer getTheMinutesBetweenTime(String sTime, String eTime) {
		try {
			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(
					"yyyy-M-d HH:mm:ss");
			java.util.Date start = sdf.parse(sTime);
			java.util.Date end = sdf.parse(eTime);
			long cha = end.getTime() - start.getTime();
			Long result = cha / (1000 * 60);
			return result.intValue();
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * 通过验证文件头部信息，十六进制信息，取前4位判断图片
	 * 
	 * @param b
	 * @param customTypes
	 * @return
	 */
	public static boolean validateType(byte[] b, String customTypes) {
		if (b != null) {
			int size = b.length;
			String hex = null;
			StringBuilder contentType = new StringBuilder();
			for (int i = 0; i < size; i++) {
				hex = Integer.toHexString(b[i] & 0xFF);
				if (hex.length() == 1) {
					hex = "0" + hex;
				}
				contentType.append(hex);
				if (i > 2)
					break;
			}
			if (customTypes.indexOf(contentType.toString()) > -1) {
				return Boolean.TRUE;
			} else if (contentType.toString().substring(0, 4).equals("424d")) {// bmp图片
				return Boolean.TRUE;
			}
		}
		return Boolean.FALSE;
	}

	/**
	 * 缩放图片
	 * 
	 * @param data
	 * @return
	 */
	@SuppressWarnings({ "static-access", "unused" })
	private static byte[] imageNarrow(byte[] data) {
		ByteArrayInputStream is = new ByteArrayInputStream(data);

		BufferedImage src = null;
		ByteArrayOutputStream out = null;
		ImageWriter imgWrier;
		ImageWriteParam imgWriteParams;

		// 指定写图片的方式为 jpg
		imgWrier = ImageIO.getImageWritersByFormatName("jpg").next();
		imgWriteParams = new javax.imageio.plugins.jpeg.JPEGImageWriteParam(
				null);
		// 要使用压缩，必须指定压缩方式为MODE_EXPLICIT
		imgWriteParams.setCompressionMode(imgWriteParams.MODE_EXPLICIT);
		// 这里指定压缩的程度，参数qality是取值0~1范围内，
		imgWriteParams.setCompressionQuality((float) 0.99);

		imgWriteParams.setProgressiveMode(imgWriteParams.MODE_DISABLED);
		ColorModel colorModel = ColorModel.getRGBdefault();
		// 指定压缩时使用的色彩模式
		imgWriteParams.setDestinationType(new javax.imageio.ImageTypeSpecifier(
				colorModel, colorModel.createCompatibleSampleModel(16, 16)));

		try {
			src = ImageIO.read(is);
			out = new ByteArrayOutputStream(data.length);

			imgWrier.reset();
			// 必须先指定 out值，才能调用write方法, ImageOutputStream可以通过任何 OutputStream构造
			imgWrier.setOutput(ImageIO.createImageOutputStream(out));
			// 调用write方法，就可以向输入流写图片
			imgWrier.write(null, new IIOImage(src, null, null), imgWriteParams);

			out.flush();
			out.close();
			is.close();
			data = out.toByteArray();
			return data;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 获取系统时间
	 * 
	 * @return
	 * @author icesummer
	 * @date 2015-03-12
	 */
	public static Date getTime() {
		// 获取上海时间时区
		Calendar calendar = Calendar.getInstance(TimeZone
				.getTimeZone("Asia/Shanghai"));
		return calendar.getTime();
	}

	/**
	 * 判断时间是否超过sec秒钟
	 * 
	 * @param date
	 * @author icesummer
	 * @param sec
	 *            超时秒数
	 * @date 2015-03-12
	 */
	public static boolean isTimeout(Date date, int sec) {
		Long diff = tools.getTime().getTime() - date.getTime();
		return (diff / (1000)) > sec;
	}

	public static long isTimeoutNow(Date date1, Date date2) {
		Long diff = date1.getTime() - date2.getTime();
		return diff;
	}

	/**
	 * 时间推迟
	 * 
	 * @param date
	 * @param sec
	 *            秒
	 * @return @Date
	 * @author icesummer
	 * @date 2015-07-13
	 */
	public static Date setTimePutOff(Date date, Long sec) {
		Long putofflong = (date.getTime() + sec * 1000);
		Date enddate = new Date(putofflong);
		return enddate;
	}

	/**
	 * 时间推迟
	 * 
	 * @param date
	 * @param seconds
	 * @return @String
	 * @author icesummer
	 * @date 2015-07-13
	 */
	public static String setTimePutOffStr(Date date, Long seconds) {
		Date d = setTimePutOff(date, seconds);
		return getYyyyMMddHHmmssSDF().format(d);
	}

	/**
	 * 服务器IP地址
	 * 
	 * @return
	 */
	public static String getHostAddress() {
		try {
			return InetAddress.getLocalHost().getHostAddress();
		} catch (UnknownHostException e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 是否非本地环境
	 * 
	 * @return
	 */
	public static boolean isNot192_168ip() {
		String ip = getHostAddress();
		if (ip != null && ip.startsWith("192.168")) {
			return false;
		}
		return true;
	}

	/**
	 * 
	 * [判断指定方法是否为空]
	 * 
	 * @author LiBaozhen
	 * @date 2017-2-21 上午8:49:03 <br>
	 * @param str
	 * @return
	 */
	public static boolean isEmpty(Object str) {
		try {
			if (str == null || "".equals(str)) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			return true;
		}
	}

	/**
	 * 
	 * @description: 从request中获取请求的IP
	 * @param request
	 *            :HttpServletRequest
	 * @return ip: String
	 */
	public static String getIpAddress(HttpServletRequest request) {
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
	 * 计算两个经纬度之间的距离
	 * 
	 * @param lat1
	 * @param lng1
	 * @param lat2
	 * @param lng2
	 * @return
	 */
	public static double GetDistance(double lat1, double lng1, double lat2,
			double lng2) {
		double radLat1 = rad(lat1);
		double radLat2 = rad(lat2);
		double a = radLat1 - radLat2;
		double b = rad(lng1) - rad(lng2);
		double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2)
				+ Math.cos(radLat1) * Math.cos(radLat2)
				* Math.pow(Math.sin(b / 2), 2)));
		s = s * EARTH_RADIUS;
		s = Math.round(s * 1000);
		return s;
	}

}
