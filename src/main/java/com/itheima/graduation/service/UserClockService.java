package com.itheima.graduation.service;

import java.util.List;
import java.util.Map;

public interface UserClockService {
    Map<String, Object> getClockInfo(Long userId);
    
    boolean clockIn(Long userId);
    
    List<Map<String, Object>> getClockHistory(Long userId);
}