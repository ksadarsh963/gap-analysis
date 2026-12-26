package com.example.fstpro.controller;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.fstpro.model.EmployeeGapViewDTO;
import com.example.fstpro.model.ReportsViewDTO;
import com.example.fstpro.repository.CompRepository;
import com.example.fstpro.repository.CoreValuesStatusRepository;
import com.example.fstpro.repository.FlowRepository;
import com.example.fstpro.repository.GapAnalysisRepository;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import software.xdev.chartjs.model.data.BarData;
import software.xdev.chartjs.model.data.DoughnutData;
import software.xdev.chartjs.model.data.PolarData;
import software.xdev.chartjs.model.dataset.BarDataset;
import software.xdev.chartjs.model.dataset.DoughnutDataset;
import software.xdev.chartjs.model.dataset.PolarDataset;
import software.xdev.chartjs.model.options.BarOptions;
import software.xdev.chartjs.model.options.Legend;
import software.xdev.chartjs.model.options.Plugins;
import software.xdev.chartjs.model.options.PolarOptions;
import software.xdev.chartjs.model.charts.BarChart;
import software.xdev.chartjs.model.charts.DoughnutChart;
import software.xdev.chartjs.model.charts.PolarChart;
import software.xdev.chartjs.model.color.Color;

@Named("reportBean")
@SessionScoped 
public class ReportBean implements Serializable{
     @Autowired 
    private FlowRepository flowRepo;

     @Autowired 
    private GapAnalysisRepository gapRepo;

    @Autowired 
    private CompRepository compRepo;

    @Autowired 
    private CoreValuesStatusRepository coreStatusRepo;

    private String selectedYear;
    private String selectedLevel;
    private Long selectedUnitId;
    private Long totalEmpCount;
    private Long submittedEmpCount;
    private List<EmployeeGapViewDTO> empList = new java.util.ArrayList<>();
    private Long highestGap;
    private List<ReportsViewDTO> compCounts = new java.util.ArrayList<>();
    private List<ReportsViewDTO> compLevelCounts = new java.util.ArrayList<>();
    private List<String> yearList = new java.util.ArrayList<>();
    private List<ReportsViewDTO> empLevelCount = new java.util.ArrayList<>();
    private List<ReportsViewDTO> empLevelGapCount = new java.util.ArrayList<>();
    private List<ReportsViewDTO> valueLevelCount = new java.util.ArrayList<>();
    private String empLevelDonutJson;
    private String compCountsChartJson;
    private String levelGapChartJson;
    private String valueLevelChartJson;
    private boolean submitted;
    private String header;
    private String currYear = String.valueOf(java.time.Year.now().getValue());



    @PostConstruct 
    public void findYearList(){
      selectedYear = String.valueOf(java.time.Year.now().getValue());
      Long currYear = Long.valueOf(java.time.Year.now().getValue());
      yearList.clear();
      for(Long i=currYear;i>currYear-11;i--){yearList.add(""+i);}
      
    }

    

    public void fetchAllCounts(){
        submitted=false;
        submittedEmpCount = gapRepo.submittedEmp(selectedYear,selectedUnitId,selectedLevel);
        compCounts= gapRepo.findCompCounts(selectedYear,selectedUnitId,selectedLevel);
        empLevelGapCount = gapRepo.findEmpLevelGapCounts(selectedYear,selectedUnitId,selectedLevel);
        highestGap = gapRepo.findHighestGap(selectedYear,selectedUnitId,selectedLevel);
        valueLevelCount = coreStatusRepo.findValueLevel(selectedYear,selectedUnitId,selectedLevel);
        compLevelCounts = compRepo.findCompLevel(selectedYear,selectedUnitId,selectedLevel);
        if(selectedYear.equals(currYear)){
        totalEmpCount = flowRepo.findEmpCount();
        empLevelCount = flowRepo.findEmpLevelCounts(selectedUnitId,selectedLevel);
        }
        else{
            totalEmpCount =submittedEmpCount;
            empLevelCount = gapRepo.findEmpLevelCounts(selectedYear,selectedUnitId,selectedLevel);
        }
        createBarchartModel();
        createDoughnutModel();
        createLevelGapChartModel();
        createValueLevelChartModel();
        
    }

