package com.dao;

import com.entity.YinpinfenxiangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YinpinfenxiangVO;
import com.entity.view.YinpinfenxiangView;


/**
 * 饮品分享
 * 
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
public interface YinpinfenxiangDao extends BaseMapper<YinpinfenxiangEntity> {
	
	List<YinpinfenxiangVO> selectListVO(@Param("ew") Wrapper<YinpinfenxiangEntity> wrapper);
	
	YinpinfenxiangVO selectVO(@Param("ew") Wrapper<YinpinfenxiangEntity> wrapper);
	
	List<YinpinfenxiangView> selectListView(@Param("ew") Wrapper<YinpinfenxiangEntity> wrapper);

	List<YinpinfenxiangView> selectListView(Pagination page,@Param("ew") Wrapper<YinpinfenxiangEntity> wrapper);

	
	YinpinfenxiangView selectView(@Param("ew") Wrapper<YinpinfenxiangEntity> wrapper);
	

}
