package github.WTFc.service.impl;

import github.WTFc.entity.Scheduling;
import github.WTFc.mapper.SchedulingMapper;
import github.WTFc.service.SchedulingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 排班服务实现类
 */
@Service
public class SchedulingServiceImpl implements SchedulingService {

    @Autowired
    private SchedulingMapper schedulingMapper;

    @Override
    public List<Scheduling> findAll() {
        return schedulingMapper.findAll();
    }

    @Override
    public Scheduling findById(Integer id) {
        return schedulingMapper.findAll().stream()
                .filter(scheduling -> scheduling.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addScheduling(Scheduling scheduling) {
        schedulingMapper.insert(scheduling);
    }

    @Override
    public void updateScheduling(Scheduling scheduling) {
        schedulingMapper.update(scheduling);
    }

    @Override
    public void deleteScheduling(Integer id) {
        schedulingMapper.delete(id);
    }
}