/*package com.example.demo.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeacherController
{
	@GetMapping("/welcome")
	public void welcome()
	{
		System.out.println("Welcome teacher");
	}
	
	@GetMapping("/home")
	public void home()
	{
		System.out.println("Welcome to home teacher");
	}
}*/


//How To create API's
/*package com.example.demo.restcontroller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeacherController
{
	@GetMapping("/welcome")
	public String welcome()
	{
		System.out.println("Welcome teacher");
		return "Welcome teacher";
	}
	
	@GetMapping("/home")
	public String home()
	{
		System.out.println("Welcome to home teacher");
		return "Welcome to home teacher";
	}
	
	@PostMapping("/login")
	public String login()
	{
		System.out.println("this is login");
		return "login!!";
	}
	
	@PutMapping("/profile")
	public String profile()
	{
		System.out.println("this is profile");
		return "profile!!";
	}
	
	@DeleteMapping("/settings")
	public String settings()
	{
		System.out.println("this is settings");
		return "settings!!";
	}
}*/


//How to get the data from database
/*package com.example.demo.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@RestController
public class TeacherController
{
	@Autowired
	private TeacherRepository repository;
	
	@GetMapping("/getall")
	public List<Teacher> getallTeachers()
	{
		System.out.println("get teacherss");
		return repository.findAll();
		//localhost:8080/getall
	}
}*/

//It becomes tight coupling
/*package com.example.demo.restcontroller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@RestController
public class TeacherController
{
	@Autowired
	private TeacherRepository repository;
	
	@GetMapping("/getall")
	public List<Teacher> getallTeachers()
	{
		System.out.println("get teacherss");
		return repository.findAll();
		//localhost:8080/getall
	}
	
	//save operation
	@PostMapping("/save")
	public Teacher save(@RequestBody Teacher teacher)
	{
		return repository.save(teacher);
		//localhost:8080/save
	}
	
	//update operation(update all fields)
	@PutMapping("/update")
	public Teacher update(@RequestBody Teacher teacher)
	{
		repository.findById(teacher.getId()).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		return repository.save(teacher);
		//localhost:8080/update
	}
	
	//Delete operation by url
	@DeleteMapping("/delete")
	public void delete(@RequestParam int id)
	{
	    repository.findById(id).orElseThrow(() -> new RuntimeException("INVALID ID!!"));
	    repository.deleteById(id);
	    //localhost:8080/delete?id=101
	}
}*/

//It becomes tight coupling
/*package com.example.demo.restcontroller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@RestController
@RequestMapping("/teacher")
public class TeacherController
{
	@Autowired
	private TeacherRepository repository;
	
	@GetMapping//getall
	public List<Teacher> getallTeachers()
	{
		System.out.println("get teacherss");
		return repository.findAll();
		//localhost:8080/teacher
	}
	
	@GetMapping("/{id}") //getById
	//public Teacher getonebyone(@PathVariable int id, String name)//null
	public Teacher getonebyone(@PathVariable int id)
	{
		System.out.println("get teacherss");
		return repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		//localhost:8080/teacher/getById/101
	}
	

	@GetMapping("/{id}/{name}") 
	public Teacher getonebyone(@PathVariable int id, @PathVariable String name)
	//public Teacher getonebyone(@PathVariable int id, String name)//null
	{
		System.out.println("get teacherss");
		System.out.println(name);
		return repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		//localhost:8080/teacher/getById?id=101&name=pallavi
	}
	
	
	@GetMapping("/getById") //getById
	public Teacher getone(@RequestParam int id)
	{
		System.out.println("get teacherss");
		return repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		//localhost:8080/teacher/getById?id=101
	}
	
	//save operation
	@PostMapping
	public Teacher save(@RequestBody Teacher teacher)
	{
		return repository.save(teacher);
		//localhost:8080/teacher
	}
	
	//update operation(update all fields)
	@PutMapping
	public Teacher update(@RequestBody Teacher teacher)
	{
		repository.findById(teacher.getId()).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		return repository.save(teacher);
		//localhost:8080/teacher
	}
	
	//Delete operation by url
	@DeleteMapping
	public void delete(@RequestParam int id)
	{
		repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		repository.deleteById(id);
		//localhost:8080/teacher?id=101
	}
	
	//update operation(update only certain fields)
	@PatchMapping
	public Teacher update(@RequestParam int id, @RequestParam String name)
	{
		Teacher teacher = repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		teacher.setName(name);
		return repository.save(teacher);
		//localhost:8080/teacher?id=101&name=pallavi
	}
}*/
	
