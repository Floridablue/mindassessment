package com.entity.model;

import com.entity.XinqingrijiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 心情日记
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-01-22 13:37:10
 */
public class XinqingrijiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 心情
	 */
	
	private String xinqing;
		
	/**
	 * 心情日记
	 */
	
	private String xinqingriji;
		
	/**
	 * 用户id
	 */
	
	private Long userid;
				
	
	/**
	 * 设置：心情
	 */
	 
	public void setXinqing(String xinqing) {
		this.xinqing = xinqing;
	}
	
	/**
	 * 获取：心情
	 */
	public String getXinqing() {
		return xinqing;
	}
				
	
	/**
	 * 设置：心情日记
	 */
	 
	public void setXinqingriji(String xinqingriji) {
		this.xinqingriji = xinqingriji;
	}
	
	/**
	 * 获取：心情日记
	 */
	public String getXinqingriji() {
		return xinqingriji;
	}
				
	
	/**
	 * 设置：用户id
	 */
	 
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	/**
	 * 获取：用户id
	 */
	public Long getUserid() {
		return userid;
	}
			
}
