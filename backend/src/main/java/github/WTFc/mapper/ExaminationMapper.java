package github.WTFc.mapper;

import github.WTFc.entity.Examination;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 检查单Mapper接口
 */
@Mapper
public interface ExaminationMapper {

    @Select("SELECT * FROM examination ORDER BY create_time DESC")
    List<Examination> findAll();

    @Select("SELECT * FROM examination WHERE id = #{id}")
    Examination findById(Integer id);

    @Select("SELECT * FROM examination WHERE treatment_id = #{treatmentId} ORDER BY create_time DESC")
    List<Examination> findByTreatmentId(Integer treatmentId);

    @Insert("INSERT INTO examination(treatment_id, item_name, description, create_time, status) " +
            "VALUES(#{treatmentId}, #{itemName}, #{description}, #{createTime}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Examination examination);

    @Update("UPDATE examination SET " +
            "treatment_id = #{treatmentId}, " +
            "item_name = #{itemName}, " +
            "description = #{description}, " +
            "status = #{status} " +
            "WHERE id = #{id}")
    void update(Examination examination);

    @Delete("DELETE FROM examination WHERE id = #{id}")
    void delete(Integer id);
}
