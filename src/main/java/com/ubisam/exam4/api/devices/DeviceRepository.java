package com.ubisam.exam4.api.devices;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RestResource;

import com.ubisam.exam4.domain.Device;

public interface DeviceRepository extends JpaRepository<Device, Long> {

    // @RestResource(exported = false)
    List<Device> findByName(String name);
}
