package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.ExampaperEntity;
import com.entity.view.ExampaperView;

import com.service.ExampaperService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.ExamquestionService;
import com.service.ExamrecordService;
import com.entity.ExamquestionEntity;
import com.entity.ExamquestionbankEntity;
import com.service.ExamquestionbankService;
import com.entity.ExamrecordEntity;

/**
 * 测评卷
 * 后端接口
 * @author 
 * @email 
 * @date 2026-01-22 13:37:10
 */
@RestController
@RequestMapping("/exampaper")
public class ExampaperController {
    @Autowired
    private ExampaperService exampaperService;




    @Autowired
    private ExamquestionService examquestionService;
    @Autowired
    private ExamquestionbankService examquestionbankService;
    @Autowired
    private ExamrecordService examrecordService;






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ExampaperEntity exampaper,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ExampaperEntity> ew = new EntityWrapper<ExampaperEntity>();


        //查询结果
		PageUtils page = exampaperService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, exampaper), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ExampaperEntity exampaper,
                @RequestParam(required = false) Double timestart,
                @RequestParam(required = false) Double timeend,
                @RequestParam(required = false) Double examnumstart,
                @RequestParam(required = false) Double examnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ExampaperEntity> ew = new EntityWrapper<ExampaperEntity>();
        if(timestart!=null) ew.ge("time", timestart);
        if(timeend!=null) ew.le("time", timeend);
        if(examnumstart!=null) ew.ge("examnum", examnumstart);
        if(examnumend!=null) ew.le("examnum", examnumend);

        //查询结果
		PageUtils page = exampaperService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, exampaper), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ExampaperEntity exampaper){
       	EntityWrapper<ExampaperEntity> ew = new EntityWrapper<ExampaperEntity>();
      	ew.allEq(MPUtil.allEQMapPre( exampaper, "exampaper"));
        return R.ok().put("data", exampaperService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ExampaperEntity exampaper){
        EntityWrapper< ExampaperEntity> ew = new EntityWrapper< ExampaperEntity>();
 		ew.allEq(MPUtil.allEQMapPre( exampaper, "exampaper"));
		ExampaperView exampaperView =  exampaperService.selectView(ew);
		return R.ok("查询测评卷成功").put("data", exampaperView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ExampaperEntity exampaper = exampaperService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(exampaper,deSens);
        return R.ok().put("data", exampaper);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ExampaperEntity exampaper = exampaperService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(exampaper,deSens);
        return R.ok().put("data", exampaper);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增测评卷")
    public R save(@RequestBody ExampaperEntity exampaper, HttpServletRequest request){
        //ValidatorUtils.validateEntity(exampaper);
        exampaperService.insert(exampaper);
        return R.ok().put("data",exampaper.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增测评卷")
    @RequestMapping("/add")
    public R add(@RequestBody ExampaperEntity exampaper, HttpServletRequest request){
        //ValidatorUtils.validateEntity(exampaper);
        exampaperService.insert(exampaper);
        return R.ok().put("data",exampaper.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改测评卷")
    public R update(@RequestBody ExampaperEntity exampaper, HttpServletRequest request){
        //ValidatorUtils.validateEntity(exampaper);
        //全部更新
        exampaperService.updateById(exampaper);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除测评卷")
    public R delete(@RequestBody Long[] ids){
        exampaperService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










    /**
     * 组卷
     */
    @RequestMapping("/compose")
    public R compose(HttpServletRequest request,@RequestParam Long paperid, @RequestParam String papername, @RequestParam Integer radioNum,
        @RequestParam Integer multipleChoiceNum, @RequestParam Integer determineNum, @RequestParam Integer fillNum, @RequestParam Integer subjectivityNum, @RequestParam(required = false, defaultValue = "2") Integer level){
        //如果已存在考试记录，不能进行重新组卷
        if(examrecordService.selectCount(new EntityWrapper<ExamrecordEntity>().eq("paperid", paperid))>0) {
            return R.error("已存在考试记录，无法重新组卷");
        }
        //组卷之前删除该试卷之前的所有题目
        examquestionService.deleteByMap(new MapUtils().put("paperid", paperid));
        List<ExamquestionbankEntity> questionList = new ArrayList<ExamquestionbankEntity>();
        //单选题
        if(radioNum>0) {
            Wrapper<ExamquestionbankEntity> countEw0 = new EntityWrapper<ExamquestionbankEntity>().eq("type", 0);
            Integer radioSize = examquestionbankService.selectCount(countEw0);
            if(radioSize<radioNum) {
                return R.error("单选题库不足");
            } else {
                Wrapper<ExamquestionbankEntity> ew = new EntityWrapper<ExamquestionbankEntity>();
                ew.eq("type", 0);
                switch ( level)
                {
                    case 1:
                        ew.orderBy("level");
                        break;
                    case 3:
                        ew.orderBy("level",false);
                        break;
                    default:
                        ew.orderBy("RAND()");
                        break;
                }
                ew.last("limit "+radioNum);
                List<ExamquestionbankEntity> radioList = examquestionbankService.selectList(ew);
                questionList.addAll(radioList);
            }
        }
        //多选题
        if(multipleChoiceNum>0) {
            Wrapper<ExamquestionbankEntity> countEw1 = new EntityWrapper<ExamquestionbankEntity>().eq("type", 1);
            Integer multipleChoiceSize = examquestionbankService.selectCount(countEw1);
            if(multipleChoiceSize<multipleChoiceNum) {
                return R.error("多选题库不足");
            } else {
                Wrapper<ExamquestionbankEntity> ew = new EntityWrapper<ExamquestionbankEntity>();
                ew.eq("type", 1);
                switch ( level)
                {
                    case 1:
                        ew.orderBy("level");
                        break;
                    case 3:
                        ew.orderBy("level",false);
                        break;
                    default:
                        ew.orderBy("RAND()");
                        break;
                }
                ew.last("limit "+multipleChoiceNum);
                List<ExamquestionbankEntity> multipleChoiceList = examquestionbankService.selectList(ew);
                questionList.addAll(multipleChoiceList);
            }
        }
        //判断题
        if(determineNum>0) {
            Wrapper<ExamquestionbankEntity> countEw2 = new EntityWrapper<ExamquestionbankEntity>().eq("type", 2);
            Integer determineSize = examquestionbankService.selectCount(countEw2);
            if(determineSize<determineNum) {
                return R.error("判断题库不足");
            } else {
                Wrapper<ExamquestionbankEntity> ew = new EntityWrapper<ExamquestionbankEntity>();
                ew.eq("type", 2);
                switch ( level)
                {
                    case 1:
                        ew.orderBy("level");
                        break;
                    case 3:
                        ew.orderBy("level",false);
                        break;
                    default:
                        ew.orderBy("RAND()");
                        break;
                }
                ew.last("limit "+determineNum);
                List<ExamquestionbankEntity> determineList = examquestionbankService.selectList(ew);
                questionList.addAll(determineList);
            }
        }
        //填空题
        if(fillNum>0) {
            Wrapper<ExamquestionbankEntity> countEw3 = new EntityWrapper<ExamquestionbankEntity>().eq("type", 3);
            Integer fillSize = examquestionbankService.selectCount(countEw3);
            if(fillSize<fillNum) {
                return R.error("填空题库不足");
            } else {
                Wrapper<ExamquestionbankEntity> ew = new EntityWrapper<ExamquestionbankEntity>();
                ew.eq("type", 3);
                switch ( level)
                {
                    case 1:
                        ew.orderBy("level");
                        break;
                    case 3:
                        ew.orderBy("level",false);
                        break;
                    default:
                        ew.orderBy("RAND()");
                        break;
                }
                ew.last("limit "+fillNum);
                List<ExamquestionbankEntity> fillList = examquestionbankService.selectList(ew);
                questionList.addAll(fillList);
            }
        }
        //主观题
        if(subjectivityNum>0) {
            Wrapper<ExamquestionbankEntity> countEw4 = new EntityWrapper<ExamquestionbankEntity>().eq("type", 4);
            Integer subjectivitySize = examquestionbankService.selectCount(countEw4);
            if(subjectivitySize<subjectivityNum) {
                return R.error("主观题库不足");
            } else {
                Wrapper<ExamquestionbankEntity> ew = new EntityWrapper<ExamquestionbankEntity>();
                ew.eq("type", 4);
                switch ( level)
                {
                    case 1:
                        ew.orderBy("level");
                        break;
                    case 3:
                        ew.orderBy("level",false);
                        break;
                    default:
                        ew.orderBy("RAND()");
                        break;
                }
                ew.last("limit "+subjectivityNum);
                List<ExamquestionbankEntity> subjectivityList = examquestionbankService.selectList(ew);
                questionList.addAll(subjectivityList);
            }
        }
        //将提取题目归集到试卷中并保存
        if(questionList!=null && questionList.size()>0) {
            long seq = 0;
            for(ExamquestionbankEntity q : questionList) {
                ExamquestionEntity examquestion = new ExamquestionEntity();
                org.springframework.beans.BeanUtils.copyProperties(q, examquestion);
                examquestion.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
                examquestion.setPaperid(paperid);
                examquestion.setPapername(papername);
                examquestion.setSequence(++seq);
                examquestionService.insert(examquestion);
            }
        }
        return R.ok();
    }

}
