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
import com.annotation.SysLog;

import com.entity.GaodianfenleiEntity;
import com.entity.view.GaodianfenleiView;

import com.service.GaodianfenleiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 商品分类
 * 后端接口
 * @author 
 * @email 
 * @date 2030-05-10 00:00:56
 */
@RestController
@RequestMapping("/gaodianfenlei")
public class GaodianfenleiController {
    @Autowired
    private GaodianfenleiService gaodianfenleiService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GaodianfenleiEntity gaodianfenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<GaodianfenleiEntity> ew = new EntityWrapper<GaodianfenleiEntity>();


        //查询结果
		PageUtils page = gaodianfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gaodianfenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,GaodianfenleiEntity gaodianfenlei, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<GaodianfenleiEntity> ew = new EntityWrapper<GaodianfenleiEntity>();

        //查询结果
		PageUtils page = gaodianfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gaodianfenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GaodianfenleiEntity gaodianfenlei){
       	EntityWrapper<GaodianfenleiEntity> ew = new EntityWrapper<GaodianfenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( gaodianfenlei, "gaodianfenlei")); 
        return R.ok().put("data", gaodianfenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GaodianfenleiEntity gaodianfenlei){
        EntityWrapper< GaodianfenleiEntity> ew = new EntityWrapper< GaodianfenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( gaodianfenlei, "gaodianfenlei")); 
		GaodianfenleiView gaodianfenleiView =  gaodianfenleiService.selectView(ew);
		return R.ok("查询商品分类成功").put("data", gaodianfenleiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GaodianfenleiEntity gaodianfenlei = gaodianfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(gaodianfenlei,deSens);
        return R.ok().put("data", gaodianfenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GaodianfenleiEntity gaodianfenlei = gaodianfenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(gaodianfenlei,deSens);
        return R.ok().put("data", gaodianfenlei);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增商品分类") 
    public R save(@RequestBody GaodianfenleiEntity gaodianfenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(gaodianfenleiService.selectCount(new EntityWrapper<GaodianfenleiEntity>().eq("gaodianfenlei", gaodianfenlei.getGaodianfenlei()))>0) {
            return R.error("商品分类已存在");
        }
        //ValidatorUtils.validateEntity(gaodianfenlei);
        gaodianfenleiService.insert(gaodianfenlei);
        return R.ok().put("data",gaodianfenlei.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增商品分类")
    @RequestMapping("/add")
    public R add(@RequestBody GaodianfenleiEntity gaodianfenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(gaodianfenleiService.selectCount(new EntityWrapper<GaodianfenleiEntity>().eq("gaodianfenlei", gaodianfenlei.getGaodianfenlei()))>0) {
            return R.error("商品分类已存在");
        }
        //ValidatorUtils.validateEntity(gaodianfenlei);
        gaodianfenleiService.insert(gaodianfenlei);
        return R.ok().put("data",gaodianfenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改商品分类")
    public R update(@RequestBody GaodianfenleiEntity gaodianfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gaodianfenlei);
        //验证字段唯一性，否则返回错误信息
        if(gaodianfenleiService.selectCount(new EntityWrapper<GaodianfenleiEntity>().ne("id", gaodianfenlei.getId()).eq("gaodianfenlei", gaodianfenlei.getGaodianfenlei()))>0) {
            return R.error("商品分类已存在");
        }
        //全部更新
        gaodianfenleiService.updateById(gaodianfenlei);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除商品分类")
    public R delete(@RequestBody Long[] ids){
        gaodianfenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
