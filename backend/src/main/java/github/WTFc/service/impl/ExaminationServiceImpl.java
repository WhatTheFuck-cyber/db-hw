package github.WTFc.service.impl;

import github.WTFc.entity.Examination;
import github.WTFc.mapper.ExaminationMapper;
import github.WTFc.service.ExaminationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 检查单服务实现类
 */
@Service
public class ExaminationServiceImpl implements ExaminationService {

    @Autowired
    private ExaminationMapper examinationMapper;

    @Override
    public List<Examination> findAll() {
        return examinationMapper.findAll();
    }

    @Override
    public Examination findById(Integer id) {
        return examinationMapper.findAll().stream()
                .filter(examination -> examination.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addExamination(Examination examination) {
        examinationMapper.insert(examination);
    }

    @Override
    public void updateExamination(Examination examination) {
        examinationMapper.update(examination);
    }

    @Override
    public void deleteExamination(Integer id) {
        examinationMapper.delete(id);
    }

    @Override
    public List<Examination> findByTreatmentId(Integer treatmentId) {
        return examinationMapper.findByTreatmentId(treatmentId);
    }
}