package com.javaweb.converter;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.utils.MapUtil;

@Component
public class BuildingSearchBuilderConverter {
	public BuildingSearchBuilder toBuildingSearchBuilder(Map<String, Object> params, List<String> typeCode) {
		BuildingSearchBuilder buildingSearchBuilder = new BuildingSearchBuilder.Builder()
							  .setName(MapUtil.getObject(params, "name", String.class))
							  .setFloorAera(MapUtil.getObject(params, "floorarea", Long.class))
							  .setWard(MapUtil.getObject(params, "ward", String.class))
							  .setStreet(MapUtil.getObject(params, "street", String.class))
							  .setDistrictcode(MapUtil.getObject(params, "districtcode", Long.class))
							  .setNumberOfBasement(MapUtil.getObject(params, "numberofbasement", Long.class))
							  .setTypeCode(typeCode)
							  .setManageName(MapUtil.getObject(params, "managename", String.class))
							  .setManagerPhoneNumber(MapUtil.getObject(params, "managephonenumber", String.class))
							  .setRentPriceFrom(MapUtil.getObject(params, "rentpricefrom", Long.class))
							  .setRentPriceTo(MapUtil.getObject(params, "rentpriceto", Long.class))
							  .setAreaFrom(MapUtil.getObject(params, "wareafrom", Long.class))
							  .setAreaTo(MapUtil.getObject(params, "areato", Long.class))
							  .setStaffId(MapUtil.getObject(params, "staffid", Long.class))
							  .build();
		
		return buildingSearchBuilder;
	}
}
 