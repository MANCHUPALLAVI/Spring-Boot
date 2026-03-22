/*package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Teacher;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer>
{
	

}*/

//custom methods
package com.example.demo.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Teacher;
@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer>
{
    //custom methods
	@Query(value="from Teacher where age = :age")
	List<Teacher> findByAge( Integer age);
	
	@Query(value="from Teacher where name = :name")
	List<Teacher> findByName(String name);
	
	List<Teacher> findByNameAndAge(String name, Integer age);
	
	List<Teacher> findByAgeGreaterThan(Integer age);
	
	List<Teacher> findByAgeLessThanEqual(Integer age);
}


//custom queries(update,delete,save)
/*package com.example.demo.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Teacher;
@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer>
{

	//update operation (custom query)
	@Modifying
	@Transactional
	@Query(value=" update Teacher t set t.age=:age where t.id=:id")
	public int updateage(Integer age, Integer id);

	//delete operation (custom query)
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM Teacher WHERE id = :id")
	public int deleteByIdCustom(@Param("id") Integer id);
	
	//custom native sql queries(save operation (custom query))
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO " + "teacher (id, name, age) VALUES (:id,:name,:age)", nativeQuery = true)
	public int saveTeacher(Integer id, String name, Integer age);
	
}*/


