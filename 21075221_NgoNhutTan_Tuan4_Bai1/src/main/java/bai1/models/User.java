package bai1.models;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "users")
public class User implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "first_name")
	@NotNull(message = "First Name must be not null")
	@NotEmpty(message = "First Name must be not empty")
	private String firstName;
	@Column(name = "last_name")
	@NotNull(message = "Last Name must be not null")
	@NotEmpty(message = "Last Name must be not empty")
	private String lastName;
	@NotNull(message = "Email must be not null")
	@NotEmpty(message = "Email must be not empty")
	private String email;
	@NotNull(message = "Password must be not null")
	@NotEmpty(message = "Password must be not empty")
	private String password;
	@Column(name = "birthday", columnDefinition = "date")
	@NotNull(message = "Birthday must be not null")
	private Date birthDay;
	@NotNull(message = "Gender must be not null")
	@NotEmpty(message = "Gender must be not empty")
	private String gender;

	public User() {
		super();
	}

	public User(int id, String firstName, String lastName, String email, String password, Date birthDay,
			String gender) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.birthDay = birthDay;
		this.gender = gender;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Date getBirthDay() {
		return birthDay;
	}

	public void setBirthDay(Date birthDay) {
		this.birthDay = birthDay;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
				+ ", password=" + password + ", birthDay=" + birthDay + ", gender=" + gender + "]";
	}
}