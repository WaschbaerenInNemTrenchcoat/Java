package warhammer.csv;

import com.opencsv.bean.CsvBindByName;

public class StatsModel {

    @CsvBindByName(column = "datasheet_id", required = true)
    private Integer datasheetId;

    @CsvBindByName(column = "M") private String m;
    @CsvBindByName(column = "T") private String t;
    @CsvBindByName(column = "Sv") private String sv;
    @CsvBindByName(column = "W") private String w;
    @CsvBindByName(column = "Ld") private String ld;
    @CsvBindByName(column = "OC") private String oc;

    public StatsModel() {}

    public Integer getDatasheetId() { return datasheetId; }
    public void setDatasheetId(Integer datasheetId) { this.datasheetId = datasheetId; }
    public String getM() { return m; }
    public void setM(String m) { this.m = m; }
    public String getT() { return t; }
    public void setT(String t) { this.t = t; }
    public String getSv() { return sv; }
    public void setSv(String sv) { this.sv = sv; }
    public String getW() { return w; }
    public void setW(String w) { this.w = w; }
    public String getLd() { return ld; }
    public void setLd(String ld) { this.ld = ld; }
    public String getOc() { return oc; }
    public void setOc(String oc) { this.oc = oc; }
}