package com.bmsoft.analysis.common.model;

public class SdBasicRequestDto {

    private String bmId;
    private String dwbm;
    private String fdwbm;
    private String type;
    private String startDate;
    private String endDate;
//    private String dm;
//    private String lx;
//    private String bmsah;
//    private String xyr;
//    private String jcg;
//    private String orderCol;
//    private String sfzh;
//    private String limit;
//    private String page;

    public String getBmId() {
        return bmId;
    }

    public void setBmId(String bmId) {
        this.bmId = bmId;
    }

    public String getDwbm() {
        return dwbm;
    }

    public void setDwbm(String dwbm) {
        this.dwbm = dwbm;
    }

    public String getFdwbm() {
        return fdwbm;
    }

    public void setFdwbm(String fdwbm) {
        this.fdwbm = fdwbm;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}