//It becomes tight coupling
/*package com.example.demo.restcontroller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@RestController
@RequestMapping("/teacher")
public class TeacherController
{
	@Autowired
	private TeacherRepository repository;
	
	@GetMapping//getall
	public List<Teacher> getallTeachers()
	{
		System.out.println("get teacherss");
		return repository.findAll();
		//localhost:8080/teacher
	}
	
	@GetMapping("/{id}") //getById
	//public Teacher getonebyone(@PathVariable int id, String name)//null
	public Teacher getonebyone(@PathVariable int id)
	{
		System.out.println("get teacherss");
		return repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		//localhost:8080/teacher/getById/101
	}
	

	@GetMapping("/{id}/{name}") 
	public Teacher getonebyone(@PathVariable int id, @PathVariable String name)
	//public Teacher getonebyone(@PathVariable int id, String name)//null
	{
		System.out.println("get teacherss");
		System.out.println(name);
		return repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		//localhost:8080/teacher/getById?id=101&name=pallavi
		//localhost:8080/teacher/getById/101/pallavi
	}
	
	
	@GetMapping("/getById") //getById
	public Teacher getone(@RequestParam int id)
	{
		System.out.println("get teacherss");
		return repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		//localhost:8080/teacher/getById?id=101
	}
	
	//save operation
	@PostMapping
	public Teacher save(@RequestBody Teacher teacher)
	{
		return repository.save(teacher);
		//localhost:8080/teacher
	}
	
	//update operation(update all fields)
	@PutMapping
	public Teacher update(@RequestBody Teacher teacher)
	{
		repository.findById(teacher.getId()).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		return repository.save(teacher);
		//localhost:8080/teacher
	}
	
	//Delete operation by url
	/*@DeleteMapping
	public void delete(@RequestParam int id)
	{
		repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		repository.deleteById(id);
		//localhost:8080/teacher?id=101
	}
	
	//update operation(update only certain fields)
	@PatchMapping
	public Teacher update(@RequestParam int id, @RequestParam String name)
	{
		Teacher teacher = repository.findById(id).orElseThrow(()->new RuntimeException("INVALID ID!!"));
		teacher.setName(name);
		return repository.save(teacher);
		//localhost:8080/teacher?id=101&name=pallavi
	}
	
	/*@GetMapping("/customsort")
	public List<Teacher> querybymethod(@RequestBody Teacher teacher)
	{
		 Example<Teacher> of = Example.of(teacher);
		return repository.findAll(of);
		//localhost:8080/teacher/customsort
	}*/
	
	//Delete operation by url
	/*@DeleteMapping
	public String delete(@RequestParam(defaultValue = "Guest") String name)
	{
		System.out.println(name);
		return "Hello "+name;
		//localhost:8080/teacher
	}
	
	//by default this required = true
	@DeleteMapping
	public void delete(@RequestParam(required = false) String name)
	{
		System.out.println("Hello"+name);
		//localhost:8080/teacher?name=pavani
	}
	//customsort (queryByMethod)
	@GetMapping("/customsort")
	public List<Teacher> queryByMethod(@RequestBody Teacher teacher)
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
		 //localhost:8080/teacher/customsort
	}
	
	@GetMapping("/sortbyname")
	public List<Teacher> sortByName()
	{
		//return repository.findAll(Sort.by("age"));
		//return repository.findAll(Sort.by("name"));
		//return repository.findAll(Sort.by("age").and(Sort.by("name")));
		return repository.findAll(Sort.by("name").and(Sort.by("age")).descending());
		//localhost:8080/teacher/sortbyname
	}
	
	//Custom Methods
	@GetMapping("/getbyage")
	public List<Teacher> getbyage(@RequestParam Integer age)
	{
		return repository.findByAge(age);
		//localhost:8080/teacher/getbyage?age=24
		
	}
	
	//Custom Methods
	@GetMapping("/getbyname")
	public List<Teacher> getbyname(@RequestParam String name)
	{
		return repository.findByName(name);
		//localhost:8080/teacher/getbyname?name=pavani
	}
	
	//Custom Methods
	@GetMapping("/getbynameandage")
	public List<Teacher> getbynameandage(@RequestParam Integer age, String name)
	{
		return repository.findByNameAndAge(name,age);
		//localhost:8080/teacher/getbynameandage?name=pavani&age=24
	}
	
	//Custom Methods
	@GetMapping("/agegreaterthan")
	public List<Teacher> agegreaterthan(@RequestParam Integer age)
	{
	    return repository.findByAgeGreaterThan(age);
	    //localhost:8080/teacher/agegreaterthan?age=19
	}
	
	//Custom Methods
	@GetMapping("/lessthanageequal")
	public List<Teacher> lessthanageequal(@RequestParam Integer age)
	{
	    return repository.findByAgeLessThanEqual(age);
	    //localhost:8080/teacher/lessthanageequal?age=23
	}	
}*/

