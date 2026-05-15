package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussgaodianxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussgaodianxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussgaodianxinxiView;


/**
 * 商品信息评论表
 *
 * @author 
 * @email 
 * @date 2030-05-10 00:00:57
 */
public interface DiscussgaodianxinxiService extends IService<DiscussgaodianxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussgaodianxinxiVO> selectListVO(Wrapper<DiscussgaodianxinxiEntity> wrapper);
   	
   	DiscussgaodianxinxiVO selectVO(@Param("ew") Wrapper<DiscussgaodianxinxiEntity> wrapper);
   	
   	List<DiscussgaodianxinxiView> selectListView(Wrapper<DiscussgaodianxinxiEntity> wrapper);
   	
   	DiscussgaodianxinxiView selectView(@Param("ew") Wrapper<DiscussgaodianxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussgaodianxinxiEntity> wrapper);

   	

}

