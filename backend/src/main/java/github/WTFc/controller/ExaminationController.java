package github.WTFc.controller;

import github.WTFc.entity.Examination;
import github.WTFc.exception.BusinessException;
import github.WTFc.service.ExaminationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 检查单控制器
 */
@RestController
@RequestMapping("/api/examinations")
public class ExaminationController {

    @Autowired
    private ExaminationService examinationService;

    @GetMapping
    public List<Examination> getAllExaminations() {
        return examinationService.findAll();
    }

    @GetMapping("/{id}")
    public Examination getExaminationById(@PathVariable Integer id) {
        Examination examination = examinationService.findById(id);
        if (examination == null) {
            throw new BusinessException(404, "检查单不存在");
        }
        return examination;
    }

    @GetMapping("/treatment/{treatmentId}")
    public List<Examination> getExaminationsByTreatmentId(@PathVariable Integer treatmentId) {
        return examinationService.findByTreatmentId(treatmentId);
    }

    @PostMapping
    public Examination createExamination(@RequestBody Examination examination) {
        if (examination.getTreatmentId() == null) {
            throw new BusinessException("就诊ID不能为空");
        }
        examinationService.addExamination(examination);
        return examination;
    }

    @PutMapping("/{id}")
    public Examination updateExamination(@PathVariable Integer id, @RequestBody Examination examination) {
        Examination existing = examinationService.findById(id);
        if (existing == null) {
            throw new BusinessException(404, "检查单不存在");
        }
        examination.setId(id);
        examinationService.updateExamination(examination);
        return examination;
    }

    @DeleteMapping("/{id}")
    public void deleteExamination(@PathVariable Integer id) {
        Examination existing = examinationService.findById(id);
        if (existing == null) {
            throw new BusinessException(404, "检查单不存在");
        }
        examinationService.deleteExamination(id);
    }
}
