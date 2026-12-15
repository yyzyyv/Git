package com.bmsoft.analysis.zlfxchqs.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Chqs {
    private String CHQSDWBM;//单位编码
    private String CHQSDWMC;//单位名称

    private String CHQSAJS;//撤回起诉案件数
    private String CHQSAJSZZ;//撤回起诉案件同比
    private String CHQSAJPJS;//撤回起诉案件全国平均数


    private String CHQSAJSL;//撤回起诉案件（数）率
    private String CHQSAJSLTBZZ; //撤回起诉案件（数）率同比


    private String CHQSRS;//撤回起诉人数
    private String CHQSRSZZ;//撤回起诉人数同比
    private String CHQSRPJS;//撤回起诉人数全国平均数


    private String CHQSRSL;//撤回起诉嫌疑人(数)率
    private String CHQSRSLTBZZ;//撤回起诉人数（率）同比

    private String CHQSRSPJPLL;//撤回起诉人数平均偏差率
    private String CHQSAJSPJPLL;//撤回起诉案件数平均偏差率

    private String CHQSRSZB;//撤回起诉人数占比
    private String CHQSAJSZB;//撤回起诉案件占比



}
