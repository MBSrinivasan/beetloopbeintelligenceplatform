package com.beetloop.im.marketresearch.dto.response;

public class DropdownValuesDto {

    private String value;
    private String label;

    public DropdownValuesDto() {}

    public DropdownValuesDto(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
}
