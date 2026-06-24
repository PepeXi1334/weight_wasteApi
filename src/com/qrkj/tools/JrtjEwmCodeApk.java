package com.qrkj.tools;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;

import jp.sourceforge.qrcode.QRCodeDecoder;
import jp.sourceforge.qrcode.exception.DecodingFailedException;

import org.apache.http.HttpResponse;

import com.swetake.util.Qrcode;

import sun.util.logging.resources.logging;

/**
 * 类描述： 二维码生成工具类
 * 
 * @version
 * 
 */

public class JrtjEwmCodeApk {
	// 基本参数
	private static String imgType = "png";// 二维码图片格式
	private static int size = 10;// 二维码尺寸
	private String codeType = "utf-8";
	// 设置二维码中间图片的宽高
	private int imageWidth = 80;
	private int imageHeight = 80;

	/**
	 * 
	 * 方法名称：生成二维码(QRCode)图片 描述: 存储内容,图片路径 ,图片类型,二维码尺寸
	 */

	public BufferedImage encoderQRCode(String content, String imgPath,
			String imgType, int size, HttpServletResponse response) {

		try {
			BufferedImage bufImg = this.qRCodeCommon(content, imgType, size);

			// 在二维码中间加入图片
//			createPhotoAtCenter(bufImg, imgPath);
//			File imgFile = new File(imgPath);
			// 生成二维码QRCode图片
			ImageIO.write(bufImg, imgType, response.getOutputStream());

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;

	}

	// 商品本地专用
	public boolean goodsQRCode(String content, String imgPath, String imgType,
			int size) {
		boolean flg = false;
		try {
			BufferedImage bufImg = this
					.goodsRCodeCommon(content, imgType, size);
			// 在二维码中间加入图片
			// createPhotoAtCenter(bufImg);
			File imgFile = new File(imgPath);
			// 生成二维码QRCode图片
			ImageIO.write(bufImg, imgType, imgFile);
			flg = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flg;
	}

	/**
	 * 
	 * 方法名称：生成二维码(QRCode)图片 创建时间：Jul 23, 2015 3:41:48 PM
	 * 
	 * @Title: encoderQRCode
	 * @param @param content 存储内容
	 * @param @param output 输出流
	 * @param @param imgType 图片类型
	 * @param @param size 二维码尺寸
	 */

	public void encoderQRCode(String content, OutputStream output,
			String imgType, String image, int size) {

		try {

			BufferedImage bufImg = this.qRCodeCommon(content, imgType, size);

			// 在二维码中间加入图片
			createPhotoAtCenter(bufImg, image);

			// 生成二维码QRCode图片

			ImageIO.write(bufImg, imgType, output);

		} catch (Exception e) {

			e.printStackTrace();

		}

	}

	/**
	 * 
	 * 方法名称：生成二维码(QRCode)图片的公共方法
	 * 
	 * @param @param content 存储内容
	 * @param @param imgType 图片类型
	 * @param @param size 二维码尺寸
	 */
	public BufferedImage qRCodeCommon(String content, String imgType, int size) {
		BufferedImage bufImg = null;
		try {
			Qrcode qrcodeHandler = new Qrcode();
			// 设置二维码排错率，可选L(7%)、M(15%)、Q(25%)、H(30%)，排错率越高可存储的信息越少，但对二维码清晰度的要求越小
			qrcodeHandler.setQrcodeErrorCorrect('L');
			qrcodeHandler.setQrcodeEncodeMode('B');
			// 设置设置二维码尺寸，取值范围1-40，值越大尺寸越大，可存储的信息越大
			qrcodeHandler.setQrcodeVersion(size);
			// 获得内容的字节数组，设置编码格式
			byte[] contentBytes = content.toString().getBytes(codeType);
			// 图片尺寸
			int imgSize = 70 + 12 * (size - 1);
			bufImg = new BufferedImage(imgSize, imgSize,
					BufferedImage.TYPE_INT_RGB);
			Graphics2D gs = bufImg.createGraphics();
			// 设置背景颜色
			gs.setBackground(Color.WHITE);
			gs.clearRect(0, 0, imgSize, imgSize);
			// 设定图像颜色> BLACK
			// gs.setColor(Color.RED); //红色
			// gs.setColor(Color.BLUE);//蓝色
			gs.setColor(Color.BLACK); // 黑色

			// 设置偏移量，不设置可能导致解析出错
			int pixoff = 2;
			// 输出内容> 二维码
			if (contentBytes.length > 0 && contentBytes.length < 800) {
				boolean[][] codeOut = qrcodeHandler.calQrcode(contentBytes);
				for (int i = 0; i < codeOut.length; i++) {
					for (int j = 0; j < codeOut.length; j++) {
						if (codeOut[j][i]) {
							gs.fillRect(j * 3 + pixoff, i * 3 + pixoff, 3, 3);
						}
					}
				}
			} else {
				throw new Exception("QRCode content bytes length = "
						+ contentBytes.length + " not in [0, 800].");
			}
			gs.dispose();
			bufImg.flush();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bufImg;
	}

	/**
	 * 
	 * 方法名称：商品本地专用生成二维码
	 */

	private BufferedImage goodsRCodeCommon(String content, String imgType,
			int size) {
		BufferedImage bufImg = null;
		try {
			Qrcode qrcodeHandler = new Qrcode();
			// 设置二维码排错率，可选L(7%)、M(15%)、Q(25%)、H(30%)，排错率越高可存储的信息越少，但对二维码清晰度的要求越小
			qrcodeHandler.setQrcodeErrorCorrect('L');
			qrcodeHandler.setQrcodeEncodeMode('B');
			// 设置设置二维码尺寸，取值范围1-40，值越大尺寸越大，可存储的信息越大
			qrcodeHandler.setQrcodeVersion(size);
			// 获得内容的字节数组，设置编码格式
			byte[] contentBytes = content.toString().getBytes(codeType);
			// 图片尺寸
			int imgSize = 67 + 12 * (size - 1);
			bufImg = new BufferedImage(imgSize, imgSize,
					BufferedImage.TYPE_INT_RGB);
			Graphics2D gs = bufImg.createGraphics();
			// 设置背景颜色
			gs.setBackground(Color.WHITE);
			gs.clearRect(0, 0, imgSize, imgSize);
			// 设定图像颜色> BLACK
			// gs.setColor(Color.RED); //红色
			// gs.setColor(Color.BLUE);//蓝色
			gs.setColor(Color.BLACK); // 黑色

			// 设置偏移量，不设置可能导致解析出错
			int pixoff = 2;
			// 输出内容> 二维码
			if (contentBytes.length > 0 && contentBytes.length < 800) {
				boolean[][] codeOut = qrcodeHandler.calQrcode(contentBytes);
				for (int i = 0; i < codeOut.length; i++) {
					for (int j = 0; j < codeOut.length; j++) {
						if (codeOut[j][i]) {
							gs.fillRect(j * 3 + pixoff, i * 3 + pixoff, 3, 3);
						}
					}
				}
			} else {
				throw new Exception("QRCode content bytes length = "
						+ contentBytes.length + " not in [0, 800].");
			}
			gs.dispose();
			bufImg.flush();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bufImg;
	}

	/**
	 * 
	 * 方法名称： 解析二维码（QRCode） 描述: 创建人：kiss0712008
	 */

	public String decoderQRCode(String imgPath) {
		// QRCode 二维码图片的文件
		File imageFile = new File(imgPath);
		BufferedImage bufImg = null;
		String content = null;
		try {
			bufImg = ImageIO.read(imageFile);
			QRCodeDecoder decoder = new QRCodeDecoder();
			content = new String(decoder.decode(new JrtjEwmCodeImage(bufImg)),
					codeType);
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
		} catch (DecodingFailedException dfe) {
			System.out.println("Error: " + dfe.getMessage());
			dfe.printStackTrace();
		}
		return content;
	}

	/**
	 * 
	 * 方法名称： 解析二维码（QRCode） 描述: 创建人：kiss0712008
	 */
	public String decoderQRCode(InputStream input) {
		BufferedImage bufImg = null;
		String content = null;
		try {
			bufImg = ImageIO.read(input);
			QRCodeDecoder decoder = new QRCodeDecoder();
			content = new String(decoder.decode(new JrtjEwmCodeImage(bufImg)),
					codeType);
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
		} catch (DecodingFailedException dfe) {
			System.out.println("Error: " + dfe.getMessage());
			dfe.printStackTrace();
		}
		return content;
	}

	/**
	 * 
	 * 方法名称：在二维码中间加入图片 描述: 创建人：kiss0712008
	 */
	private BufferedImage createPhotoAtCenter(BufferedImage bufImg, String image)
			throws Exception {
		Image im = ImageIO.read(new File(image));
		Graphics2D g = bufImg.createGraphics();
		// 获取bufImg的中间位置
		int centerX = bufImg.getMinX() + bufImg.getWidth() / 2 - imageWidth / 2;
		int centerY = bufImg.getMinY() + bufImg.getHeight() / 2 - imageHeight
				/ 2;
		g.drawImage(im, centerX, centerY, imageWidth, imageHeight, null);
		g.dispose();
		bufImg.flush();
		return bufImg;
	}

	// 测试方法
	public static void main(String[] args) throws IOException {

		String imgPath = "D:\\IMG\\20170713\\0.jpg";

		String encoderContent = "http://3.aitedian.com/m2m?m=15880062631&type=11";
		// String encoderContent = "15880062631";

		JrtjEwmCodeApk handler = new JrtjEwmCodeApk();
		// 生成二维码
		// handler.encoderQRCode(encoderContent,imgPath, imgType, size);
		// handler.encoderQRCode(encoderContent, imgPath, "png");
		// 解析二维码
		String decoderContent = handler.decoderQRCode(imgPath);

		System.out.println("解析结果如下：");

		System.out.println(decoderContent);

	}

}
