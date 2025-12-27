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
 * 在线点餐
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-24 09:05:11
 */
@TableName("zaixiandiancan")
public class ZaixiandiancanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZaixiandiancanEntity() {
		
	}
	
	public ZaixiandiancanEntity(T t) {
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
	 * 饮品名称
	 */
					
	private String yinpinmingcheng;
	
	/**
	 * 商品分类
	 */
					
	private String shangpinfenlei;
	
	/**
	 * 饮品图片
	 */
					
	private String yinpintupian;
	
	/**
	 * 饮品规格
	 */
					
	private String yinpinguige;
	
	/**
	 * 温热度
	 */
					
	private String wenredu;
	
	/**
	 * 甜度
	 */
					
	private String tiandu;
	
	/**
	 * 口味
	 */
					
	private String kouwei;
	
	/**
	 * 地区
	 */
					
	private String diqu;
	
	/**
	 * 特色
	 */
					
	private String tese;
	
	/**
	 * 视频
	 */
					
	private String shipin;
	
	/**
	 * 所需食材
	 */
					
	private String suoxushicai;
	
	/**
	 * 饮品详情
	 */
					
	private String yinpinxiangqing;
	
	/**
	 * 上架日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date shangjiariqi;
	
	/**
	 * 单限
	 */
					
	private Integer onelimittimes;
	
	/**
	 * 库存
	 */
					
	private Integer alllimittimes;
	
	/**
	 * 赞
	 */
					
	private Integer thumbsupnum;
	
	/**
	 * 踩
	 */
					
	private Integer crazilynum;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
					
	private Integer clicknum;
	
	/**
	 * 评论数
	 */
					
	private Integer discussnum;
	
	/**
	 * 评分
	 */
					
	private Double totalscore;
	
	/**
	 * 价格
	 */
					
	private Double price;
	
	/**
	 * 是否上架(1:上架，0:下架)
	 */
					
	private Integer onshelves;
	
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
	 * 设置：饮品名称
	 */
	public void setYinpinmingcheng(String yinpinmingcheng) {
		this.yinpinmingcheng = yinpinmingcheng;
	}
	/**
	 * 获取：饮品名称
	 */
	public String getYinpinmingcheng() {
		return yinpinmingcheng;
	}
	/**
	 * 设置：商品分类
	 */
	public void setShangpinfenlei(String shangpinfenlei) {
		this.shangpinfenlei = shangpinfenlei;
	}
	/**
	 * 获取：商品分类
	 */
	public String getShangpinfenlei() {
		return shangpinfenlei;
	}
	/**
	 * 设置：饮品图片
	 */
	public void setYinpintupian(String yinpintupian) {
		this.yinpintupian = yinpintupian;
	}
	/**
	 * 获取：饮品图片
	 */
	public String getYinpintupian() {
		return yinpintupian;
	}
	/**
	 * 设置：饮品规格
	 */
	public void setYinpinguige(String yinpinguige) {
		this.yinpinguige = yinpinguige;
	}
	/**
	 * 获取：饮品规格
	 */
	public String getYinpinguige() {
		return yinpinguige;
	}
	/**
	 * 设置：温热度
	 */
	public void setWenredu(String wenredu) {
		this.wenredu = wenredu;
	}
	/**
	 * 获取：温热度
	 */
	public String getWenredu() {
		return wenredu;
	}
	/**
	 * 设置：甜度
	 */
	public void setTiandu(String tiandu) {
		this.tiandu = tiandu;
	}
	/**
	 * 获取：甜度
	 */
	public String getTiandu() {
		return tiandu;
	}
	/**
	 * 设置：口味
	 */
	public void setKouwei(String kouwei) {
		this.kouwei = kouwei;
	}
	/**
	 * 获取：口味
	 */
	public String getKouwei() {
		return kouwei;
	}
	/**
	 * 设置：地区
	 */
	public void setDiqu(String diqu) {
		this.diqu = diqu;
	}
	/**
	 * 获取：地区
	 */
	public String getDiqu() {
		return diqu;
	}
	/**
	 * 设置：特色
	 */
	public void setTese(String tese) {
		this.tese = tese;
	}
	/**
	 * 获取：特色
	 */
	public String getTese() {
		return tese;
	}
	/**
	 * 设置：视频
	 */
	public void setShipin(String shipin) {
		this.shipin = shipin;
	}
	/**
	 * 获取：视频
	 */
	public String getShipin() {
		return shipin;
	}
	/**
	 * 设置：所需食材
	 */
	public void setSuoxushicai(String suoxushicai) {
		this.suoxushicai = suoxushicai;
	}
	/**
	 * 获取：所需食材
	 */
	public String getSuoxushicai() {
		return suoxushicai;
	}
	/**
	 * 设置：饮品详情
	 */
	public void setYinpinxiangqing(String yinpinxiangqing) {
		this.yinpinxiangqing = yinpinxiangqing;
	}
	/**
	 * 获取：饮品详情
	 */
	public String getYinpinxiangqing() {
		return yinpinxiangqing;
	}
	/**
	 * 设置：上架日期
	 */
	public void setShangjiariqi(Date shangjiariqi) {
		this.shangjiariqi = shangjiariqi;
	}
	/**
	 * 获取：上架日期
	 */
	public Date getShangjiariqi() {
		return shangjiariqi;
	}
	/**
	 * 设置：单限
	 */
	public void setOnelimittimes(Integer onelimittimes) {
		this.onelimittimes = onelimittimes;
	}
	/**
	 * 获取：单限
	 */
	public Integer getOnelimittimes() {
		return onelimittimes;
	}
	/**
	 * 设置：库存
	 */
	public void setAlllimittimes(Integer alllimittimes) {
		this.alllimittimes = alllimittimes;
	}
	/**
	 * 获取：库存
	 */
	public Integer getAlllimittimes() {
		return alllimittimes;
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
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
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
	 * 设置：评分
	 */
	public void setTotalscore(Double totalscore) {
		this.totalscore = totalscore;
	}
	/**
	 * 获取：评分
	 */
	public Double getTotalscore() {
		return totalscore;
	}
	/**
	 * 设置：价格
	 */
	public void setPrice(Double price) {
		this.price = price;
	}
	/**
	 * 获取：价格
	 */
	public Double getPrice() {
		return price;
	}
	/**
	 * 设置：是否上架(1:上架，0:下架)
	 */
	public void setOnshelves(Integer onshelves) {
		this.onshelves = onshelves;
	}
	/**
	 * 获取：是否上架(1:上架，0:下架)
	 */
	public Integer getOnshelves() {
		return onshelves;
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
