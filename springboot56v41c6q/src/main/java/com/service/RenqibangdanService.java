package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.RenqibangdanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.RenqibangdanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.RenqibangdanView;


/**
 * 人气TOP榜
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface RenqibangdanService extends IService<RenqibangdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<RenqibangdanVO> selectListVO(Wrapper<RenqibangdanEntity> wrapper);
   	
   	RenqibangdanVO selectVO(@Param("ew") Wrapper<RenqibangdanEntity> wrapper);
   	
   	List<RenqibangdanView> selectListView(Wrapper<RenqibangdanEntity> wrapper);
   	
   	RenqibangdanView selectView(@Param("ew") Wrapper<RenqibangdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<RenqibangdanEntity> wrapper);

   	

}

