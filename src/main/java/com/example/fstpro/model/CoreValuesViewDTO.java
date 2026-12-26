package com.example.fstpro.model;

public class CoreValuesViewDTO {
    private Long cpfNo;
    private String acronym;
    private String coreValue;
    private String definition;
    private boolean valueSelected;

    public CoreValuesViewDTO(Long cpfNo,String acronym,String coreValue,String definition){
        this.cpfNo=cpfNo;
        this.acronym=acronym;
        this.coreValue=coreValue;
        this.definition=definition;
      if(cpfNo == null){
      valueSelected = false;
      }else{
         valueSelected = true;
      }
    }

    public Long getCpfNo(){return cpfNo;}
    public void setCpfNo(Long cpfNo){this.cpfNo=cpfNo;}

    public String getAcronym(){return acronym;}
    public void setAcronym(String acronym){this.acronym=acronym;}

    public String getCoreValue(){return coreValue;}
    public void setCoreValue(String coreValue){this.coreValue=coreValue;}

    public String getDefinition(){return definition;}
    public void setDefinition(String definition){this.definition=definition;}

    public boolean getValueSelected(){return valueSelected;}
    public void setValueSelected(boolean valueSelected){this.valueSelected=valueSelected;}
}
