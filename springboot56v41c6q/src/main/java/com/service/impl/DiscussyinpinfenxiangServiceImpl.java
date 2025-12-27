package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscussyinpinfenxiangDao;
import com.entity.DiscussyinpinfenxiangEntity;
import com.service.DiscussyinpinfenxiangService;
import com.entity.vo.DiscussyinpinfenxiangVO;
import com.entity.view.DiscussyinpinfenxiangView;

@Service("discussyinpinfenxiangService")
public class DiscussyinpinfenxiangServiceImpl extends ServiceImpl<DiscussyinpinfenxiangDao, DiscussyinpinfenxiangEntity> implements DiscussyinpinfenxiangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyinpinfenxiangEntity> page = this.selectPage(
                new Query<DiscussyinpinfenxiangEntity>(params).getPage(),
                new EntityWrapper<DiscussyinpinfenxiangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyinpinfenxiangEntity> wrapper) {
		  Page<DiscussyinpinfenxiangView> page =new Query<DiscussyinpinfenxiangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussyinpinfenxiangVO> selectListVO(Wrapper<DiscussyinpinfenxiangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussyinpinfenxiangVO selectVO(Wrapper<DiscussyinpinfenxiangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussyinpinfenxiangView> selectListView(Wrapper<DiscussyinpinfenxiangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyinpinfenxiangView selectView(Wrapper<DiscussyinpinfenxiangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
