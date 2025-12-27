package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZaixiandiancanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZaixiandiancanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZaixiandiancanView;


/**
 * 在线点餐
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface ZaixiandiancanService extends IService<ZaixiandiancanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZaixiandiancanVO> selectListVO(Wrapper<ZaixiandiancanEntity> wrapper);
   	
   	ZaixiandiancanVO selectVO(@Param("ew") Wrapper<ZaixiandiancanEntity> wrapper);
   	
   	List<ZaixiandiancanView> selectListView(Wrapper<ZaixiandiancanEntity> wrapper);
   	
   	ZaixiandiancanView selectView(@Param("ew") Wrapper<ZaixiandiancanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZaixiandiancanEntity> wrapper);

   	

}

