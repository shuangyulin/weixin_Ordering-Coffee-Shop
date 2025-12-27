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


import com.dao.ZaixiandiancanDao;
import com.entity.ZaixiandiancanEntity;
import com.service.ZaixiandiancanService;
import com.entity.vo.ZaixiandiancanVO;
import com.entity.view.ZaixiandiancanView;

@Service("zaixiandiancanService")
public class ZaixiandiancanServiceImpl extends ServiceImpl<ZaixiandiancanDao, ZaixiandiancanEntity> implements ZaixiandiancanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZaixiandiancanEntity> page = this.selectPage(
                new Query<ZaixiandiancanEntity>(params).getPage(),
                new EntityWrapper<ZaixiandiancanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZaixiandiancanEntity> wrapper) {
		  Page<ZaixiandiancanView> page =new Query<ZaixiandiancanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZaixiandiancanVO> selectListVO(Wrapper<ZaixiandiancanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZaixiandiancanVO selectVO(Wrapper<ZaixiandiancanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZaixiandiancanView> selectListView(Wrapper<ZaixiandiancanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZaixiandiancanView selectView(Wrapper<ZaixiandiancanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
