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

import com.entity.BihebangEntity;
import com.entity.view.BihebangView;

import com.service.BihebangService;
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
 * 必喝榜
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
@RestController
@RequestMapping("/bihebang")
public class BihebangController {
    @Autowired
    private BihebangService bihebangService;

    @Autowired
    private StoreupService storeupService;





    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,BihebangEntity bihebang,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<BihebangEntity> ew = new EntityWrapper<BihebangEntity>();


        //查询结果
		PageUtils page = bihebangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, bihebang), params), params));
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
    public R list(@RequestParam Map<String, Object> params,BihebangEntity bihebang, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<BihebangEntity> ew = new EntityWrapper<BihebangEntity>();

        //查询结果
		PageUtils page = bihebangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, bihebang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( BihebangEntity bihebang){
       	EntityWrapper<BihebangEntity> ew = new EntityWrapper<BihebangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( bihebang, "bihebang")); 
        return R.ok().put("data", bihebangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(BihebangEntity bihebang){
        EntityWrapper< BihebangEntity> ew = new EntityWrapper< BihebangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( bihebang, "bihebang")); 
		BihebangView bihebangView =  bihebangService.selectView(ew);
		return R.ok("查询必喝榜成功").put("data", bihebangView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        BihebangEntity bihebang = bihebangService.selectById(id);
        if(null==bihebang.getClicknum()){
            bihebang.setClicknum(0);
        }
		bihebang.setClicknum(bihebang.getClicknum()+1);
		bihebangService.updateById(bihebang);
        bihebang = bihebangService.selectView(new EntityWrapper<BihebangEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(bihebang,deSens);
        return R.ok().put("data", bihebang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        BihebangEntity bihebang = bihebangService.selectById(id);
        if(null==bihebang.getClicknum()){
            bihebang.setClicknum(0);
        }
		bihebang.setClicknum(bihebang.getClicknum()+1);
		bihebangService.updateById(bihebang);
        bihebang = bihebangService.selectView(new EntityWrapper<BihebangEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(bihebang,deSens);
        return R.ok().put("data", bihebang);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        BihebangEntity bihebang = bihebangService.selectById(id);
        if(type.equals("1")) {
        	bihebang.setThumbsupnum(bihebang.getThumbsupnum()+1);
        } else {
        	bihebang.setCrazilynum(bihebang.getCrazilynum()+1);
        }
        bihebangService.updateById(bihebang);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody BihebangEntity bihebang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(bihebang);
        bihebangService.insert(bihebang);
        return R.ok().put("data",bihebang.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody BihebangEntity bihebang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(bihebang);
        bihebangService.insert(bihebang);
        return R.ok().put("data",bihebang.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody BihebangEntity bihebang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(bihebang);
        //全部更新
        bihebangService.updateById(bihebang);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        bihebangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