    public String highestGapView(Long value){
        if(value == highestGap){submitted=false;header="Highest Gap Analysed Employees of "+selectedYear;
        if(highestGap != null){empList = flowRepo.findEmpList(highestGap,selectedYear);}
        else{empList.clear();highestGap=0L;}

    }
    return "reports_view?faces-redirect=true";}

    public String submittedView(Long value){
    if(value == submittedEmpCount){submitted=false;header="Gap Analysis submitted Employees of "+selectedYear;empList = flowRepo.pendingEmp(selectedUnitId,"Approved",selectedLevel,selectedYear,String.valueOf(java.time.Year.now().getValue()));}
    else{empList.clear();submittedEmpCount=0L;}
    return "reports_view?faces-redirect=true";}

    public String pendingView(Long value){
    if(value ==( totalEmpCount - submittedEmpCount)){submitted=true;header="Highest Gap pending Employees of "+selectedYear;empList = flowRepo.pendingEmp(selectedUnitId,"Pending Reporting officer Assigning",selectedLevel,selectedYear,String.valueOf(java.time.Year.now().getValue()));}
    else{submitted=false;empList.clear();}
    return "reports_view?faces-redirect=true";
    }

    public void resetFilters(){
        selectedUnitId=null;
        selectedLevel=null;
        selectedYear=String.valueOf(java.time.Year.now().getValue());
        fetchAllCounts();
    }

    public void createDoughnutModel(){
        if(empLevelCount==null){empLevelDonutJson = null;return; }
        DoughnutData data = new DoughnutData();
        DoughnutDataset dataset = new DoughnutDataset();
        for(int i = 0;i < empLevelCount.size();i++){dataset.addBackgroundColor(generateColor(i));}
        for(ReportsViewDTO dto:empLevelCount){
            if(dto != null){
                data.addLabel(dto.getLabel());
                dataset.addData(dto.getCount());
            }
            
        }
        data.addDataset(dataset);
        DoughnutChart chart = new DoughnutChart(data);
        if(!chart.isDrawable()){empLevelDonutJson = null;return;}
        empLevelDonutJson = new DoughnutChart(data).toJson();
    }

    public void createValueLevelChartModel(){
        if(valueLevelCount==null){valueLevelChartJson = null;return; }
        PolarData data = new PolarData();
        PolarDataset dataset = new PolarDataset();
        for(int i = 0;i < valueLevelCount.size();i++){dataset.addBackgroundColor(generateColor(i));}
        for(ReportsViewDTO dto:valueLevelCount){
            if(dto != null){
                System.out.println(dto.getLabel());
                data.addLabel(dto.getLabel() + " (" + dto.getLabel2() + ")");
                dataset.addData(dto.getCount());
            }    
        }
        data.addDataset(dataset);
        PolarOptions options = new PolarOptions().setResponsive(true).setMaintainAspectRatio(false).setPlugins(new Plugins().setLegend( new Legend().setPosition(Legend.Position.RIGHT)));
        PolarChart chart = new PolarChart(data,options);
        if(!chart.isDrawable()){valueLevelChartJson = null;return;}
        valueLevelChartJson = chart.toJson();
    }

    public void createBarchartModel(){
        if(compCounts==null){compCountsChartJson=null;return;}
        BarData data = new BarData();
        BarDataset dataset = new BarDataset();
        for(int i = 0;i < compCounts.size();i++){dataset.addBackgroundColor(generateColor(i));}
        for(ReportsViewDTO dto:compCounts){
            if(dto != null){
                data.addLabel(dto.getLabel());
                dataset.addData(dto.getCount());
            }
            
        }
        data.addDataset(dataset);
        BarOptions options = new BarOptions().setPlugins(new Plugins().setLegend(new Legend().setDisplay(false)));
        BarChart chart = new BarChart(data,options);
        if(!chart.isDrawable()){compCountsChartJson=null;return;}
        compCountsChartJson = chart.toJson();
    }

