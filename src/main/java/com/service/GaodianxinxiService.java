package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.GaodianxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.GaodianxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.GaodianxinxiView;


/**
 * 商品信息
 *
 * @author 
 * @email 
 * @date 2030-05-10 00:00:56
 */
public interface GaodianxinxiService extends IService<GaodianxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GaodianxinxiVO> selectListVO(Wrapper<GaodianxinxiEntity> wrapper);
   	
   	GaodianxinxiVO selectVO(@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);
   	
   	List<GaodianxinxiView> selectListView(Wrapper<GaodianxinxiEntity> wrapper);
   	
   	GaodianxinxiView selectView(@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GaodianxinxiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<GaodianxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<GaodianxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<GaodianxinxiEntity> wrapper);



}

