package com.ubisam.exam4.api.deviceGroups;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.ubisam.exam4.domain.DeviceGroup;

import static io.u2ware.common.docs.MockMvcRestDocs.post;
import static io.u2ware.common.docs.MockMvcRestDocs.get;
import static io.u2ware.common.docs.MockMvcRestDocs.is2xx;
import static io.u2ware.common.docs.MockMvcRestDocs.print;
import static io.u2ware.common.docs.MockMvcRestDocs.result;

import java.util.List;
import java.util.Map;

import static io.u2ware.common.docs.MockMvcRestDocs.put;
import static io.u2ware.common.docs.MockMvcRestDocs.isJson;
import static io.u2ware.common.docs.MockMvcRestDocs.delete;
import static io.u2ware.common.docs.MockMvcRestDocs.is4xx;

@SpringBootTest
@AutoConfigureMockMvc
public class DeviceGroupTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private DeviceGroupDocs docs;

        @Autowired
        private DeviceGroupRepository deviceGroupRepository;

        // CRUD
        @Test
        public void contextLoads() throws Exception {

                // Create
                mockMvc.perform(post("/api/deviceGroups").content(docs::newEntity, "group1")).andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity1"));

                // Read
                String url = docs.context("entity1", "$._links.self.href");
                System.out.println("url :" + url);
                mockMvc.perform(post(url))
                                .andDo(print())
                                .andExpect(is2xx()).andDo(print());

                // Update
                Map<String, Object> entity = docs.context("entity1", "$");
                mockMvc.perform(put(url).content(docs::updateEntity, entity,
                                "로봇1234")).andExpect(is2xx())
                                .andExpect(isJson("$.name", "로봇1234")).andDo(print());

                // Delete
                mockMvc.perform(delete(url)).andExpect(is2xx()).andDo(print());

        }

        // Search

        @Test
        public void contextLoads1() throws Exception {

                // 30개의 deviceGroup 생성
                List<DeviceGroup> deviceGroupList = docs.newEntities(30);
                deviceGroupRepository.saveAll(deviceGroupList);

                // 전체 개수 검증
                mockMvc.perform(post("/api/deviceGroups/search").content(docs::setKeyword, ""))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$.page.totalElements", 30));

                // where 조건 검증
                mockMvc.perform(post("/api/deviceGroups/search").content(docs::setKeyword,
                                "deviceGroup1"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$._embedded.deviceGroups[0].name", "deviceGroup1"));

                // // 페이지네이션 검증
                mockMvc.perform(post("/api/deviceGroups/search")
                                .content(docs::setKeyword, "")
                                .param("page", "5")
                                .param("size", "5"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$.page.totalElements", 30))
                                .andExpect(isJson("$.page.totalPages", 6))
                                .andExpect(isJson("$.page.number", 5))
                                .andExpect(isJson("$.page.size", 5));

                mockMvc.perform(post("/api/deviceGroups/search")
                                .content(docs::setKeyword, "")
                                .param("sort", "id,desc"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$._embedded.deviceGroups[0].id", 30));

        }

}
