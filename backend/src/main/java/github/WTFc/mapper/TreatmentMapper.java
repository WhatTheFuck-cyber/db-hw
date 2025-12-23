package github.WTFc.mapper;

import github.WTFc.entity.Treatment;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * 就诊Mapper接口
 */
@Mapper
public interface TreatmentMapper {

    @Select("SELECT * FROM treatment ORDER BY treatment_time DESC")
    List<Treatment> findAll();

    @Select("SELECT * FROM treatment WHERE id = #{id}")
    Treatment findById(Integer id);

    @Select("SELECT * FROM treatment WHERE patient_id = #{patientId} ORDER BY treatment_time DESC")
    List<Treatment> findByPatientId(Integer patientId);

    @Select("SELECT * FROM treatment WHERE doctor_id = #{doctorId} ORDER BY treatment_time DESC")
    List<Treatment> findByDoctorId(Integer doctorId);

    /**
     * 查询医生当前就诊中的患者（从 appointment 表查询，包含患者姓名等信息）
     */
    @Select("SELECT a.id as treatment_id, a.patient_id, a.expected_arrival_time as treatment_time, a.status, " +
            "p.name as patient_name, p.phone as patient_phone, p.id_card as patient_id_card, " +
            "dept.name as department_name " +
            "FROM appointment a " +
            "LEFT JOIN patient p ON a.patient_id = p.id " +
            "LEFT JOIN department dept ON a.department_id = dept.id " +
            "WHERE a.department_id = (SELECT department_id FROM employee WHERE id = #{doctorId}) " +
            "AND a.status = '就诊中' " +
            "ORDER BY a.expected_arrival_time ASC")
    List<Map<String, Object>> findActivePatientsByDoctorId(Integer doctorId);

    @Insert("INSERT INTO treatment(patient_id, appointment_id, doctor_id, clinic_room_id, treatment_time, diagnosis, status) " +
            "VALUES(#{patientId}, #{appointmentId}, #{doctorId}, #{clinicRoomId}, #{treatmentTime}, #{diagnosis}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Treatment treatment);

    @Update("UPDATE treatment SET " +
            "patient_id = #{patientId}, " +
            "appointment_id = #{appointmentId}, " +
            "doctor_id = #{doctorId}, " +
            "clinic_room_id = #{clinicRoomId}, " +
            "treatment_time = #{treatmentTime}, " +
            "diagnosis = #{diagnosis}, " +
            "status = #{status} " +
            "WHERE id = #{id}")
    void update(Treatment treatment);

    @Delete("DELETE FROM treatment WHERE id = #{id}")
    void delete(Integer id);
}
