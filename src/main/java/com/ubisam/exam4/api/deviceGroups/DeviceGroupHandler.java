package com.ubisam.exam4.api.deviceGroups;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import com.ubisam.exam4.domain.DeviceGroup;

import io.u2ware.common.data.jpa.repository.query.JpaSpecificationBuilder;
import io.u2ware.common.data.rest.core.annotation.HandleBeforeRead;

@Component
@RepositoryEventHandler
public class DeviceGroupHandler {

    @HandleBeforeRead
    public void beforeSearch(DeviceGroup deviceGroup, Specification<DeviceGroup> spec) {

        JpaSpecificationBuilder<DeviceGroup> query = JpaSpecificationBuilder.of(DeviceGroup.class);

        query.where()
                .and().eq("name", deviceGroup.getKeyword()).build(spec);
    }
}
