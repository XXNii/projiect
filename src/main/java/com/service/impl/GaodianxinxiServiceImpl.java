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


import com.dao.GaodianxinxiDao;
import com.entity.GaodianxinxiEntity;
import com.service.GaodianxinxiService;
import com.entity.vo.GaodianxinxiVO;
import com.entity.view.GaodianxinxiView;

@Service("gaodianxinxiService")
public class GaodianxinxiServiceImpl extends ServiceImpl<GaodianxinxiDao, GaodianxinxiEntity> implements GaodianxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GaodianxinxiEntity> page = this.selectPage(
                new Query<GaodianxinxiEntity>(params).getPage(),
                new EntityWrapper<GaodianxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GaodianxinxiEntity> wrapper) {
		  Page<GaodianxinxiView> page =new Query<GaodianxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<GaodianxinxiVO> selectListVO(Wrapper<GaodianxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public GaodianxinxiVO selectVO(Wrapper<GaodianxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<GaodianxinxiView> selectListView(Wrapper<GaodianxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GaodianxinxiView selectView(Wrapper<GaodianxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<GaodianxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<GaodianxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<GaodianxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
