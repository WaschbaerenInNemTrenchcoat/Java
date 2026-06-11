package warhammer.csv;

import com.opencsv.bean.CsvBindByName;

public class CSVModel {

    @CsvBindByName(column = "id", required = true)
    private Integer id;

    @CsvBindByName(column = "role", required = false )
    private String role;

    @CsvBindByName(column = "loadout", required = false )
    private String loadout;

    @CsvBindByName(column = "virtual", required = false)
    private boolean virtual;

    @CsvBindByName(column = "link", required = true)
    private String link;

    @CsvBindByName(column = "faction_id", required = false)
    private String faction_id;

    @CsvBindByName(column = "source_id", required = false)
    private Double source_id;

    @CsvBindByName(column = "legend", required = false)
    private String legend;

    @CsvBindByName(column = "transport", required = false)
    private String transport;

    @CsvBindByName(column = "leader_head", required = false)
    private String leader_head;

    @CsvBindByName(column = "leader_footer", required = false)
    private String leader_footer;

    @CsvBindByName(column = "damaged_w", required = false)
    private String damaged_w;

    @CsvBindByName(column = "damaged_description", required = false)
    private String damaged_description;

    @CsvBindByName(column = "name", required = true)
    private String name;

    private String m;
    private String t;
    private String sv;
    private String w;
    private String ld;
    private String oc;



    public CSVModel() {
    }

    public CSVModel(Integer id, String role, String loadout, boolean virtual, String link, String faction_id, Double source_id, String transport, String legend, String leader_head, String leader_footer, String damaged_w, String damaged_description, String name) {
        this.id = id;
        this.role = role;
        this.loadout = loadout;
        this.virtual = virtual;
        this.link = link;
        this.faction_id = faction_id;
        this.source_id = source_id;
        this.transport = transport;
        this.legend = legend;
        this.leader_head = leader_head;
        this.leader_footer = leader_footer;
        this.damaged_w = damaged_w;
        this.damaged_description = damaged_description;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLoadout() {
        return loadout;
    }

    public void setLoadout(String loadout) {
        this.loadout = loadout;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isVirtual() {
        return virtual;
    }

    public void setVirtual(boolean virtual) {
        this.virtual = virtual;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getFaction_id() {
        return faction_id;
    }

    public void setFaction_id(String faction_id) {
        this.faction_id = faction_id;
    }

    public Double getSource_id() {
        return source_id;
    }

    public void setSource_id(Double source_id) {
        this.source_id = source_id;
    }

    public String getLegend() {
        return legend;
    }

    public void setLegend(String legend) {
        this.legend = legend;
    }

    public String getTransport() {
        return transport;
    }

    public void setTransport(String transport) {
        this.transport = transport;
    }

    public String getLeader_head() {
        return leader_head;
    }

    public void setLeader_head(String leader_head) {
        this.leader_head = leader_head;
    }

    public String getLeader_footer() {
        return leader_footer;
    }

    public void setLeader_footer(String leader_footer) {
        this.leader_footer = leader_footer;
    }

    public String getDamaged_w() {
        return damaged_w;
    }

    public void setDamaged_w(String damaged_w) {
        this.damaged_w = damaged_w;
    }

    public String getDamaged_description() {
        return damaged_description;
    }

    public void setDamaged_description(String damaged_description) {
        this.damaged_description = damaged_description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getM() {
        return m;
    }

    public void setM(String m) {
        this.m = m;
    }

    public String getT() {
        return t;
    }

    public void setT(String t) {
        this.t = t;
    }

    public String getSv() {
        return sv;
    }

    public void setSv(String sv) {
        this.sv = sv;
    }

    public String getW() {
        return w;
    }

    public void setW(String w) {
        this.w = w;
    }

    public String getLd() {
        return ld;
    }

    public void setLd(String ld) {
        this.ld = ld;
    }

    public String getOc() {
        return oc;
    }

    public void setOc(String oc) {
        this.oc = oc;
    }
}

