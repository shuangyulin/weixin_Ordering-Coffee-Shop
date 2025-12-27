package com.dao;

import com.entity.DiscussbihebangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussbihebangVO;
import com.entity.view.DiscussbihebangView;


/**
 * 必喝榜评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscussbihebangDao extends BaseMapper<DiscussbihebangEntity> {
	
	List<DiscussbihebangVO> selectListVO(@Param("ew") Wrapper<DiscussbihebangEntity> wrapper);
	
	DiscussbihebangVO selectVO(@Param("ew") Wrapper<DiscussbihebangEntity> wrapper);
	
	List<DiscussbihebangView> selectListView(@Param("ew") Wrapper<DiscussbihebangEntity> wrapper);

	List<DiscussbihebangView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussbihebangEntity> wrapper);

	
	DiscussbihebangView selectView(@Param("ew") Wrapper<DiscussbihebangEntity> wrapper);
	

}
