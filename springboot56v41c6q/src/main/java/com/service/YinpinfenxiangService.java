package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YinpinfenxiangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YinpinfenxiangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YinpinfenxiangView;


/**
 * 饮品分享
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface YinpinfenxiangService extends IService<YinpinfenxiangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YinpinfenxiangVO> selectListVO(Wrapper<YinpinfenxiangEntity> wrapper);
   	
   	YinpinfenxiangVO selectVO(@Param("ew") Wrapper<YinpinfenxiangEntity> wrapper);
   	
   	List<YinpinfenxiangView> selectListView(Wrapper<YinpinfenxiangEntity> wrapper);
   	
   	YinpinfenxiangView selectView(@Param("ew") Wrapper<YinpinfenxiangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YinpinfenxiangEntity> wrapper);

   	

}

