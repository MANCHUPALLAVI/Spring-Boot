/*package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		System.out.println(run.getClass());
	}
}*/

//how to get objects
/*package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.pojo.Student;
import com.example.demo.pojo.Teacher;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		Student student = run.getBean(Student.class);
		Teacher teacher = run.getBean(Teacher.class);
		student.study();
		teacher.teach();
	}
}*/



//HOW TO SAVE ONE RECORD
/*package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		TeacherRepository repository = run.getBean(TeacherRepository.class);
		System.out.println(repository);
		
		Teacher teacher = new Teacher();
		teacher.setId(101);
		teacher.setName("Pallavi");
		teacher.setAge(22);
		
		Teacher save = repository.save(teacher);
		if(save != null)
		{
			System.out.println(save.getName()+"has been saved");
		}
	}
}*/


//HOW TO SAVE LIST OF RECORDS
/*package com.example.demo;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		TeacherRepository repository = run.getBean(TeacherRepository.class);
		System.out.println(repository);
		
		Teacher teacher = new Teacher();
		teacher.setId(102);
		teacher.setName("Pavani");
		teacher.setAge(21);
		
		Teacher teacher1 = new Teacher();
		teacher1.setId(103);
		teacher1.setName("Keerthi");
		teacher1.setAge(20);
		
		List<Teacher> list = new ArrayList<Teacher>();
		list.add(teacher1);
		list.add(teacher);
		
		List<Teacher> saveAll = repository.saveAll(list);

		if(saveAll != null)
		{
			System.out.println("All teachers saved");
		}
	}
}*/

//HOW TO FETCH ONE RECORD BASED ON ID
/*package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		TeacherRepository repository = run.getBean(TeacherRepository.class);
		System.out.println(repository);
		
		//return type of findById() is optional
		//it will act like if and else
		//findById(101)->if
		//orElseThrow() -> else
		Teacher teacher = repository.findById(101).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		System.out.println(teacher.getName());
	}
}*/


//HOW TO FETCH All RECORDS IN ONE SINGLE TIME
/*package com.example.demo;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		TeacherRepository repository = run.getBean(TeacherRepository.class);
		System.out.println(repository);
		
		List<Teacher> all = repository.findAll();
		if(all != null)
		{
			for(Teacher teacher : all)
			{
				System.out.println(teacher.getName());
			}
		}
	}
}*/


//HOW TO DELETE RECORD BY ID
/*package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.repository.TeacherRepository;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		TeacherRepository repository = run.getBean(TeacherRepository.class);
		System.out.println(repository);
		
		boolean flag = false;
		/*int id = 101;
		repository.deleteById(id);
	
		repository.deleteById(101);
		flag = true;
		if(flag)
		{
			System.out.println("data deleted!!");
		}
	}
}*/


//HOW TO DELETE OBJECT 
/*package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		TeacherRepository repository = run.getBean(TeacherRepository.class);
		System.out.println(repository);
		
		Teacher teacher = repository.findById(102).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		repository.delete(teacher);
		//repository.deleteById(teacher.getId());
	}
}*/


//HOW TO UPDATE DATA
/*package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		TeacherRepository repository = run.getBean(TeacherRepository.class);
		System.out.println(repository);
		
		Teacher teacher = repository.findById(103).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		teacher.setName("Keerthana");
		repository.save(teacher);
	}
}*/


package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Demo1Application 
{
	public static void main(String[] args) 
	{
		ConfigurableApplicationContext run = SpringApplication.run(Demo1Application.class, args);
		
	}
}