    public void createLevelGapChartModel(){
        if(empLevelGapCount==null){levelGapChartJson=null;return;}
        BarData data = new BarData();
        BarDataset dataset = new BarDataset();
        for(int i = 0;i < empLevelGapCount.size();i++){dataset.addBackgroundColor(generateColor(i));}
        for(ReportsViewDTO dto:empLevelGapCount){
            if(dto != null){
                data.addLabel(dto.getLabel());
                dataset.addData(dto.getDoubleCount());
            }
            
        }
        data.addDataset(dataset);
        BarOptions options = new BarOptions().setPlugins(new Plugins().setLegend(new Legend().setDisplay(false)));
        BarChart chart = new BarChart(data,options);
        if(!chart.isDrawable()){levelGapChartJson=null;return;}
        levelGapChartJson = chart.toJson();
    }

    private Color generateColor(int index){
        float hue = (index * 0.61803398875f) % 1.0f;
        java.awt.Color awtColor = java.awt.Color.getHSBColor(hue, 0.7f, 0.85f);
        int r = awtColor.getRed();
        int g = awtColor.getGreen();
        int b = awtColor.getBlue();
        Color palette = new Color(r,g,b);
        return palette;
    }
        

    public List<ReportsViewDTO> getCompLevelCounts() { return compLevelCounts;}
    public void setCompLevelCounts(List<ReportsViewDTO> compLevelCounts) {this.compLevelCounts = compLevelCounts;}

    public List<ReportsViewDTO> getCompCounts() {return compCounts;}
    public void setCompCounts(List<ReportsViewDTO> compCounts) {this.compCounts = compCounts;}

    public Long getHighestGap() {return highestGap;}
    public void setHighestGap(Long highestGap) {this.highestGap = highestGap;}

    public List<EmployeeGapViewDTO> getEmpList() { return empList;}
    public void setEmpList(List<EmployeeGapViewDTO> empList) { this.empList = empList;}

    public Long getSubmittedEmpCount() {return submittedEmpCount;}
    public void setSubmittedEmpCount(Long submittedEmpCount) {this.submittedEmpCount = submittedEmpCount;}

    public String getSelectedYear(){return selectedYear;}
    public void setSelectedYear(String selectedYear){this.selectedYear=selectedYear;}

    public String getCurrYear() {return currYear;}

    public Long getSelectedUnitId() {return selectedUnitId;}
    public void setSelectedUnitId(Long selectedUnitId) {this.selectedUnitId = selectedUnitId;}

    public String getSelectedLevel(){return selectedLevel;}
    public void setSelectedLevel(String selectedLevel){this.selectedLevel=selectedLevel;}

    public Long getTotalEmpCount() {return totalEmpCount;}
    public void setTotalEmpCount(Long totalEmpCount) {this.totalEmpCount = totalEmpCount;}

    public List<String> getYearList(){return yearList;}
    public void setyearList(List<String> yearList){this.yearList=yearList;}

    public List<ReportsViewDTO> getEmpLevelCount() {return empLevelCount;}
    public void setEmpLevelCount(List<ReportsViewDTO> empLevelCount) {this.empLevelCount = empLevelCount;}

    public List<ReportsViewDTO> getEmpLevelGapCount() {return empLevelGapCount;}
    public void setEmpLevelGapCount(List<ReportsViewDTO> empLevelGapCount) {this.empLevelGapCount = empLevelGapCount;}

    public List<ReportsViewDTO> getValueLevelCount() {return valueLevelCount;}
    public void setValueLevelCount(List<ReportsViewDTO> valueLevelCount) { this.valueLevelCount = valueLevelCount;}

    public String getEmpLevelDonutJson() { return empLevelDonutJson;}
    public void setEmpLevelDonutJson(String empLevelDonutJson) {this.empLevelDonutJson = empLevelDonutJson;}

    public String getCompCountsChartJson() {return compCountsChartJson;}
    public void setCompCountsChartJson(String compCountsChartJson) {this.compCountsChartJson = compCountsChartJson;}

    public String getLevelGapChartJson() {return levelGapChartJson;}
    public void setLevelGapChartJson(String levelGapChartJson) {this.levelGapChartJson = levelGapChartJson;}

    public String getValueLevelChartJson() {return valueLevelChartJson;}
    public void setValueLevelChartJson(String valueLevelChartJson) {this.valueLevelChartJson = valueLevelChartJson;}

    public boolean isSubmitted() {return submitted;}
    public void setSubmitted(boolean submitted) {this.submitted = submitted;}

    public String getHeader() {return header; }
    public void setHeader(String header) {this.header = header;}

}
