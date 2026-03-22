/*package com.example.demo.service;


//It Becomes loose coupling all methods( using service class) (save,update,delete,patch,getall,customsort,sort,custom methods)
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@Service  
public  class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository repository;

    //save operation
	@Override
	public Teacher saveTeacher(Teacher teacher) 
	{
		return repository.save(teacher);
	}
	
	//save operation
    /*@Override
    public Optional<Teacher> saveTeacher(Teacher teacher) 
    {
        return Optional.ofNullable(repository.save(teacher));
    }

	//update operation(update all fields)
	@Override
	public Teacher updateTeacher(Teacher teacher)
	{
	    repository.findById(teacher.getId()).orElseThrow(() -> new RuntimeException("INVALID ID!!"));
	    return repository.save(teacher);
	}
    //Delete operation by url
	@Override
	public void deleteTeacher(int id)
	{
		repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		repository.deleteById(id);
	}
	
	//update operation(update only certain fields)
	@Override
	public Teacher updateName(int id, String name)
	{
	    Teacher teacher = repository.findById(id).orElseThrow(() -> new RuntimeException("INVALID ID!!"));
	    teacher.setName(name);
	    return repository.save(teacher);
	}
	
	//customsort(queryByMethod)
	@Override
	public List<Teacher> queryByMethod(Teacher teacher)
	{
		 System.out.println(teacher.getName());
		 Example<Teacher> example = Example.of(teacher);
		 System.out.println("hii");
		 List<Teacher> list = repository.findAll(example);
		 System.out.println(list);
		 for(Teacher teacher2 : list)
		 {
			 System.out.println(teacher2.getName());
		 }
		 return list;
	}

    //sort
	@Override
	public List<Teacher> sortByName()
	{
		return repository.findAll(Sort.by("age"));
		//return repository.findAll(Sort.by("name"));
		//return repository.findAll(Sort.by("age").and(Sort.by("name")));
		//return repository.findAll(Sort.by("name").and(Sort.by("age")).descending());
	}

	//custom methods
	@Override
	public List<Teacher> findByAge(Integer age) 
	{
		return repository.findByAge(age);	
	}

	@Override
	public List<Teacher> findByName(String name) 
	{
		return repository.findByName(name);	
	}

	@Override
	public List<Teacher> findByNameAndAge(String name, Integer age)
	{
		return repository.findByNameAndAge(name,age);	
		
	}

	@Override
	public List<Teacher> findByAgeGreaterThan(Integer age) 
	{
		return repository.findByAgeGreaterThan(age);
	}
		
	@Override
	public List<Teacher> findByAgeLessThanEqual(Integer age)
	{
		return repository.findByAgeLessThanEqual(age);
	}

	@Override
	public List<Teacher> getAllTeachers() 
	{
		return repository.findAll();
	}	
}*/



/*package com.example.demo.service;

//It Becomes loose coupling
//custom query(update,delete,save)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.repository.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository repository;

    @Override
    @Transactional
    public String saveTeacher(Integer id, String name, Integer age) {

        int res = repository.saveTeacher(id, name, age);
        return res >= 1 ? "Data saved!!" : "Data not saved!!";
    }

    @Override
    @Transactional
    public String updateAge(Integer age, Integer id) {

        int row = repository.updateage(age, id);
        return row >= 1 ? "Update Done" : "Update Not Done";
    }

    @Override
    @Transactional
    public String deleteTeacher(Integer id) {

        int row = repository.deleteByIdCustom(id);
        return row >= 1 ? "Delete Done" : "Delete Not Done";
    }
}*/


//It Becomes loose coupling(dto)
/*package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService 
{
	 @Autowired
	 private TeacherRepository repository;

	 //save 
	 @Override
	 public Teacher saveTeacher(Teacher teacher) 
	 {
	    return repository.save(teacher);
	 }
	 
	 //update
	 @Override
	 public Teacher updateTeacher(Teacher teacher) 
	 {
		repository.findById(teacher.getId()).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		return repository.save(teacher);
	 }

	 //customsort(queryByMethod)
	 @Override
	 public List<Teacher> queryByMethod(Teacher teacher) 
	 {
		 System.out.println(teacher.getName());
		 Example<Teacher> example = Example.of(teacher);
		 System.out.println("hii");
		 List<Teacher> list = repository.findAll(example);
		 System.out.println(list);
		 for(Teacher teacher2 : list)
		 {
			 System.out.println(teacher2.getName());
		 }
		 return list;
	 }	 
}*/




//It Becomes loose coupling(dao)
package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.Teacherdao;
import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;

@Service
public class TeacherServiceImpl implements TeacherService 
{
	 @Autowired
	 private Teacherdao dao;

	 //save 
	 @Override
     public Teacher save(Teacherdto dto) 
     {
         return dao.saveTeacher(convertdto(dto));
     }

     public Teacher convertdto(Teacherdto dto) 
     {
         Teacher teacher = new Teacher();
         teacher.setId(dto.getId());
         teacher.setName(dto.getName());
         teacher.setAge(dto.getAge());
         return teacher;
	    //return repository.save(teacher);
     }

    @Override
    public Teacher updateTeacher(Teacher teacher)
    {
        return dao.updateTeacher(teacher);
    }

    @Override
    public void deleteTeacher(int id)
    {
        dao.deleteTeacher(id);
    }

    @Override
    public Teacher updateName(int id, String name)
    {
        return dao.updateName(id, name);
    }

    @Override
    public List<Teacher> queryByMethod(Teacher teacher)
    {
        return dao.queryByMethod(teacher);
    }

    @Override
    public List<Teacher> sortByName()
    {
        return dao.sortByName();
    }

    @Override
    public List<Teacher> findByAge(Integer age)
    {
        return dao.findByAge(age);
    }

    @Override
    public List<Teacher> findByName(String name)
    {
        return dao.findByName(name);
    }

    @Override
    public List<Teacher> findByNameAndAge(String name, Integer age)
    {
        return dao.findByNameAndAge(name, age);
    }

    @Override
    public List<Teacher> findByAgeGreaterThan(Integer age)
    {
        return dao.findByAgeGreaterThan(age);
    }

    @Override
    public List<Teacher> findByAgeLessThanEqual(Integer age)
    {
        return dao.findByAgeLessThanEqual(age);
    }

    @Override
    public List<Teacher> getAllTeachers()
    {
        return dao.getAllTeachers();
    }
}