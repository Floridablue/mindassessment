package com.dao;

import com.entity.XinliwenzhangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XinliwenzhangVO;
import com.entity.view.XinliwenzhangView;


/**
 * 心理文章
 * 
 * @author 
 * @email 
 * @date 2026-01-22 13:37:10
 */
public interface XinliwenzhangDao extends BaseMapper<XinliwenzhangEntity> {
	
	List<XinliwenzhangVO> selectListVO(@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);
	
	XinliwenzhangVO selectVO(@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);
	
	List<XinliwenzhangView> selectListView(@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);

	List<XinliwenzhangView> selectListView(Pagination page,@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);

	
	XinliwenzhangView selectView(@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);



}
