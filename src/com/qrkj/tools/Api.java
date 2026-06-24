package com.qrkj.tools;
import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientHandlerException;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.UniformInterfaceException;
import com.sun.jersey.api.client.WebResource;
import com.sun.jersey.api.client.filter.HTTPBasicAuthFilter;
import com.sun.jersey.core.util.MultivaluedMapImpl;

import java.util.logging.Level;
import java.util.logging.Logger;

import javax.ws.rs.core.MediaType;

import org.json.JSONException;
import org.json.JSONObject;

public class Api {
	public static final String SMS_KEY = "";
	public static final String SMS_PASSWORD = "3fb66825bf5e8971b2f6efbd5cb36c9d";
	public static final String SMS_SIGN = "【七日科技】";
	 public static String sendSMS(String phoneNum,String content){
	    	String resultMsg = "";
	    	try {
		    	content += SMS_SIGN;
		        Client client = Client.create();
		        client.addFilter(new HTTPBasicAuthFilter("api",SMS_PASSWORD));
		        WebResource webResource = client.resource("http://sms-api.luosimao.com/v1/send.json");
		        MultivaluedMapImpl formData = new MultivaluedMapImpl();
		        formData.add("mobile", phoneNum);
		        formData.add("message", content);
		        ClientResponse response = webResource.type(MediaType.APPLICATION_FORM_URLENCODED).post(ClientResponse.class, formData);
		        resultMsg = response.getEntity(String.class);
		        int status = response.getStatus();//服务器响应状态码
				if(status != 200) {
					resultMsg = "{'error':-1,'msg':'短信服务器请求失败,状态码:" + status + "!'}";
				}
			} catch (UniformInterfaceException e) {
				resultMsg = "{'error':-1,'msg':'短信服务器请求失败!'}";
			} catch (ClientHandlerException e) {
				resultMsg = "{'error':-1,'msg':'短信服务器请求失败!'}";
			} catch(Exception e) {
				resultMsg = "{'error':-1,'msg':'查询余额出现未知错误!'}";
			}
	        return resultMsg;
	    }
}
