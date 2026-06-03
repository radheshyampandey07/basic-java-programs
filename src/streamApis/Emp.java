package streamApis;

public class Emp {

	Long id;

	String empname;

	Integer age;

	double salary;

	public Emp() {

	}

	public Emp(Long id, String empname, Integer age, double salary) {
		super();
		this.id = id;
		this.empname = empname;
		this.age = age;
		this.salary = salary;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public double getSalary() {
		return this.salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "[id=" + id + ", empname=" + empname + ", age=" + age + ", salary=" + salary + "]";
	}

}
