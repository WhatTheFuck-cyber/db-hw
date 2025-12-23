package github.WTFc.mapper;

import github.WTFc.entity.Scheduling;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 排班Mapper接口
 */
@Mapper
public interface SchedulingMapper {

    @Select("SELECT * FROM scheduling ORDER BY start_time DESC")
    List<Scheduling> findAll();

    @Select("SELECT * FROM scheduling WHERE id = #{id}")
    Scheduling findById(Integer id);

    @Select("SELECT * FROM scheduling WHERE doctor_id = #{doctorId} ORDER BY start_time DESC")
    List<Scheduling> findByDoctorId(Integer doctorId);

    @Select("SELECT * FROM scheduling WHERE clinic_room_id = #{clinicRoomId} ORDER BY start_time DESC")
    List<Scheduling> findByClinicRoomId(Integer clinicRoomId);

    @Insert("INSERT INTO scheduling(doctor_id, clinic_room_id, start_time, end_time, status) " +
            "VALUES(#{doctorId}, #{clinicRoomId}, #{startTime}, #{endTime}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Scheduling scheduling);

    @Update("UPDATE scheduling SET " +
            "doctor_id = #{doctorId}, " +
            "clinic_room_id = #{clinicRoomId}, " +
            "start_time = #{startTime}, " +
            "end_time = #{endTime}, " +
            "status = #{status} " +
            "WHERE id = #{id}")
    void update(Scheduling scheduling);

    @Delete("DELETE FROM scheduling WHERE id = #{id}")
    void delete(Integer id);
}
