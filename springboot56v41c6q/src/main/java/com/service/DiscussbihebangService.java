package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussbihebangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussbihebangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussbihebangView;


/**
 * 必喝榜评论表
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscussbihebangService extends IService<DiscussbihebangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussbihebangVO> selectListVO(Wrapper<DiscussbihebangEntity> wrapper);
   	
   	DiscussbihebangVO selectVO(@Param("ew") Wrapper<DiscussbihebangEntity> wrapper);
   	
   	List<DiscussbihebangView> selectListView(Wrapper<DiscussbihebangEntity> wrapper);
   	
   	DiscussbihebangView selectView(@Param("ew") Wrapper<DiscussbihebangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussbihebangEntity> wrapper);

   	

}

