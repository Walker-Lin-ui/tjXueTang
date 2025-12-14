package com.tianji.remark.task;

import com.tianji.remark.service.ILikedRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

//定时任务：检查点赞总数
@Component
@RequiredArgsConstructor
public class LikedTimesCheckTask {

    //最好写在配置文件中，方便nacos统一管理
    private static final List<String> BIZ_TYPES = List.of("QA", "NOTE");
    //限定最大任务数，防止业务压力过大
    private static final int MAX_BIZ_SIZE = 30;

    private final ILikedRecordService recordService;

    @Scheduled(fixedDelay = 20000)
    public void checkLikedTimes(){
        for (String bizType : BIZ_TYPES) {
            recordService.readLikedTimesAndSendMessage(bizType, MAX_BIZ_SIZE);
        }
    }
}
