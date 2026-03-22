package com.example.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@Service
public class TeacherdaoImpl implements Teacherdao
{
	 @Autowired
	 private TeacherRepository repository;
	

	@Override
	public Teacher saveTeacher(Teacher teacher) 
	{
		return repository.save(teacher);	
	}

    @Override
    public Teacher updateTeacher(Teacher teacher)
    {
        return repository.save(teacher);
    }

    @Override
    public void deleteTeacher(int id)
    {
        repository.deleteById(id);
    }

    @Override
    public Teacher updateName(int id, String name)
    {
        Teacher teacher = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invalid ID"));

        teacher.setName(name);
        return repository.save(teacher);
    }

    @Override
    public List<Teacher> queryByMethod(Teacher teacher)
    {
        Example<Teacher> example = Example.of(teacher);
        return repository.findAll(example);
    }

    @Override
    public List<Teacher> sortByName()
    {
        return repository.findAll(Sort.by("name"));
    }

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
        return repository.findByNameAndAge(name, age);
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
}



