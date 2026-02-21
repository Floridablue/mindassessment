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


import com.dao.XinliwenzhangDao;
import com.entity.XinliwenzhangEntity;
import com.service.XinliwenzhangService;
import com.entity.vo.XinliwenzhangVO;
import com.entity.view.XinliwenzhangView;

@Service("xinliwenzhangService")
public class XinliwenzhangServiceImpl extends ServiceImpl<XinliwenzhangDao, XinliwenzhangEntity> implements XinliwenzhangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XinliwenzhangEntity> page = this.selectPage(
                new Query<XinliwenzhangEntity>(params).getPage(),
                new EntityWrapper<XinliwenzhangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XinliwenzhangEntity> wrapper) {
		  Page<XinliwenzhangView> page =new Query<XinliwenzhangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XinliwenzhangVO> selectListVO(Wrapper<XinliwenzhangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XinliwenzhangVO selectVO(Wrapper<XinliwenzhangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XinliwenzhangView> selectListView(Wrapper<XinliwenzhangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XinliwenzhangView selectView(Wrapper<XinliwenzhangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<XinliwenzhangEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<XinliwenzhangEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<XinliwenzhangEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
