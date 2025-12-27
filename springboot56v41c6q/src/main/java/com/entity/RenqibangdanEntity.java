package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 人气TOP榜
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
@TableName("renqibangdan")
public class RenqibangdanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public RenqibangdanEntity() {
		
	}
	
	public RenqibangdanEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 名称
	 */
					
	private String mingcheng;
	
	/**
	 * 封面
	 */
					
	private String fengmian;
	
	/**
	 * 更新日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date gengxinriqi;
	
	/**
	 * 第一名
	 */
					
	private String diyiming;
	
	/**
	 * 销量
	 */
					
	private Integer diyimingjifen;
	
	/**
	 * 第二名
	 */
					
	private String dierming;
	
	/**
	 * 销量
	 */
					
	private Integer diermingjifen;
	
	/**
	 * 第三名
	 */
					
	private String disanming;
	
	/**
	 * 销量
	 */
					
	private Integer disanmingjifen;
	
	/**
	 * 第四名
	 */
					
	private String disiming;
	
	/**
	 * 销量
	 */
					
	private Integer disimingjifen;
	
	/**
	 * 详情
	 */
					
	private String xiangqing;
	
	/**
	 * 赞
	 */
					
	private Integer thumbsupnum;
	
	/**
	 * 踩
	 */
					
	private Integer crazilynum;
	
	/**
	 * 点击次数
	 */
					
	private Integer clicknum;
	
	/**
	 * 评论数
	 */
					
	private Integer discussnum;
	
	/**
	 * 收藏数
	 */
					
	private Integer storeupnum;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：名称
	 */
	public void setMingcheng(String mingcheng) {
		this.mingcheng = mingcheng;
	}
	/**
	 * 获取：名称
	 */
	public String getMingcheng() {
		return mingcheng;
	}
	/**
	 * 设置：封面
	 */
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
	}
	/**
	 * 设置：更新日期
	 */
	public void setGengxinriqi(Date gengxinriqi) {
		this.gengxinriqi = gengxinriqi;
	}
	/**
	 * 获取：更新日期
	 */
	public Date getGengxinriqi() {
		return gengxinriqi;
	}
	/**
	 * 设置：第一名
	 */
	public void setDiyiming(String diyiming) {
		this.diyiming = diyiming;
	}
	/**
	 * 获取：第一名
	 */
	public String getDiyiming() {
		return diyiming;
	}
	/**
	 * 设置：销量
	 */
	public void setDiyimingjifen(Integer diyimingjifen) {
		this.diyimingjifen = diyimingjifen;
	}
	/**
	 * 获取：销量
	 */
	public Integer getDiyimingjifen() {
		return diyimingjifen;
	}
	/**
	 * 设置：第二名
	 */
	public void setDierming(String dierming) {
		this.dierming = dierming;
	}
	/**
	 * 获取：第二名
	 */
	public String getDierming() {
		return dierming;
	}
	/**
	 * 设置：销量
	 */
	public void setDiermingjifen(Integer diermingjifen) {
		this.diermingjifen = diermingjifen;
	}
	/**
	 * 获取：销量
	 */
	public Integer getDiermingjifen() {
		return diermingjifen;
	}
	/**
	 * 设置：第三名
	 */
	public void setDisanming(String disanming) {
		this.disanming = disanming;
	}
	/**
	 * 获取：第三名
	 */
	public String getDisanming() {
		return disanming;
	}
	/**
	 * 设置：销量
	 */
	public void setDisanmingjifen(Integer disanmingjifen) {
		this.disanmingjifen = disanmingjifen;
	}
	/**
	 * 获取：销量
	 */
	public Integer getDisanmingjifen() {
		return disanmingjifen;
	}
	/**
	 * 设置：第四名
	 */
	public void setDisiming(String disiming) {
		this.disiming = disiming;
	}
	/**
	 * 获取：第四名
	 */
	public String getDisiming() {
		return disiming;
	}
	/**
	 * 设置：销量
	 */
	public void setDisimingjifen(Integer disimingjifen) {
		this.disimingjifen = disimingjifen;
	}
	/**
	 * 获取：销量
	 */
	public Integer getDisimingjifen() {
		return disimingjifen;
	}
	/**
	 * 设置：详情
	 */
	public void setXiangqing(String xiangqing) {
		this.xiangqing = xiangqing;
	}
	/**
	 * 获取：详情
	 */
	public String getXiangqing() {
		return xiangqing;
	}
	/**
	 * 设置：赞
	 */
	public void setThumbsupnum(Integer thumbsupnum) {
		this.thumbsupnum = thumbsupnum;
	}
	/**
	 * 获取：赞
	 */
	public Integer getThumbsupnum() {
		return thumbsupnum;
	}
	/**
	 * 设置：踩
	 */
	public void setCrazilynum(Integer crazilynum) {
		this.crazilynum = crazilynum;
	}
	/**
	 * 获取：踩
	 */
	public Integer getCrazilynum() {
		return crazilynum;
	}
	/**
	 * 设置：点击次数
	 */
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
	}
	/**
	 * 设置：评论数
	 */
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
	/**
	 * 设置：收藏数
	 */
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}

}
