package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.RenqibangdanEntity;
import com.entity.view.RenqibangdanView;

import com.service.RenqibangdanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 人气TOP榜
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
@RestController
@RequestMapping("/renqibangdan")
public class RenqibangdanController {
    @Autowired
    private RenqibangdanService renqibangdanService;

    @Autowired
    private StoreupService storeupService;





    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,RenqibangdanEntity renqibangdan,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<RenqibangdanEntity> ew = new EntityWrapper<RenqibangdanEntity>();


        //查询结果
		PageUtils page = renqibangdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, renqibangdan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,RenqibangdanEntity renqibangdan, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<RenqibangdanEntity> ew = new EntityWrapper<RenqibangdanEntity>();

        //查询结果
		PageUtils page = renqibangdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, renqibangdan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( RenqibangdanEntity renqibangdan){
       	EntityWrapper<RenqibangdanEntity> ew = new EntityWrapper<RenqibangdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( renqibangdan, "renqibangdan")); 
        return R.ok().put("data", renqibangdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(RenqibangdanEntity renqibangdan){
        EntityWrapper< RenqibangdanEntity> ew = new EntityWrapper< RenqibangdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( renqibangdan, "renqibangdan")); 
		RenqibangdanView renqibangdanView =  renqibangdanService.selectView(ew);
		return R.ok("查询人气TOP榜成功").put("data", renqibangdanView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        RenqibangdanEntity renqibangdan = renqibangdanService.selectById(id);
        if(null==renqibangdan.getClicknum()){
            renqibangdan.setClicknum(0);
        }
		renqibangdan.setClicknum(renqibangdan.getClicknum()+1);
		renqibangdanService.updateById(renqibangdan);
        renqibangdan = renqibangdanService.selectView(new EntityWrapper<RenqibangdanEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(renqibangdan,deSens);
        return R.ok().put("data", renqibangdan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        RenqibangdanEntity renqibangdan = renqibangdanService.selectById(id);
        if(null==renqibangdan.getClicknum()){
            renqibangdan.setClicknum(0);
        }
		renqibangdan.setClicknum(renqibangdan.getClicknum()+1);
		renqibangdanService.updateById(renqibangdan);
        renqibangdan = renqibangdanService.selectView(new EntityWrapper<RenqibangdanEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(renqibangdan,deSens);
        return R.ok().put("data", renqibangdan);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        RenqibangdanEntity renqibangdan = renqibangdanService.selectById(id);
        if(type.equals("1")) {
        	renqibangdan.setThumbsupnum(renqibangdan.getThumbsupnum()+1);
        } else {
        	renqibangdan.setCrazilynum(renqibangdan.getCrazilynum()+1);
        }
        renqibangdanService.updateById(renqibangdan);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody RenqibangdanEntity renqibangdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(renqibangdan);
        renqibangdanService.insert(renqibangdan);
        return R.ok().put("data",renqibangdan.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody RenqibangdanEntity renqibangdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(renqibangdan);
        renqibangdanService.insert(renqibangdan);
        return R.ok().put("data",renqibangdan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody RenqibangdanEntity renqibangdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(renqibangdan);
        //全部更新
        renqibangdanService.updateById(renqibangdan);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        renqibangdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
