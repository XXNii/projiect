package com.entity.view;

import com.entity.GaodianfenleiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 商品分类
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-05-10 00:00:56
 */
@TableName("gaodianfenlei")
public class GaodianfenleiView  extends GaodianfenleiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GaodianfenleiView(){
	}
 
 	public GaodianfenleiView(GaodianfenleiEntity gaodianfenleiEntity){
 	try {
			BeanUtils.copyProperties(this, gaodianfenleiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
