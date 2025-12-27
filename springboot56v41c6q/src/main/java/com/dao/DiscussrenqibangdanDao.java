package com.dao;

import com.entity.DiscussrenqibangdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussrenqibangdanVO;
import com.entity.view.DiscussrenqibangdanView;


/**
 * 人气榜单评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
public interface DiscussrenqibangdanDao extends BaseMapper<DiscussrenqibangdanEntity> {
	
	List<DiscussrenqibangdanVO> selectListVO(@Param("ew") Wrapper<DiscussrenqibangdanEntity> wrapper);
	
	DiscussrenqibangdanVO selectVO(@Param("ew") Wrapper<DiscussrenqibangdanEntity> wrapper);
	
	List<DiscussrenqibangdanView> selectListView(@Param("ew") Wrapper<DiscussrenqibangdanEntity> wrapper);

	List<DiscussrenqibangdanView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussrenqibangdanEntity> wrapper);

	
	DiscussrenqibangdanView selectView(@Param("ew") Wrapper<DiscussrenqibangdanEntity> wrapper);
	

}
