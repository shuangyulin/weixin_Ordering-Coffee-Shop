package com.dao;

import com.entity.DiscusszaixiandiancanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusszaixiandiancanVO;
import com.entity.view.DiscusszaixiandiancanView;


/**
 * 在线点餐评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscusszaixiandiancanDao extends BaseMapper<DiscusszaixiandiancanEntity> {
	
	List<DiscusszaixiandiancanVO> selectListVO(@Param("ew") Wrapper<DiscusszaixiandiancanEntity> wrapper);
	
	DiscusszaixiandiancanVO selectVO(@Param("ew") Wrapper<DiscusszaixiandiancanEntity> wrapper);
	
	List<DiscusszaixiandiancanView> selectListView(@Param("ew") Wrapper<DiscusszaixiandiancanEntity> wrapper);

	List<DiscusszaixiandiancanView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusszaixiandiancanEntity> wrapper);

	
	DiscusszaixiandiancanView selectView(@Param("ew") Wrapper<DiscusszaixiandiancanEntity> wrapper);
	

}
