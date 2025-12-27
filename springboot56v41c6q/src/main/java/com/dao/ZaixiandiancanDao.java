package com.dao;

import com.entity.ZaixiandiancanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZaixiandiancanVO;
import com.entity.view.ZaixiandiancanView;


/**
 * 在线点餐
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface ZaixiandiancanDao extends BaseMapper<ZaixiandiancanEntity> {
	
	List<ZaixiandiancanVO> selectListVO(@Param("ew") Wrapper<ZaixiandiancanEntity> wrapper);
	
	ZaixiandiancanVO selectVO(@Param("ew") Wrapper<ZaixiandiancanEntity> wrapper);
	
	List<ZaixiandiancanView> selectListView(@Param("ew") Wrapper<ZaixiandiancanEntity> wrapper);

	List<ZaixiandiancanView> selectListView(Pagination page,@Param("ew") Wrapper<ZaixiandiancanEntity> wrapper);

	
	ZaixiandiancanView selectView(@Param("ew") Wrapper<ZaixiandiancanEntity> wrapper);
	

}
