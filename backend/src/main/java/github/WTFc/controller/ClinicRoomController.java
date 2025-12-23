package github.WTFc.controller;

import github.WTFc.exception.BusinessException;
import github.WTFc.entity.ClinicRoom;
import github.WTFc.service.ClinicRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 诊室控制器
 */
@RestController
@RequestMapping("/api/clinic-rooms")
public class ClinicRoomController {

    @Autowired
    private ClinicRoomService clinicRoomService;

    /**
     * 查询所有诊室
     * @return 诊室列表
     */
    @GetMapping
    public List<ClinicRoom> getAllClinicRooms() {
        return clinicRoomService.findAll();
    }

    /**
     * 根据ID查询诊室
     * @param id 诊室ID
     * @return 诊室信息
     */
    @GetMapping("/{id}")
    public ClinicRoom getClinicRoomById(@PathVariable Integer id) {
        ClinicRoom clinicRoom = clinicRoomService.findById(id);
        if (clinicRoom == null) {
            throw new BusinessException(404, "诊室不存在");
        }
        return clinicRoom;
    }

    /**
     * 添加诊室
     * @param clinicRoom 诊室信息（自动校验）
     */
    @PostMapping
    public void addClinicRoom(@Valid @RequestBody ClinicRoom clinicRoom) {
        clinicRoomService.addClinicRoom(clinicRoom);
    }

    /**
     * 更新诊室信息（RESTful规范优化）
     * @param id 诊室ID（路径参数）
     * @param clinicRoom 诊室信息（自动校验）
     */
    @PutMapping("/{id}")
    public void updateClinicRoom(@PathVariable Integer id, @Valid @RequestBody ClinicRoom clinicRoom) {
        clinicRoom.setId(id); // 确保ID与路径一致，防止篡改
        clinicRoomService.updateClinicRoom(clinicRoom);
    }

    /**
     * 删除诊室
     * @param id 诊室ID
     */
    @DeleteMapping("/{id}")
    public void deleteClinicRoom(@PathVariable Integer id) {
        clinicRoomService.deleteClinicRoom(id);
    }
}