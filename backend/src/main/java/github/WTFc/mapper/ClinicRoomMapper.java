package github.WTFc.mapper;

import github.WTFc.entity.ClinicRoom;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 诊室Mapper接口
 */
@Mapper
public interface ClinicRoomMapper {

    @Select("SELECT * FROM clinic_room")
    List<ClinicRoom> findAll();

    @Select("SELECT * FROM clinic_room WHERE id = #{id}")
    ClinicRoom findById(Integer id);

    @Insert("INSERT INTO clinic_room (room_no, department_id, status) " +
            "VALUES (#{roomNo}, #{departmentId}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id") // 自动生成主键并回写
    void insert(ClinicRoom clinicRoom);

    @Update("UPDATE clinic_room SET room_no = #{roomNo}, " +
            "department_id = #{departmentId}, status = #{status} " +
            "WHERE id = #{id}")
    void update(ClinicRoom clinicRoom);

    @Delete("DELETE FROM clinic_room WHERE id = #{id}")
    void delete(Integer id);

    @Select("SELECT * FROM clinic_room WHERE room_no = #{roomNo}")
    ClinicRoom findByNo(String roomNo);

    @Select("SELECT * FROM clinic_room WHERE room_no = #{roomNo} AND department_id = #{departmentId}")
    ClinicRoom findByNoAndDeptId(@Param("roomNo") String roomNo, @Param("departmentId") Integer departmentId);

    @Select("SELECT * FROM clinic_room WHERE department_id = #{departmentId}")
    List<ClinicRoom> findByDepartmentId(Integer departmentId);
}