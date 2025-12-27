package com.entity.view;

import com.entity.DiscussbihebangEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 必喝榜评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
@TableName("discussbihebang")
public class DiscussbihebangView  extends DiscussbihebangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussbihebangView(){
	}
 
 	public DiscussbihebangView(DiscussbihebangEntity discussbihebangEntity){
 	try {
			BeanUtils.copyProperties(this, discussbihebangEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
