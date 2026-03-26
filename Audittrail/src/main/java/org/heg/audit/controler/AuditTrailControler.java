package org.heg.audit.controler;

import lombok.extern.slf4j.Slf4j;
import org.heg.audit.ActionType;
import org.heg.audit.AuditEvent;
import org.heg.audit.entity.Audit;
import org.heg.audit.services.AuditTrailService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@Slf4j
@RestController
public class AuditTrailControler {

    final AuditTrailService auditTrailService;

    public AuditTrailControler(AuditTrailService auditTrailService) {
        this.auditTrailService = auditTrailService;
    }

    @PostMapping("/audit")
    public void addAutitEventPerson(@RequestBody AuditEvent auditEvent) {
        long start = System.currentTimeMillis();
        log.info("receive request auditEvent");
        Audit audit = new Audit();
        audit.setMessage(auditEvent.getMessage());
        audit.setActionType(auditEvent.getActionType());
        audit.setCreationDate(auditEvent.getCreationDate());
        audit.setApplicationSource(auditEvent.getApplicationSource());
        auditTrailService.addAuditEvent(audit);
    }

    @GetMapping("/audits")
    public void getAudit(){
        auditTrailService.getAudit();
    }

    @PostMapping("/v1/audit")
    @Async // Bien si la méthode est void/ pas bien si elle retourne quelque chose
    public void addAuditEventPerson(@RequestBody AuditEvent auditEvent) {
        long start = System.currentTimeMillis();
        log.info("receive request auditEvent");
        Audit audit = new Audit();
        audit.setMessage(auditEvent.getMessage());
        audit.setActionType(auditEvent.getActionType());
        audit.setCreationDate(auditEvent.getCreationDate());
        audit.setApplicationSource(auditEvent.getApplicationSource());
        auditTrailService.addAuditEvent(audit);

        try{
            Thread.sleep(10000);
        }catch(InterruptedException e){
            throw new RuntimeException(e);
        }
    }
}
