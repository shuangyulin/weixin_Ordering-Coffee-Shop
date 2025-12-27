package com.entity.view;

import com.entity.BihebangEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 必喝榜
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
@TableName("bihebang")
public class BihebangView  extends BihebangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public BihebangView(){
	}
 
 	public BihebangView(BihebangEntity bihebangEntity){
 	try {
			BeanUtils.copyProperties(this, bihebangEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
