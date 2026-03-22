package com.example.demo.dao;

import java.util.List;

import com.example.demo.entity.Teacher;

public interface Teacherdao
{

    Teacher saveTeacher(Teacher teacher);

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