package com.dao;

import com.entity.BihebangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.BihebangVO;
import com.entity.view.BihebangView;


/**
 * 必喝榜
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface BihebangDao extends BaseMapper<BihebangEntity> {
	
	List<BihebangVO> selectListVO(@Param("ew") Wrapper<BihebangEntity> wrapper);
	
	BihebangVO selectVO(@Param("ew") Wrapper<BihebangEntity> wrapper);
	
	List<BihebangView> selectListView(@Param("ew") Wrapper<BihebangEntity> wrapper);

	List<BihebangView> selectListView(Pagination page,@Param("ew") Wrapper<BihebangEntity> wrapper);

	
	BihebangView selectView(@Param("ew") Wrapper<BihebangEntity> wrapper);
	

}
