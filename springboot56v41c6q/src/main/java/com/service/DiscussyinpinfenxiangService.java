package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussyinpinfenxiangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussyinpinfenxiangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussyinpinfenxiangView;


/**
 * 饮品分享评论表
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscussyinpinfenxiangService extends IService<DiscussyinpinfenxiangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyinpinfenxiangVO> selectListVO(Wrapper<DiscussyinpinfenxiangEntity> wrapper);
   	
   	DiscussyinpinfenxiangVO selectVO(@Param("ew") Wrapper<DiscussyinpinfenxiangEntity> wrapper);
   	
   	List<DiscussyinpinfenxiangView> selectListView(Wrapper<DiscussyinpinfenxiangEntity> wrapper);
   	
   	DiscussyinpinfenxiangView selectView(@Param("ew") Wrapper<DiscussyinpinfenxiangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyinpinfenxiangEntity> wrapper);

   	

}

