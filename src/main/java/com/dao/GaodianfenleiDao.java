package com.dao;

import com.entity.GaodianfenleiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.GaodianfenleiVO;
import com.entity.view.GaodianfenleiView;


/**
 * 商品分类
 * 
 * @author 
 * @email 
 * @date 2030-05-10 00:00:56
 */
public interface GaodianfenleiDao extends BaseMapper<GaodianfenleiEntity> {
	
	List<GaodianfenleiVO> selectListVO(@Param("ew") Wrapper<GaodianfenleiEntity> wrapper);
	
	GaodianfenleiVO selectVO(@Param("ew") Wrapper<GaodianfenleiEntity> wrapper);
	
	List<GaodianfenleiView> selectListView(@Param("ew") Wrapper<GaodianfenleiEntity> wrapper);

	List<GaodianfenleiView> selectListView(Pagination page,@Param("ew") Wrapper<GaodianfenleiEntity> wrapper);

	
	GaodianfenleiView selectView(@Param("ew") Wrapper<GaodianfenleiEntity> wrapper);
	

}
