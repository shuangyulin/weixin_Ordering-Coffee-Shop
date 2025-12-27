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


import com.dao.RenqibangdanDao;
import com.entity.RenqibangdanEntity;
import com.service.RenqibangdanService;
import com.entity.vo.RenqibangdanVO;
import com.entity.view.RenqibangdanView;

@Service("renqibangdanService")
public class RenqibangdanServiceImpl extends ServiceImpl<RenqibangdanDao, RenqibangdanEntity> implements RenqibangdanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<RenqibangdanEntity> page = this.selectPage(
                new Query<RenqibangdanEntity>(params).getPage(),
                new EntityWrapper<RenqibangdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<RenqibangdanEntity> wrapper) {
		  Page<RenqibangdanView> page =new Query<RenqibangdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<RenqibangdanVO> selectListVO(Wrapper<RenqibangdanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public RenqibangdanVO selectVO(Wrapper<RenqibangdanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<RenqibangdanView> selectListView(Wrapper<RenqibangdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public RenqibangdanView selectView(Wrapper<RenqibangdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
