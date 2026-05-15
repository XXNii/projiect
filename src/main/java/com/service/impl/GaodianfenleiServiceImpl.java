package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.GaodianfenleiDao;
import com.entity.GaodianfenleiEntity;
import com.service.GaodianfenleiService;
import com.entity.vo.GaodianfenleiVO;
import com.entity.view.GaodianfenleiView;

@Service("gaodianfenleiService")
public class GaodianfenleiServiceImpl extends ServiceImpl<GaodianfenleiDao, GaodianfenleiEntity> implements GaodianfenleiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GaodianfenleiEntity> page = this.selectPage(
                new Query<GaodianfenleiEntity>(params).getPage(),
                new EntityWrapper<GaodianfenleiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GaodianfenleiEntity> wrapper) {
		  Page<GaodianfenleiView> page =new Query<GaodianfenleiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<GaodianfenleiVO> selectListVO(Wrapper<GaodianfenleiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public GaodianfenleiVO selectVO(Wrapper<GaodianfenleiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<GaodianfenleiView> selectListView(Wrapper<GaodianfenleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GaodianfenleiView selectView(Wrapper<GaodianfenleiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