//It Becomes loose coupling all methods (save,update,delete,patch,getall,customsort,sort,custom methods)
//introducing service layer
/*package com.example.demo.restcontroller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Teacher;
import com.example.demo.service.TeacherService;

@RestController
@RequestMapping("/teacher")
public class TeacherController
{
	@Autowired
	private TeacherService service;
	
	
	 //  Get All Teachers
    @GetMapping
    public List<Teacher> getAllTeachers() 
    {
        return service.getAllTeachers();
        // http://localhost:8080/teacher
    }
	
	//save operation
	@PostMapping
	public Teacher save(@RequestBody Teacher teacher)
	{
		return service.saveTeacher(teacher);
		//localhost:8080/teacher
	}
	/*@PostMapping
	 public Optional<Teacher> save(@RequestBody Teacher teacher)
	 {
		 return service.saveTeacher(teacher);
		 // POST → localhost:8080/teacher
	 }
	
	//update operation(update all fields)
	@PutMapping
	public Teacher update(@RequestBody Teacher teacher)
	{
	    return service.updateTeacher(teacher);
	    //localhost:8080/teacher
	}
	
	//Delete operation by url
	@DeleteMapping
	public String delete(@RequestParam int id)
	{
	    service.deleteTeacher(id);
	    return "Deleted Successfully";
	  //localhost:8080/teacher?id=101
	}
	
	//update operation(update only certain fields)
	@PatchMapping
	public Teacher updateName(@RequestParam int id, @RequestParam String name)
	{
	    return service.updateName(id, name);
	  //localhost:8080/teacher?id=101&name=pallavi
	}
	
	//customsort(queryByMethod)
	@GetMapping("/customsort")
	public List<Teacher> queryByMethod(@RequestBody Teacher teacher)
	{
		return service.queryByMethod(teacher);
		//localhost:8080/teacher/customsort
	}
	
	@GetMapping("/sortbyname")
	public List<Teacher> sortByName()
	{
	    return service.sortByName();
	  //localhost:8080/teacher/sortbyname
	}
		
	//Custom Methods
	@GetMapping("/getbyage")
	public List<Teacher> getbyage(@RequestParam Integer age)
	{
		return service.findByAge(age);
		//localhost:8080/teacher/getbyage?age=24		
	}
		
	//Custom Methods
	@GetMapping("/getbyname")
	public List<Teacher> getbyname(@RequestParam String name)
	{
		return service.findByName(name);
		//localhost:8080/teacher/getbyname?name=pavani
	}
		
	//Custom Methods
	@GetMapping("/getbynameandage")
	public List<Teacher> getbynameandage(@RequestParam Integer age, String name)
	{
		return service.findByNameAndAge(name,age);
		//localhost:8080/teacher/getbynameandage?name=pavani&age=24
	}
		
	//Custom Methods
	@GetMapping("/agegreaterthan")
	public List<Teacher> agegreaterthan(@RequestParam Integer age)
	{
		return service.findByAgeGreaterThan(age);
		 //localhost:8080/teacher/agegreaterthan?age=19
	}
		
	//Custom Methods
	@GetMapping("/lessthanageequal")
	public List<Teacher> lessthanageequal(@RequestParam Integer age)
	{
		 return service.findByAgeLessThanEqual(age);
		  //localhost:8080/teacher/lessthanageequal?age=23
	}
}*/

//It becomes tight coupling(custom query example(update,delete,save))
/*package com.example.demo.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.repository.TeacherRepository;
@RestController
@RequestMapping("/teacher")
public class TeacherController
{
	@Autowired
	private TeacherRepository repository;
	
	//update operation (custom query)
	@PutMapping
	public String updateage(@RequestParam Integer age,@RequestParam Integer id)
	{
		int row = repository.updateage(age, id);
		if(row >= 1)
		{
			return "update Done";
		}
		else
		{
			return "update not done";
		}
		//localhost:8080/teacher?age=21&id=104	
	}
	
	//delete operation (custom query)
	@DeleteMapping
	public String delete(@RequestParam Integer id)
	{
	    int row = repository.deleteByIdCustom(id);

	    if(row >= 1)
	        return "Delete Done";
	    else
	        return "Delete Not Done";
	    
	   //localhost:8080/teacher?id=104
	}
	
	//save operation (custom query)
	@PostMapping
	public String saveTeacher(@RequestParam Integer id,@RequestParam String name,@RequestParam Integer age)
	{
	    int res = repository.saveTeacher(id, name, age);

	    if(res >= 1)
	    {
	        return "Data saved!!";
	    }
	    else
	    {
	        return "Data not saved!!";
	    }
	   //localhost:8080/teacher?id=101&name=Pallavi&age=21
	}
}*/

