package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.GaodianfenleiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.GaodianfenleiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.GaodianfenleiView;


/**
 * 商品分类
 *
 * @author 
 * @email 
 * @date 2030-05-10 00:00:56
 */
public interface GaodianfenleiService extends IService<GaodianfenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GaodianfenleiVO> selectListVO(Wrapper<GaodianfenleiEntity> wrapper);
   	
   	GaodianfenleiVO selectVO(@Param("ew") Wrapper<GaodianfenleiEntity> wrapper);
   	
   	List<GaodianfenleiView> selectListView(Wrapper<GaodianfenleiEntity> wrapper);
   	
   	GaodianfenleiView selectView(@Param("ew") Wrapper<GaodianfenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GaodianfenleiEntity> wrapper);

   	

}

