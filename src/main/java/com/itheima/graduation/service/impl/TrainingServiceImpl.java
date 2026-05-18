package com.itheima.graduation.service.impl;

import com.itheima.graduation.entity.Problem;
import com.itheima.graduation.entity.ProblemCategory;
import com.itheima.graduation.mapper.ProblemMapper;
import com.itheima.graduation.service.ProblemCategoryService;
import com.itheima.graduation.service.TrainingService;
import com.itheima.graduation.vo.TrainingCategoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TrainingServiceImpl implements TrainingService {

    @Autowired
    private ProblemCategoryService problemCategoryService;

    @Autowired
    private ProblemMapper problemMapper;

    @Override
    public List<TrainingCategoryVO> getUserTrainingCategories(Long userId) {
        List<ProblemCategory> categories = problemCategoryService.getAll();
        if (categories == null || categories.isEmpty()) {
            return new ArrayList<>();
        }

        List<TrainingCategoryVO> voList = new ArrayList<>();

        for (ProblemCategory category : categories) {
            TrainingCategoryVO vo = new TrainingCategoryVO();
            vo.setId(category.getId());
            vo.setName(category.getName());

            int total = problemMapper.count(null, category.getId(), 1);
            vo.setTotal(total);

            vo.setCompleted(0);
            vo.setCorrectCount(0);
            vo.setAccuracy(0);
            vo.setLastProgress(0);

            if (total > 0) {
                vo.setProgress(0);
            } else {
                vo.setProgress(0);
            }

            voList.add(vo);
        }

        return voList;
    }
}
