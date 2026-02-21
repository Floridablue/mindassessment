package com.entity.view;

import com.entity.ZixunshiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 咨询师
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-01-22 13:37:09
 */
@TableName("zixunshi")
public class ZixunshiView  extends ZixunshiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZixunshiView(){
	}
 
 	public ZixunshiView(ZixunshiEntity zixunshiEntity){
 	try {
			BeanUtils.copyProperties(this, zixunshiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
