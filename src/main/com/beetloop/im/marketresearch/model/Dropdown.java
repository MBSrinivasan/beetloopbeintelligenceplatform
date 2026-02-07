package com.beetloop.im.marketresearch.model;

import com.beetloop.im.marketresearch.dto.response.DropdownDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class Dropdown {

    @Id
    @Field(targetType = FieldType.STRING)
    private String id;
    private String pageName;
    private List<DropdownDto> dropDowns;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPageName() { return pageName; }
    public void setPageName(String pageName) { this.pageName = pageName; }
    public List<DropdownDto> getDropDowns() { return dropDowns; }
    public void setDropDowns(List<DropdownDto> dropDowns) { this.dropDowns = dropDowns; }
}