//loosecoupling(introducing service layer)
//custom query example(update,delete,save)
/*package com.example.demo.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.TeacherService;

@RestController
@RequestMapping("/teacher")
public class TeacherController 
{
    @Autowired
    private TeacherService service;

  //update operation (custom query)
    @PutMapping
    public String updateage(@RequestParam Integer age,@RequestParam Integer id) 
    {
    	return service.updateAge(age, id);
    	//localhost:8080/teacher?age=21&id=104	
    }

  //delete operation (custom query)
    @DeleteMapping
    public String delete(@RequestParam Integer id) 
    {
        return service.deleteTeacher(id);
        //localhost:8080/teacher?id=104
    }

  //save operation (custom query)
    @PostMapping
    public String saveTeacher(@RequestParam Integer id, @RequestParam String name, @RequestParam Integer age)
    {

        return service.saveTeacher(id, name, age);
      //localhost:8080/teacher?id=101&name=Pallavi&age=21
    }
}*/
	



//It becomes tight coupling(dto)
/*package com.example.demo.restcontroller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;
@RestController
@RequestMapping("/teacher")
public class TeacherController
{
	@Autowired
	private TeacherRepository repository;
	
	//save operation(DTO needed)
    @PostMapping("/save")
    public Teacher saveTeacher(@RequestBody Teacherdto dto) 
    {

    	Teacher teacher = new Teacher();
    	BeanUtils.copyProperties(dto, teacher);
    	//teacher.setId(dto.getId());
        return repository.save(teacher);
      //localhost:8080/teacher/save
    }
    
  //update operation(update all fields)->DTO needed
  	@PutMapping
  	public Teacher update(@RequestBody Teacherdto dto)
  	{
  		Teacher teacher = new Teacher();
  		BeanUtils.copyProperties(dto, teacher);
  		repository.findById(teacher.getId()).orElseThrow(()->new RuntimeException("INVALID ID!!"));
  		return repository.save(teacher);
  		//localhost:8080/teacher
  	}
  	
  	//Delete operation by url (no need DTO)
  	//Sorting (no need DTO)
	//Custom Query (no need DTO)
  	//GET ALL DTO NOT REQUIRED
  	//GET BY ID  DTO NOT REQUIRED
  	
  	//(PATCH)update operation(update only certain fields)->DTO optional
  	
  	//customsort
  	/*@PostMapping("/customsort")
  	public List<Teacher> querybymethod(@RequestBody Teacherdto dto)
  	{
  		Teacher teacher = new Teacher();
    	BeanUtils.copyProperties(dto, teacher);
    	//teacher.setId(dto.getId());
  		 Example<Teacher> of = Example.of(teacher);
  		return repository.findAll(of);
  		//localhost:8080/teacher/customsort
  	}
  	
  	//customsort(queryByMethod)
  	@GetMapping("/customsort")
  	public List<Teacher> querybymethod(@RequestBody Teacherdto dto)
	{
  		Teacher teacher = new Teacher();
    	BeanUtils.copyProperties(dto, teacher);
    	//teacher.setId(dto.getId());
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
		 //localhost:8080/teacher/customsort
	}
}*/



