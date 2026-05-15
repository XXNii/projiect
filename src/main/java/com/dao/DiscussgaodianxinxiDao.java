package com.dao;

import com.entity.DiscussgaodianxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussgaodianxinxiVO;
import com.entity.view.DiscussgaodianxinxiView;


/**
 * 商品信息评论表
 * 
 * @author 
 * @email 
 * @date 2030-05-10 00:00:57
 */
public interface DiscussgaodianxinxiDao extends BaseMapper<DiscussgaodianxinxiEntity> {
	
	List<DiscussgaodianxinxiVO> selectListVO(@Param("ew") Wrapper<DiscussgaodianxinxiEntity> wrapper);
	
	DiscussgaodianxinxiVO selectVO(@Param("ew") Wrapper<DiscussgaodianxinxiEntity> wrapper);
	
	List<DiscussgaodianxinxiView> selectListView(@Param("ew") Wrapper<DiscussgaodianxinxiEntity> wrapper);

	List<DiscussgaodianxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussgaodianxinxiEntity> wrapper);

	
	DiscussgaodianxinxiView selectView(@Param("ew") Wrapper<DiscussgaodianxinxiEntity> wrapper);
	

}
