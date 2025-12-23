package github.WTFc.mapper;

import github.WTFc.entity.Appointment;
import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * 预约Mapper接口
 */
@Mapper
public interface AppointmentMapper {

    @Select("SELECT * FROM appointment")
    List<Appointment> findAll();

    @Insert("INSERT INTO appointment(patient_id, department_id, expected_arrival_time, status, create_time, voucher_no) " +
            "VALUES(#{patientId}, #{departmentId}, #{expectedArrivalTime}, #{status}, #{createTime}, #{voucherNo})")
    void insert(Appointment appointment);

    // 修复：补全update语句的所有字段（去掉省略号）
    @Update("UPDATE appointment SET " +
            "patient_id=#{patientId}, " +
            "department_id=#{departmentId}, " +
            "expected_arrival_time=#{expectedArrivalTime}, " +
            "status=#{status}, " +
            "create_time=#{createTime}, " +
            "voucher_no=#{voucherNo} " +
            "WHERE id=#{id}")
    void update(Appointment appointment);

    @Delete("DELETE FROM appointment WHERE id=#{id}")
    void delete(Integer id);

    @Select("SELECT * FROM appointment WHERE id = #{id}")
    Appointment findById(int id);

    // 修复：添加动态SQL注解，支持多条件查询（时间参数用字符串兼容）
    @Select("<script>" +
            "SELECT a.* FROM appointment a " +
            "LEFT JOIN patient p ON a.patient_id = p.id " +
            "<where>" +
            "   <if test='patientId != null'>AND a.patient_id = #{patientId}</if> " +
            "   <if test='departmentId != null'>AND a.department_id = #{departmentId}</if> " +
            "   <if test='phone != null and phone != \"\"'>AND p.phone = #{phone}</if> " +
            "   <if test='status != null and status != \"\"'>AND a.status = #{status}</if> " +
            "   <if test='startTime != null and startTime != \"\"'>AND a.expected_arrival_time &gt;= #{startTime}</if> " +
            "   <if test='endTime != null and endTime != \"\"'>AND a.expected_arrival_time &lt;= #{endTime}</if> " +
            "</where>" +
            " ORDER BY a.create_time DESC" +
            "</script>")
    List<Appointment> searchAppointments(Integer patientId, Integer departmentId, String phone, String status, String startTime, String endTime);
}