//It becomes loose coupling(dto)
/*package com.example.demo.restcontroller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;
import com.example.demo.service.TeacherService;
@RestController
@RequestMapping("/teacher")
public class TeacherController
{

    @Autowired
    private TeacherService service;

  //save operation(DTO needed)
    @PostMapping
    public Teacher save(@RequestBody Teacherdto dto) 
    {
        Teacher teacher = new Teacher();   
        BeanUtils.copyProperties(dto, teacher);  
        return service.saveTeacher(teacher);
      //localhost:8080/teacher/save
    }
    
  //update operation(update all fields)->DTO needed
  	@PutMapping
  	public Teacher update(@RequestBody Teacherdto dto)
  	{
  		Teacher teacher = new Teacher();   
        BeanUtils.copyProperties(dto, teacher);  
  		return service.saveTeacher(teacher);
  		//localhost:8080/teacher
  	}
  	
  	
    //Delete operation by url (no need DTO)
  	//Sorting (no need DTO)
	//Custom Query (no need DTO)
  	//GET ALL DTO NOT REQUIRED
  	//GET BY ID  DTO NOT REQUIRED
  	//(PATCH)update operation(update only certain fields)->DTO optional
  	
    //customsort(queryByMethod)
  	@GetMapping("/customsort")
  	public List<Teacher> querybymethod(@RequestBody Teacherdto dto)
	{
  		Teacher teacher = new Teacher();
    	BeanUtils.copyProperties(dto, teacher);
		return service.queryByMethod(teacher);
		 //localhost:8080/teacher/customsort
	}
 }*/


//It becomes loose coupling(dao)

/*package com.example.demo.restcontroller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;
import com.example.demo.service.TeacherService;
@RestController
@RequestMapping("/teacher")
public class TeacherController
{

    @Autowired
    private TeacherService service;

  //save operation
    @PostMapping
    public Teacher save(@RequestBody Teacherdto dto) 
    {
        return service.save(dto);
      //localhost:8080/teacher
    }

    //update all fields
    @PutMapping
    public Teacher update(@RequestBody Teacher teacher)
    {
        return service.updateTeacher(teacher);
      //localhost:8080/teacher
    }

    //delete by url
    @DeleteMapping
    public void delete(@RequestParam int id)
    {
        service.deleteTeacher(id);
      //localhost:8080/teacher?id=101
    }
    
  //update operation(update only certain fields)
    @PatchMapping
    public Teacher updateName(@RequestParam int id, @RequestParam String name)
    {
        return service.updateName(id, name);
      //localhost:8080/teacher?id=101&name=pallavi
    }
    
  //customsort(queryByMethod)
    @GetMapping("/customsort")
    public List<Teacher> queryByMethod(@RequestBody Teacher teacher)
    {
    	return service.queryByMethod(teacher);
    	//localhost:8080/teacher/customsort
    }

    //sort
    @GetMapping("/sortbyname")
    public List<Teacher> sort()
    {
        return service.sortByName();
      //localhost:8080/teacher/sortbyname
    }

    //custom methods
    @GetMapping("/getbyage")
    public List<Teacher> getbyage(@RequestParam Integer age)
    {
    	return service.findByAge(age);
    	//localhost:8080/teacher/getbyage?age=24		
    }
    
    @GetMapping("/getbyname")
    public List<Teacher> getbyname(@RequestParam String name)
    {
    	return service.findByName(name);
    	//localhost:8080/teacher/getbyname?name=pavani
    }
    
    @GetMapping("/getbynameandage")
    public List<Teacher> getbynameandage(@RequestParam Integer age, String name)
    {
    	return service.findByNameAndAge(name,age);
    	//localhost:8080/teacher/getbynameandage?name=pavani&age=24
    }
    
    @GetMapping("/agegreaterthan")
    public List<Teacher> agegreaterthan(@RequestParam Integer age)
    {
    	return service.findByAgeGreaterThan(age);
    	 //localhost:8080/teacher/agegreaterthan?age=19
    }
    
    @GetMapping("/lessthanageequal")
    public List<Teacher> lessthanageequal(@RequestParam Integer age)
    {
    	 return service.findByAgeLessThanEqual(age);
    	  //localhost:8080/teacher/lessthanageequal?age=23
    }
    
    //get all
    @GetMapping
    public List<Teacher> getAll()
    {
        return service.getAllTeachers();
        //localhost:8080/teacher
    }
}*/


