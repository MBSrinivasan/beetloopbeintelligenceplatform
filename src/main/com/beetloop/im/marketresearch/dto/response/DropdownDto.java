package com.beetloop.im.marketresearch.dto.response;

import java.util.List;

public class DropdownDto {

    private String name;
    private String type;
    private List<DropdownValuesDto> options;

    public DropdownDto() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public List<DropdownValuesDto> getOptions() { return options; }
    public void setOptions(List<DropdownValuesDto> options) { this.options = options; }
}
