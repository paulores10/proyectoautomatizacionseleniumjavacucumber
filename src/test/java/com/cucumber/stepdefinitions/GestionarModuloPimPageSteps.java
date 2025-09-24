package com.cucumber.stepdefinitions;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.pages.GestionarModuloPimPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

//Framework seleniunc-cucumber-java


public class GestionarModuloPimPageSteps extends BaseTest {
	
	GestionarModuloPimPage crearPim = new GestionarModuloPimPage();
	
	@Then("^El usuario ingresa al modulo pim$")
	public void ElUsuarioIngresaAlModuloPim() throws InterruptedException {
		crearPim.usuarioIngresaAlModuloPim();
	}
	
	@Then("^El usuario hace clic en ingresar empleado$")
	public void ElUsuarioHaceClicEnIngresar() throws InterruptedException {
		crearPim.usuarioHaceClicEnIngresar();
	}
	
	@Then("^El usuario ingresa el nombre completo y el ID del empleado$")
	public void elUsuarioIngresaElNombreCompletoYIdDelEmpleado() throws InterruptedException {
		crearPim.usuarioIngresaElNombreCompletoYIdDelEmpleado();
	}
	
	@Then("^El usuario guarda el formulario con los datos$")
	public void elUsuarioGuardaElFormularioConLosDatos() throws InterruptedException {
		crearPim.usuarioGuardaElFormularioConLosDatos();
	}
	
}

 
