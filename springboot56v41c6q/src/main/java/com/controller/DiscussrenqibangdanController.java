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

import com.entity.DiscussrenqibangdanEntity;
import com.entity.view.DiscussrenqibangdanView;

import com.service.DiscussrenqibangdanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 人气榜单评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-24 09:05:12
 */
@RestController
@RequestMapping("/discussrenqibangdan")
public class DiscussrenqibangdanController {
    @Autowired
    private DiscussrenqibangdanService discussrenqibangdanService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussrenqibangdanEntity discussrenqibangdan,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussrenqibangdanEntity> ew = new EntityWrapper<DiscussrenqibangdanEntity>();


        //查询结果
		PageUtils page = discussrenqibangdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussrenqibangdan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiscussrenqibangdanEntity discussrenqibangdan, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DiscussrenqibangdanEntity> ew = new EntityWrapper<DiscussrenqibangdanEntity>();

        //查询结果
		PageUtils page = discussrenqibangdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussrenqibangdan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussrenqibangdanEntity discussrenqibangdan){
       	EntityWrapper<DiscussrenqibangdanEntity> ew = new EntityWrapper<DiscussrenqibangdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussrenqibangdan, "discussrenqibangdan")); 
        return R.ok().put("data", discussrenqibangdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussrenqibangdanEntity discussrenqibangdan){
        EntityWrapper< DiscussrenqibangdanEntity> ew = new EntityWrapper< DiscussrenqibangdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussrenqibangdan, "discussrenqibangdan")); 
		DiscussrenqibangdanView discussrenqibangdanView =  discussrenqibangdanService.selectView(ew);
		return R.ok("查询人气榜单评论表成功").put("data", discussrenqibangdanView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussrenqibangdanEntity discussrenqibangdan = discussrenqibangdanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussrenqibangdan,deSens);
        return R.ok().put("data", discussrenqibangdan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussrenqibangdanEntity discussrenqibangdan = discussrenqibangdanService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussrenqibangdan,deSens);
        return R.ok().put("data", discussrenqibangdan);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussrenqibangdanEntity discussrenqibangdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussrenqibangdan);
        discussrenqibangdanService.insert(discussrenqibangdan);
        return R.ok().put("data",discussrenqibangdan.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussrenqibangdanEntity discussrenqibangdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussrenqibangdan);
        discussrenqibangdanService.insert(discussrenqibangdan);
        return R.ok().put("data",discussrenqibangdan.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussrenqibangdanEntity discussrenqibangdan = discussrenqibangdanService.selectOne(new EntityWrapper<DiscussrenqibangdanEntity>().eq("", username));
        return R.ok().put("data", discussrenqibangdan);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussrenqibangdanEntity discussrenqibangdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussrenqibangdan);
        //全部更新
        discussrenqibangdanService.updateById(discussrenqibangdan);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussrenqibangdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussrenqibangdanEntity discussrenqibangdan, HttpServletRequest request,String pre){
        EntityWrapper<DiscussrenqibangdanEntity> ew = new EntityWrapper<DiscussrenqibangdanEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discussrenqibangdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussrenqibangdan), params), params));
        return R.ok().put("data", page);
    }








}
