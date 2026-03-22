/*package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.Teacher;

//It Becomes loose coupling all methods (using service layer) save,update,delete,patch,getall,customsort,sort,custom methods)
public interface TeacherService
{
	Teacher saveTeacher(Teacher teacher);
	//Optional<Teacher> saveTeacher(Teacher teacher);
	
	Teacher updateTeacher(Teacher teacher);
	
	void deleteTeacher(int id);
	
	Teacher updateName(int id, String name);
	
	List<Teacher> queryByMethod(Teacher teacher);
	
	List<Teacher> sortByName();
	
	List<Teacher> findByAge(Integer age);
	
	List<Teacher> findByName(String name);
	
	List<Teacher> findByNameAndAge(String name, Integer age);
	
	List<Teacher> findByAgeGreaterThan(Integer age);
	
	List<Teacher> findByAgeLessThanEqual(Integer age);

	List<Teacher> getAllTeachers();
}*/


//It Becomes loose coupling
//custom query(update,delete,save)
/*package com.example.demo.service;
public interface TeacherService 
{

	String updateAge(Integer age, Integer id);

	String deleteTeacher(Integer id);

	String saveTeacher(Integer id, String name, Integer age);	
}*/


//It Becomes loose coupling(dto)
/*package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Teacher;

public interface TeacherService 
{

	Teacher saveTeacher(Teacher teacher);
	Teacher updateTeacher(Teacher teacher);
	List<Teacher> queryByMethod(Teacher teacher);
}*/



//It Becomes loose coupling(dao)

package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;

public interface TeacherService 
{

	Teacher save(Teacherdto dto);

    Teacher updateTeacher(Teacher teacher);

    void deleteTeacher(int id);

    Teacher updateName(int id, String name);

    List<Teacher> queryByMethod(Teacher teacher);

    List<Teacher> sortByName();

    List<Teacher> findByAge(Integer age);

    List<Teacher> findByName(String name);

    List<Teacher> findByNameAndAge(String name, Integer age);

    List<Teacher> findByAgeGreaterThan(Integer age);

    List<Teacher> findByAgeLessThanEqual(Integer age);

    List<Teacher> getAllTeachers();
}



