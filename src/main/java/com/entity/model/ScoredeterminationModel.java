package com.entity.model;

import com.entity.ScoredeterminationEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 测评判定
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-01-22 13:37:10
 */
public class ScoredeterminationModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 最低分数
	 */
	
	private Integer score;
		
	/**
	 * 测评判定
	 */
	
	private String determine;
		
	/**
	 * 试卷id
	 */
	
	private String paperid;
		
	/**
	 * 健康建议
	 */
	
	private String analysis;
				
	
	/**
	 * 设置：最低分数
	 */
	 
	public void setScore(Integer score) {
		this.score = score;
	}
	
	/**
	 * 获取：最低分数
	 */
	public Integer getScore() {
		return score;
	}
				
	
	/**
	 * 设置：测评判定
	 */
	 
	public void setDetermine(String determine) {
		this.determine = determine;
	}
	
	/**
	 * 获取：测评判定
	 */
	public String getDetermine() {
		return determine;
	}
				
	
	/**
	 * 设置：试卷id
	 */
	 
	public void setPaperid(String paperid) {
		this.paperid = paperid;
	}
	
	/**
	 * 获取：试卷id
	 */
	public String getPaperid() {
		return paperid;
	}
				
	
	/**
	 * 设置：健康建议
	 */
	 
	public void setAnalysis(String analysis) {
		this.analysis = analysis;
	}
	
	/**
	 * 获取：健康建议
	 */
	public String getAnalysis() {
		return analysis;
	}
			
}
