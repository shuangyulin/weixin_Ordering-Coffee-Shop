package com.dao;

import com.entity.DiscussyinpinfenxiangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussyinpinfenxiangVO;
import com.entity.view.DiscussyinpinfenxiangView;


/**
 * 饮品分享评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscussyinpinfenxiangDao extends BaseMapper<DiscussyinpinfenxiangEntity> {
	
	List<DiscussyinpinfenxiangVO> selectListVO(@Param("ew") Wrapper<DiscussyinpinfenxiangEntity> wrapper);
	
	DiscussyinpinfenxiangVO selectVO(@Param("ew") Wrapper<DiscussyinpinfenxiangEntity> wrapper);
	
	List<DiscussyinpinfenxiangView> selectListView(@Param("ew") Wrapper<DiscussyinpinfenxiangEntity> wrapper);

	List<DiscussyinpinfenxiangView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyinpinfenxiangEntity> wrapper);

	
	DiscussyinpinfenxiangView selectView(@Param("ew") Wrapper<DiscussyinpinfenxiangEntity> wrapper);
	

}
