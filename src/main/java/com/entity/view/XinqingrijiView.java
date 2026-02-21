package com.entity.view;

import com.entity.XinqingrijiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 心情日记
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-01-22 13:37:10
 */
@TableName("xinqingriji")
public class XinqingrijiView  extends XinqingrijiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XinqingrijiView(){
	}
 
 	public XinqingrijiView(XinqingrijiEntity xinqingrijiEntity){
 	try {
			BeanUtils.copyProperties(this, xinqingrijiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
