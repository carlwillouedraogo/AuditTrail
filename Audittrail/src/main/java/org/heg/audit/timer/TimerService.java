package org.heg.audit.timer;

import lombok.extern.slf4j.Slf4j;
import org.heg.audit.services.AuditTrailService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TimerService {

    final AuditTrailService auditTrailService;

    public TimerService(AuditTrailService auditTrailService) {
        this.auditTrailService = auditTrailService;
    }

    @Scheduled(fixedRate = 10000)
    public void showLastTenEvent(){
        log.info("Affichage d'un log toutes les 10 secondes");
        log.info(auditTrailService.getAudit().toString());
    }
}