//local exception handling
/*package com.example.demo.restcontroller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;
import com.example.demo.exceptionhandling.TeacherIdNotFound;
import com.example.demo.repository.TeacherRepository;
import com.example.demo.service.TeacherService;
@RestController
@RequestMapping("/teacher")
public class TeacherController
{

    @Autowired
    private TeacherRepository repository;

   //save operation
    @PostMapping
    public Teacher saveTeacher(@RequestBody Teacherdto dto) 
    {

    	Teacher teacher = new Teacher();
    	BeanUtils.copyProperties(dto, teacher);
    	//teacher.setId(dto.getId());
        return repository.save(teacher);
      //localhost:8080/teacher
    }
    @ExceptionHandler
    //public void handleArithematic(ArithmeticException e)
    public String handleArithematic(ArithmeticException e)
    {
    	//System.out.println("Exception Handled!");
    	return "Exception Handled!";
    }
    
    //Global exception handling
   //update operation(all fields)
  	@PutMapping("/update")
  	public Teacher updateTeacher(@RequestParam String name, @RequestParam Integer id) throws TeacherIdNotFound 
  	{
  		Teacher teacher = repository.findById(id).orElseThrow(()->new TeacherIdNotFound("Invalid ID!!"));
  		teacher.setName(name);
  		return repository.save(teacher);
  		//localhost:8080/teacher/update?name=pallavi&id=101
  	}
  	
  //Delete operation by url
  	@DeleteMapping
  	public void delete(@RequestParam Integer id) throws TeacherIdNotFound
  	{
  		repository.findById(id).orElseThrow(()->new TeacherIdNotFound("INVALID ID!!"));
  		repository.deleteById(id);
  		//localhost:8080/teacher?id=101
  	}
  	
  	//update operation(update only certain fields)
  	@PatchMapping
  	public Teacher update(@RequestParam Integer id, @RequestParam String name)throws TeacherIdNotFound
  	{
  		Teacher teacher = repository.findById(id).orElseThrow(()->new TeacherIdNotFound("INVALID ID!!"));
  		teacher.setName(name);
  		return repository.save(teacher);
  		//localhost:8080/teacher?id=101&name=pallavi
  	}

}*/


//ResponseStructure
/*package com.example.demo.restcontroller;

import java.time.LocalDateTime;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;
import com.example.demo.exceptionhandling.TeacherIdNotFound;
import com.example.demo.repository.TeacherRepository;
import com.example.demo.response.ResponseStructure;
import com.example.demo.service.TeacherService;
@RestController
@RequestMapping("/teacher")
public class TeacherController
{

    @Autowired
    private TeacherRepository repository;

   //save operation
    @PostMapping
    public ResponseStructure<Teacher> saveTeacher(@RequestBody Teacherdto dto) 
    {

    	Teacher teacher = new Teacher();
    	BeanUtils.copyProperties(dto, teacher);
    	//teacher.setId(dto.getId());
        Teacher tch = repository.save(teacher);
      //localhost:8080/teacher
        if(tch != null)
        {
        	ResponseStructure<Teacher> resp = new ResponseStructure<Teacher>();
        	resp.setStatusCode(200);
        	resp.setMsg("SUCCESS");
        	resp.setData(tch);
        	resp.setDateTime(LocalDateTime.now());
        	return resp;
        }
        else
        {
        	ResponseStructure<Teacher> resp = new ResponseStructure<Teacher>();
        	resp.setStatusCode(403);
        	resp.setMsg("BAD REQUEST");
        	resp.setData(null);
        	resp.setDateTime(LocalDateTime.now());
        	return resp;
        	
        }
    }
}*/


//ResponseEntity
package com.example.demo.restcontroller;

import java.time.LocalDateTime;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Teacherdto;
import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;
import com.example.demo.response.ResponseStructure;
@RestController
@RequestMapping("/teacher")
public class TeacherController
{

    @Autowired
    private TeacherRepository repository;

   //save operation
    @PostMapping
    public ResponseEntity<ResponseStructure<Teacher>> saveTeacher(@RequestBody Teacherdto dto) 
    {

    	Teacher teacher = new Teacher();
    	BeanUtils.copyProperties(dto, teacher);
    	//teacher.setId(dto.getId());
        Teacher tch = repository.save(teacher);
      //localhost:8080/teacher
        if(tch != null)
        {
        	ResponseStructure<Teacher> resp = new ResponseStructure<Teacher>();
        	resp.setStatusCode(201);
        	resp.setMsg("SUCCESS");
        	resp.setData(tch);
        	resp.setDateTime(LocalDateTime.now());
        	//return new ResponseEntity<ResponseStructure<Teacher>>(resp,HttpStatus.OK);
        	return new ResponseEntity<ResponseStructure<Teacher>>(resp,HttpStatus.CREATED);
        	//return new ResponseEntity<>(HttpStatus.OK);
        	
        }
        else
        {
        	ResponseStructure<Teacher> resp = new ResponseStructure<Teacher>();
        	resp.setStatusCode(403);
        	resp.setMsg("BAD REQUEST");
        	resp.setData(null);
        	resp.setDateTime(LocalDateTime.now());
        	return new ResponseEntity<ResponseStructure<Teacher>>(resp,HttpStatus.BAD_GATEWAY);

        }
    }
}