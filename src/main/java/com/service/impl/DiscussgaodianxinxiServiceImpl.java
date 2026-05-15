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


import com.dao.DiscussgaodianxinxiDao;
import com.entity.DiscussgaodianxinxiEntity;
import com.service.DiscussgaodianxinxiService;
import com.entity.vo.DiscussgaodianxinxiVO;
import com.entity.view.DiscussgaodianxinxiView;

@Service("discussgaodianxinxiService")
public class DiscussgaodianxinxiServiceImpl extends ServiceImpl<DiscussgaodianxinxiDao, DiscussgaodianxinxiEntity> implements DiscussgaodianxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussgaodianxinxiEntity> page = this.selectPage(
                new Query<DiscussgaodianxinxiEntity>(params).getPage(),
                new EntityWrapper<DiscussgaodianxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussgaodianxinxiEntity> wrapper) {
		  Page<DiscussgaodianxinxiView> page =new Query<DiscussgaodianxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussgaodianxinxiVO> selectListVO(Wrapper<DiscussgaodianxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussgaodianxinxiVO selectVO(Wrapper<DiscussgaodianxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussgaodianxinxiView> selectListView(Wrapper<DiscussgaodianxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussgaodianxinxiView selectView(Wrapper<DiscussgaodianxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
