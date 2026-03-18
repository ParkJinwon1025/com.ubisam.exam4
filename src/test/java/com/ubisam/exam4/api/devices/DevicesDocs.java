package com.ubisam.exam4.api.devices;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails.Address;
import org.springframework.stereotype.Component;

import com.ubisam.exam4.domain.Device;

import io.u2ware.common.docs.MockMvcRestDocs;

@Component
public class DevicesDocs extends MockMvcRestDocs {

    public Map<String, Object> newEntity(String name) {

        Map<String, Object> entity = new HashMap<>();
        entity.put("name", name);
        entity.put("type", super.randomText("type"));
        return entity;

    }

    public Map<String, Object> updateEntity(Map<String, Object> entity, String name) {

        entity.put("name", name);
        return entity;

    }

    // Device를 지정한 개수만큼 생성
    public List<Device> newEntities(int count) {
        return IntStream.rangeClosed(1, count)
                .mapToObj(i -> newEntity("device" + i))
                .map(entityMap -> {
                    Device device = new Device();
                    device.setName((String) entityMap.get("name"));
                    device.setType((String) entityMap.get("type"));
                    return device;
                })
                .toList();
    }

}
