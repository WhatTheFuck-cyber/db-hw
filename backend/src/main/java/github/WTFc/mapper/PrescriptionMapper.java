package github.WTFc.mapper;

import github.WTFc.entity.Prescription;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 处方Mapper接口
 */
@Mapper
public interface PrescriptionMapper {

    @Select("SELECT * FROM prescription ORDER BY create_time DESC")
    List<Prescription> findAll();

    @Select("SELECT * FROM prescription WHERE id = #{id}")
    Prescription findById(Integer id);

    @Select("SELECT * FROM prescription WHERE treatment_id = #{treatmentId} ORDER BY create_time DESC")
    List<Prescription> findByTreatmentId(Integer treatmentId);

    @Insert("INSERT INTO prescription(treatment_id, drug_name, dosage, frequency, create_time, status) " +
            "VALUES(#{treatmentId}, #{drugName}, #{dosage}, #{frequency}, #{createTime}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Prescription prescription);

    @Update("UPDATE prescription SET " +
            "treatment_id = #{treatmentId}, " +
            "drug_name = #{drugName}, " +
            "dosage = #{dosage}, " +
            "frequency = #{frequency}, " +
            "status = #{status} " +
            "WHERE id = #{id}")
    void update(Prescription prescription);

    @Delete("DELETE FROM prescription WHERE id = #{id}")
    void delete(Integer id);
}
