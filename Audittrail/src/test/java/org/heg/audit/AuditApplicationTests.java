package org.heg.audit;

import org.junit.Assert;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AuditApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    TestRestTemplate restTemplate;

    @Test
    public void shouldReturnHttpStatusOK() {
        AuditEvent auditEvent = new AuditEvent("test message", ActionType.ADD, "TestApp");
        ResponseEntity<AuditEvent> auditEventResponseEntity = restTemplate.postForEntity("http://localhost:" + port + "/audit", auditEvent, AuditEvent.class);
        Assert.assertNotNull(auditEventResponseEntity);
        Assert.assertNotNull(auditEventResponseEntity.getStatusCode());
        Assert.assertEquals(HttpStatus.OK.value(), auditEventResponseEntity.getStatusCode().value());
    }

}
