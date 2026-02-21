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


import com.dao.XinqingrijiDao;
import com.entity.XinqingrijiEntity;
import com.service.XinqingrijiService;
import com.entity.vo.XinqingrijiVO;
import com.entity.view.XinqingrijiView;

@Service("xinqingrijiService")
public class XinqingrijiServiceImpl extends ServiceImpl<XinqingrijiDao, XinqingrijiEntity> implements XinqingrijiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XinqingrijiEntity> page = this.selectPage(
                new Query<XinqingrijiEntity>(params).getPage(),
                new EntityWrapper<XinqingrijiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XinqingrijiEntity> wrapper) {
		  Page<XinqingrijiView> page =new Query<XinqingrijiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XinqingrijiVO> selectListVO(Wrapper<XinqingrijiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XinqingrijiVO selectVO(Wrapper<XinqingrijiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XinqingrijiView> selectListView(Wrapper<XinqingrijiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XinqingrijiView selectView(Wrapper<XinqingrijiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<XinqingrijiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<XinqingrijiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<XinqingrijiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
