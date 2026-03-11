package com.jdc.entity;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class EmbeddedData {
   private String value;
   @ElementCollection
   private List<String> datas;

}