package github.WTFc.service.impl;

import github.WTFc.entity.ClinicRoom;
import github.WTFc.exception.BusinessException;
import github.WTFc.mapper.ClinicRoomMapper;
import github.WTFc.service.ClinicRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 诊室服务实现类
 */
@Service
public class ClinicRoomServiceImpl implements ClinicRoomService {

    @Autowired
    private ClinicRoomMapper clinicRoomMapper;

    @Override
    public List<ClinicRoom> findAll() {
        return clinicRoomMapper.findAll();
    }

    @Override
    public ClinicRoom findById(Integer id) {
        if (id == null) {
            throw new BusinessException("诊室ID不能为空");
        }
        return clinicRoomMapper.findById(id);
    }

    @Transactional // 事务管理
    @Override
    public void addClinicRoom(ClinicRoom clinicRoom) {
        // 校验诊室编号唯一性
        boolean exists = clinicRoomMapper.findAll().stream()
                .anyMatch(room -> room.getRoomNo().equals(clinicRoom.getRoomNo()));
        if (exists) {
            throw new BusinessException("诊室编号已存在");
        }
        // 默认为正常状态
        if (clinicRoom.getStatus() == null) {
            clinicRoom.setStatus("NORMAL");
        }
        clinicRoomMapper.insert(clinicRoom);
    }

    @Transactional
    @Override
    public void updateClinicRoom(ClinicRoom clinicRoom) {
        // 校验存在性
        ClinicRoom existing = clinicRoomMapper.findById(clinicRoom.getId());
        if (existing == null) {
            throw new BusinessException(404, "诊室不存在");
        }
        // 校验编号唯一性（排除自身）
        boolean exists = clinicRoomMapper.findAll().stream()
                .anyMatch(room -> room.getRoomNo().equals(clinicRoom.getRoomNo())
                        && !room.getId().equals(clinicRoom.getId()));
        if (exists) {
            throw new BusinessException("诊室编号已存在");
        }
        clinicRoomMapper.update(clinicRoom);
    }

    @Transactional
    @Override
    public void deleteClinicRoom(Integer id) {
        ClinicRoom clinicRoom = clinicRoomMapper.findById(id);
        if (clinicRoom == null) {
            throw new BusinessException(404, "诊室不存在");
        }
        clinicRoomMapper.delete(id);
    }

    @Override
    public ClinicRoom findByNoAndDeptId(String clinicRoomNo, Integer departmentId) {
        return clinicRoomMapper.findByNoAndDeptId(clinicRoomNo, departmentId);
    }
}