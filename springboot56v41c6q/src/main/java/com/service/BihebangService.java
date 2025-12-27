package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.BihebangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.BihebangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.BihebangView;


/**
 * 必喝榜
 *
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface BihebangService extends IService<BihebangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BihebangVO> selectListVO(Wrapper<BihebangEntity> wrapper);
   	
   	BihebangVO selectVO(@Param("ew") Wrapper<BihebangEntity> wrapper);
   	
   	List<BihebangView> selectListView(Wrapper<BihebangEntity> wrapper);
   	
   	BihebangView selectView(@Param("ew") Wrapper<BihebangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<BihebangEntity> wrapper);

   	

}

