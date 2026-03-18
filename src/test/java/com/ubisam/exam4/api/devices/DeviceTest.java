package com.ubisam.exam4.api.devices;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.ubisam.exam4.domain.Device;

import static io.u2ware.common.docs.MockMvcRestDocs.post;
import static io.u2ware.common.docs.MockMvcRestDocs.get;
import static io.u2ware.common.docs.MockMvcRestDocs.put;
import static io.u2ware.common.docs.MockMvcRestDocs.delete;

import static io.u2ware.common.docs.MockMvcRestDocs.is2xx;
import static io.u2ware.common.docs.MockMvcRestDocs.isJson;
import static io.u2ware.common.docs.MockMvcRestDocs.print;
import static io.u2ware.common.docs.MockMvcRestDocs.result;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc
public class DeviceTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private DevicesDocs docs;

        @Autowired
        private DeviceRepository deviceRepository;

        // CRUD
        @Test
        public void contextLoads() throws Exception {

                // Create - C
                mockMvc.perform(post("/api/devices").content(docs::newEntity, "robot1")).andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity1"));

                // Read
                String url = docs.context("entity1", "$._links.self.href");
                System.out.println("url : " + url);

                mockMvc.perform(get(url)).andExpect(is2xx());

                // Update
                Map<String, Object> entity = docs.context("entity1", "$");
                mockMvc.perform(put(url).content(docs::updateEntity, entity, "로봇1234")).andExpect(is2xx())
                                .andExpect(isJson("$.name", "로봇1234"));

                // Delete
                mockMvc.perform(delete(url)).andExpect(is2xx());

        }

        // Search
        @Test
        public void contextLoads1() throws Exception {

                List<Device> devices = docs.newEntities(30);
                deviceRepository.saveAll(devices);

                // 전체 개수 확인
                mockMvc.perform(get("/api/devices"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$.page.totalElements", 30));

                // 링크 목록 확인
                mockMvc.perform(get("/api/devices/search")).andDo(print()).andExpect(is2xx());

                // 이름이 "device1"인 Device 찾기
                mockMvc.perform(get("/api/devices/search/findByName").param("name",
                                "device6")).andDo(print())
                                .andExpect(is2xx()).andExpect(isJson("$._embedded.devices[0].name",
                                                "device6"));

                // Search fourth Page
                mockMvc.perform(get("/api/devices").param("page", "4").param("size",
                                "5")).andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$.page.totalElements", 30))
                                .andExpect(isJson("$.page.size", 5))
                                .andExpect(isJson("$.page.totalPages", 6))
                                .andExpect(isJson("$.page.number", 4));

                // 정렬 검증
                mockMvc.perform(get("/api/devices")
                                .param("sort", "name,desc")
                                .param("size", "10")
                                .param("page", "0"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$._embedded.devices[0].name", "device9"));

        }

        // Difference
        @Test
        public void contextLoads2() throws Exception {

        }

        // find one after update/delete
        @Test
        public void contextLoads3() throws Exception {

        }

}
