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


import com.dao.BihebangDao;
import com.entity.BihebangEntity;
import com.service.BihebangService;
import com.entity.vo.BihebangVO;
import com.entity.view.BihebangView;

@Service("bihebangService")
public class BihebangServiceImpl extends ServiceImpl<BihebangDao, BihebangEntity> implements BihebangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<BihebangEntity> page = this.selectPage(
                new Query<BihebangEntity>(params).getPage(),
                new EntityWrapper<BihebangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<BihebangEntity> wrapper) {
		  Page<BihebangView> page =new Query<BihebangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<BihebangVO> selectListVO(Wrapper<BihebangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public BihebangVO selectVO(Wrapper<BihebangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<BihebangView> selectListView(Wrapper<BihebangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public BihebangView selectView(Wrapper<BihebangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
