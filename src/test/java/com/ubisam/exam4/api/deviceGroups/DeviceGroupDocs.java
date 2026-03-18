package com.ubisam.exam4.api.deviceGroups;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import org.springframework.stereotype.Component;

import com.ubisam.exam4.domain.DeviceGroup;

import io.u2ware.common.docs.MockMvcRestDocs;

@Component
public class DeviceGroupDocs extends MockMvcRestDocs {

    public Map<String, Object> newEntity(String name) {

        Map<String, Object> entity = new HashMap<>();
        entity.put("name", name);
        return entity;
    }

    public Map<String, Object> updateEntity(Map<String, Object> entity, String name) {

        entity.put("name", name);
        return entity;
    }

    public List<DeviceGroup> newEntities(int count) {

        return IntStream.rangeClosed(1, count)
                .mapToObj(i -> newEntity("deviceGroup" + i))
                .map(entityMap -> {
                    DeviceGroup deviceGroup = new DeviceGroup();
                    deviceGroup.setName((String) entityMap.get("name"));
                    return deviceGroup;
                })
                .toList();

    }

    public Map<String, Object> setKeyword(String keyword) {
        Map<String, Object> addressGroup = new HashMap<>();
        addressGroup.put("keyword", keyword);
        return addressGroup;
    }

}
