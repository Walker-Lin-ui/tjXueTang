package com.tianji.api.dto.remark;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")//of()构造方法
public class LikedTimesDTO {
    private Long bizId;
    private Integer likedTimes;
}
