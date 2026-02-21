package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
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
import com.annotation.SysLog;

import com.entity.ZixunleixingEntity;
import com.entity.view.ZixunleixingView;

import com.service.ZixunleixingService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 咨询类型
 * 后端接口
 * @author 
 * @email 
 * @date 2026-01-22 13:37:09
 */
@RestController
@RequestMapping("/zixunleixing")
public class ZixunleixingController {
    @Autowired
    private ZixunleixingService zixunleixingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZixunleixingEntity zixunleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZixunleixingEntity> ew = new EntityWrapper<ZixunleixingEntity>();


        //查询结果
		PageUtils page = zixunleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zixunleixing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ZixunleixingEntity zixunleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZixunleixingEntity> ew = new EntityWrapper<ZixunleixingEntity>();

        //查询结果
		PageUtils page = zixunleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zixunleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZixunleixingEntity zixunleixing){
       	EntityWrapper<ZixunleixingEntity> ew = new EntityWrapper<ZixunleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zixunleixing, "zixunleixing"));
        return R.ok().put("data", zixunleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZixunleixingEntity zixunleixing){
        EntityWrapper< ZixunleixingEntity> ew = new EntityWrapper< ZixunleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zixunleixing, "zixunleixing"));
		ZixunleixingView zixunleixingView =  zixunleixingService.selectView(ew);
		return R.ok("查询咨询类型成功").put("data", zixunleixingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZixunleixingEntity zixunleixing = zixunleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zixunleixing,deSens);
        return R.ok().put("data", zixunleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZixunleixingEntity zixunleixing = zixunleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zixunleixing,deSens);
        return R.ok().put("data", zixunleixing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增咨询类型")
    public R save(@RequestBody ZixunleixingEntity zixunleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(zixunleixingService.selectCount(new EntityWrapper<ZixunleixingEntity>().eq("zixunleixing", zixunleixing.getZixunleixing()))>0) {
            return R.error("咨询类型已存在");
        }
        //ValidatorUtils.validateEntity(zixunleixing);
        zixunleixingService.insert(zixunleixing);
        return R.ok().put("data",zixunleixing.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增咨询类型")
    @RequestMapping("/add")
    public R add(@RequestBody ZixunleixingEntity zixunleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(zixunleixingService.selectCount(new EntityWrapper<ZixunleixingEntity>().eq("zixunleixing", zixunleixing.getZixunleixing()))>0) {
            return R.error("咨询类型已存在");
        }
        //ValidatorUtils.validateEntity(zixunleixing);
        zixunleixingService.insert(zixunleixing);
        return R.ok().put("data",zixunleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改咨询类型")
    public R update(@RequestBody ZixunleixingEntity zixunleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zixunleixing);
        //验证字段唯一性，否则返回错误信息
        if(zixunleixingService.selectCount(new EntityWrapper<ZixunleixingEntity>().ne("id", zixunleixing.getId()).eq("zixunleixing", zixunleixing.getZixunleixing()))>0) {
            return R.error("咨询类型已存在");
        }
        //全部更新
        zixunleixingService.updateById(zixunleixing);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除咨询类型")
    public R delete(@RequestBody Long[] ids){
        zixunleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
