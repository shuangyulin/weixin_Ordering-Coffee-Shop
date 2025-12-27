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


import com.dao.YinpinfenxiangDao;
import com.entity.YinpinfenxiangEntity;
import com.service.YinpinfenxiangService;
import com.entity.vo.YinpinfenxiangVO;
import com.entity.view.YinpinfenxiangView;

@Service("yinpinfenxiangService")
public class YinpinfenxiangServiceImpl extends ServiceImpl<YinpinfenxiangDao, YinpinfenxiangEntity> implements YinpinfenxiangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YinpinfenxiangEntity> page = this.selectPage(
                new Query<YinpinfenxiangEntity>(params).getPage(),
                new EntityWrapper<YinpinfenxiangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YinpinfenxiangEntity> wrapper) {
		  Page<YinpinfenxiangView> page =new Query<YinpinfenxiangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YinpinfenxiangVO> selectListVO(Wrapper<YinpinfenxiangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YinpinfenxiangVO selectVO(Wrapper<YinpinfenxiangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YinpinfenxiangView> selectListView(Wrapper<YinpinfenxiangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YinpinfenxiangView selectView(Wrapper<YinpinfenxiangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
