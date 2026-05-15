package com.entity.view;

import com.entity.GaodianxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 商品信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-05-10 00:00:56
 */
@TableName("gaodianxinxi")
public class GaodianxinxiView  extends GaodianxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GaodianxinxiView(){
	}
 
 	public GaodianxinxiView(GaodianxinxiEntity gaodianxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, gaodianxinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
