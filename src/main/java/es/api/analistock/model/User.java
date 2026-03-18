package es.api.analistock.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name ="Usuario")
public class User implements UserDetails {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idUsuario")
	private Long idUser;
	
	@Column(name="Username")
	private String username;
	
	@Column(name="Password")
	private String password;
	
	@Column(name="Nombre_Completo")
	private String fullName;
	
	@Column(name="Edad")
	private Integer age;
	
	@Column(name="Email")
	private String email;
	
	@Column(name="Sexo")
	private String sex;
	
	@Column(name="Perfil_Riesgo")
	private String riskProfile;
	
	@Column(name="Rol")
	private String role;

	@OneToMany(mappedBy="user")
	private List<FavoritesAuthorsUser> favoritesAutors;
	
	@OneToMany(mappedBy="user")
	private List<FavoritesStocksUser> favoritesUsers;
	
	
	public List<FavoritesAuthorsUser> getFavoritesAutors() {
		return favoritesAutors;
	}



	public void setFavoritesAutors(List<FavoritesAuthorsUser> favoritesAutors) {
		this.favoritesAutors = favoritesAutors;
	}



	public List<FavoritesStocksUser> getFavoritesUsers() {
		return favoritesUsers;
	}



	public void setFavoritesUsers(List<FavoritesStocksUser> favoritesUsers) {
		this.favoritesUsers = favoritesUsers;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	public User() {
		super();
	}



	public Long getIdUser() {
		return idUser;
	}



	public void setIdUser(Long idUser) {
		this.idUser = idUser;
	}



	public String getUsername() {
		return username;
	}



	public void setUsername(String username) {
		this.username = username;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public String getFullName() {
		return fullName;
	}



	public void setFullName(String fullName) {
		this.fullName = fullName;
	}



	public Integer getAge() {
		return age;
	}



	public void setAge(Integer age) {
		this.age = age;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getSex() {
		return sex;
	}



	public void setSex(String sex) {
		this.sex = sex;
	}



	public String getRiskProfile() {
		return riskProfile;
	}



	public void setRiskProfile(String riskProfile) {
		this.riskProfile = riskProfile;
	}



	public String getRole() {
		return role;
	}



	public void setRole(String role) {
		this.role = role;
	}



	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {

		List<SimpleGrantedAuthority> list = new ArrayList<>();
		list.add(new SimpleGrantedAuthority("ROLE_" + this.role));
		return list;
	}

	
}
