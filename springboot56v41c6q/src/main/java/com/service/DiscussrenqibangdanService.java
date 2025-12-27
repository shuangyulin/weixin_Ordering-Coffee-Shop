package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussrenqibangdanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussrenqibangdanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussrenqibangdanView;


/**
 * 人气榜单评论表
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscussrenqibangdanService extends IService<DiscussrenqibangdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussrenqibangdanVO> selectListVO(Wrapper<DiscussrenqibangdanEntity> wrapper);
   	
   	DiscussrenqibangdanVO selectVO(@Param("ew") Wrapper<DiscussrenqibangdanEntity> wrapper);
   	
   	List<DiscussrenqibangdanView> selectListView(Wrapper<DiscussrenqibangdanEntity> wrapper);
   	
   	DiscussrenqibangdanView selectView(@Param("ew") Wrapper<DiscussrenqibangdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussrenqibangdanEntity> wrapper);

   	

}

