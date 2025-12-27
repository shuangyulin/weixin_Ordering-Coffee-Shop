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


import com.dao.DiscussrenqibangdanDao;
import com.entity.DiscussrenqibangdanEntity;
import com.service.DiscussrenqibangdanService;
import com.entity.vo.DiscussrenqibangdanVO;
import com.entity.view.DiscussrenqibangdanView;

@Service("discussrenqibangdanService")
public class DiscussrenqibangdanServiceImpl extends ServiceImpl<DiscussrenqibangdanDao, DiscussrenqibangdanEntity> implements DiscussrenqibangdanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussrenqibangdanEntity> page = this.selectPage(
                new Query<DiscussrenqibangdanEntity>(params).getPage(),
                new EntityWrapper<DiscussrenqibangdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussrenqibangdanEntity> wrapper) {
		  Page<DiscussrenqibangdanView> page =new Query<DiscussrenqibangdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussrenqibangdanVO> selectListVO(Wrapper<DiscussrenqibangdanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussrenqibangdanVO selectVO(Wrapper<DiscussrenqibangdanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussrenqibangdanView> selectListView(Wrapper<DiscussrenqibangdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussrenqibangdanView selectView(Wrapper<DiscussrenqibangdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
