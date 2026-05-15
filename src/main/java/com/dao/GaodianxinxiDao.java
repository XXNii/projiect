package com.dao;

import com.entity.GaodianxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.GaodianxinxiVO;
import com.entity.view.GaodianxinxiView;


/**
 * 商品信息
 * 
 * @author 
 * @email 
 * @date 2030-05-10 00:00:56
 */
public interface GaodianxinxiDao extends BaseMapper<GaodianxinxiEntity> {
	
	List<GaodianxinxiVO> selectListVO(@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);
	
	GaodianxinxiVO selectVO(@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);
	
	List<GaodianxinxiView> selectListView(@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);

	List<GaodianxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);

	
	GaodianxinxiView selectView(@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<GaodianxinxiEntity> wrapper);



}
