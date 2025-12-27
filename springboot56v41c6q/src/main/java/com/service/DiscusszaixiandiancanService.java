package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusszaixiandiancanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusszaixiandiancanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusszaixiandiancanView;


/**
 * 在线点餐评论表
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscusszaixiandiancanService extends IService<DiscusszaixiandiancanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusszaixiandiancanVO> selectListVO(Wrapper<DiscusszaixiandiancanEntity> wrapper);
   	
   	DiscusszaixiandiancanVO selectVO(@Param("ew") Wrapper<DiscusszaixiandiancanEntity> wrapper);
   	
   	List<DiscusszaixiandiancanView> selectListView(Wrapper<DiscusszaixiandiancanEntity> wrapper);
   	
   	DiscusszaixiandiancanView selectView(@Param("ew") Wrapper<DiscusszaixiandiancanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusszaixiandiancanEntity> wrapper);

   	

}

