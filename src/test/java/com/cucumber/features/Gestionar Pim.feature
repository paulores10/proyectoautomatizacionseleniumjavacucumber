Feature: Crear empleado en Pim

Scenario: Ingreso al sistema en PIM y creo un empleado
Given Que el usuario esta en el Home Page
When Verificar que el usuario este en el Home Page
Then El usuario ingresa las credenciales
Then El usuario ingresa al modulo pim
Then El usuario hace clic en ingresar empleado
And El usuario ingresa el nombre completo y el ID del empleado
And El usuario guarda el formulario con los datos
