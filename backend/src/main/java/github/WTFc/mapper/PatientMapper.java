package github.WTFc.mapper;

import github.WTFc.entity.Patient;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 患者Mapper接口
 * 提供患者数据的CRUD及多条件查询操作
 */
@Mapper
public interface PatientMapper {

    @Select("SELECT * FROM patient")
    List<Patient> findAll();

    @Select("SELECT * FROM patient WHERE id = #{id}")
    Patient findById(Integer id);

    @Insert("INSERT INTO patient(name, gender, id_card, phone, register_time) " +
            "VALUES(#{name}, #{gender}, #{idCard}, #{phone}, #{registerTime})")
    void insert(Patient patient);

    @Update("UPDATE patient SET name=#{name}, gender=#{gender}, id_card=#{idCard}, " +
            "phone=#{phone}, register_time=#{registerTime} WHERE id=#{id}")
    void update(Patient patient);

    @Delete("DELETE FROM patient WHERE id = #{id}")
    void delete(Integer id);

    // 多条件查询患者（使用动态SQL）
    @Select("<script>" +
            "SELECT DISTINCT p.* FROM patient p " +
            "LEFT JOIN treatment t ON p.id = t.patient_id " +
            "LEFT JOIN clinic_room cr ON t.clinic_room_id = cr.id " +
            "<where>" +
            "   <if test='name != null and name != \"\"'>AND p.name LIKE CONCAT('%', #{name}, '%')</if>" +
            "   <if test='phone != null and phone != \"\"'>AND p.phone = #{phone}</if>" +
            "   <if test='idCard != null and idCard != \"\"'>AND p.id_card = #{idCard}</if>" +
            "   <if test='clinicRoomNo != null and clinicRoomNo != \"\"'>AND cr.room_no = #{clinicRoomNo}</if>" +
            "   <if test='treatmentTime != null and treatmentTime != \"\"'>AND DATE(t.treatment_time) = #{treatmentTime}</if>" +
            "</where>" +
            "ORDER BY p.register_time DESC" +
            "</script>")
    List<Patient> searchPatients(
            @Param("name") String name,
            @Param("phone") String phone,
            @Param("idCard") String idCard,
            @Param("clinicRoomNo") String clinicRoomNo,
            @Param("treatmentTime") String treatmentTime
    );

    // 患者简要信息查询（前台使用）
    @Select("SELECT p.id, p.name, p.phone, MAX(t.treatment_time) as last_treatment_time, " +
            "MAX(c.room_no) as clinic_room_no, MAX(t.status) as status " +
            "FROM patient p " +
            "LEFT JOIN treatment t ON p.id = t.patient_id " +
            "LEFT JOIN clinic_room c ON t.clinic_room_id = c.id " +
            "GROUP BY p.id " +
            "HAVING MAX(t.status) IN ('就诊中', '待就诊') OR MAX(t.status) IS NULL " +
            "ORDER BY MAX(t.treatment_time) DESC")
    List<Map<String, Object>> selectPatientBriefInfo();
}