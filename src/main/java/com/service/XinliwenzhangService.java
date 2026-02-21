package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XinliwenzhangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XinliwenzhangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XinliwenzhangView;


/**
 * 心理文章
 *
 * @author 
 * @email 
 * @date 2026-01-22 13:37:10
 */
public interface XinliwenzhangService extends IService<XinliwenzhangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XinliwenzhangVO> selectListVO(Wrapper<XinliwenzhangEntity> wrapper);
   	
   	XinliwenzhangVO selectVO(@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);
   	
   	List<XinliwenzhangView> selectListView(Wrapper<XinliwenzhangEntity> wrapper);
   	
   	XinliwenzhangView selectView(@Param("ew") Wrapper<XinliwenzhangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XinliwenzhangEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<XinliwenzhangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<XinliwenzhangEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<XinliwenzhangEntity> wrapper);



}

