package com.dao;

import com.entity.RenqibangdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.RenqibangdanVO;
import com.entity.view.RenqibangdanView;


/**
 * 人气TOP榜
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface RenqibangdanDao extends BaseMapper<RenqibangdanEntity> {
	
	List<RenqibangdanVO> selectListVO(@Param("ew") Wrapper<RenqibangdanEntity> wrapper);
	
	RenqibangdanVO selectVO(@Param("ew") Wrapper<RenqibangdanEntity> wrapper);
	
	List<RenqibangdanView> selectListView(@Param("ew") Wrapper<RenqibangdanEntity> wrapper);

	List<RenqibangdanView> selectListView(Pagination page,@Param("ew") Wrapper<RenqibangdanEntity> wrapper);

	
	RenqibangdanView selectView(@Param("ew") Wrapper<RenqibangdanEntity> wrapper);
	

}
