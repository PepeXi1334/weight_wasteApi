
package com.qrkj.tools;

import java.awt.image.BufferedImage;

import jp.sourceforge.qrcode.data.QRCodeImage;
/**   
* 类描述： 二维码图片工具
* @version    
 */
public class JrtjEwmCodeImage implements QRCodeImage{

 BufferedImage bufImg;  
    
    public JrtjEwmCodeImage(BufferedImage bufImg) {  
        this.bufImg = bufImg;  
    }  
      
    public int getHeight() {  
        return bufImg.getHeight();  
    }  
  
    public int getPixel(int x, int y) {  
        return bufImg.getRGB(x, y);  
    }  
  
    public int getWidth() {  
        return bufImg.getWidth();  
    }  
  
}