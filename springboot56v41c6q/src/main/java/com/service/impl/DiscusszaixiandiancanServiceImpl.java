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


import com.dao.DiscusszaixiandiancanDao;
import com.entity.DiscusszaixiandiancanEntity;
import com.service.DiscusszaixiandiancanService;
import com.entity.vo.DiscusszaixiandiancanVO;
import com.entity.view.DiscusszaixiandiancanView;

@Service("discusszaixiandiancanService")
public class DiscusszaixiandiancanServiceImpl extends ServiceImpl<DiscusszaixiandiancanDao, DiscusszaixiandiancanEntity> implements DiscusszaixiandiancanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusszaixiandiancanEntity> page = this.selectPage(
                new Query<DiscusszaixiandiancanEntity>(params).getPage(),
                new EntityWrapper<DiscusszaixiandiancanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusszaixiandiancanEntity> wrapper) {
		  Page<DiscusszaixiandiancanView> page =new Query<DiscusszaixiandiancanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscusszaixiandiancanVO> selectListVO(Wrapper<DiscusszaixiandiancanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusszaixiandiancanVO selectVO(Wrapper<DiscusszaixiandiancanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusszaixiandiancanView> selectListView(Wrapper<DiscusszaixiandiancanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusszaixiandiancanView selectView(Wrapper<DiscusszaixiandiancanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
