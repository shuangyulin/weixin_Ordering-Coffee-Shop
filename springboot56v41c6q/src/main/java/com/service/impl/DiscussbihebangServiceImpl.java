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


import com.dao.DiscussbihebangDao;
import com.entity.DiscussbihebangEntity;
import com.service.DiscussbihebangService;
import com.entity.vo.DiscussbihebangVO;
import com.entity.view.DiscussbihebangView;

@Service("discussbihebangService")
public class DiscussbihebangServiceImpl extends ServiceImpl<DiscussbihebangDao, DiscussbihebangEntity> implements DiscussbihebangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussbihebangEntity> page = this.selectPage(
                new Query<DiscussbihebangEntity>(params).getPage(),
                new EntityWrapper<DiscussbihebangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussbihebangEntity> wrapper) {
		  Page<DiscussbihebangView> page =new Query<DiscussbihebangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussbihebangVO> selectListVO(Wrapper<DiscussbihebangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussbihebangVO selectVO(Wrapper<DiscussbihebangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussbihebangView> selectListView(Wrapper<DiscussbihebangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussbihebangView selectView(Wrapper<DiscussbihebangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
