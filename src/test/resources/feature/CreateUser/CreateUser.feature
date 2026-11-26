Feature: CreateUser
  #1. Ingresar a `https://petstore.octoperf.com/account/new`.
  #2. Completar todos los campos del formulario con los valores especificados en los datos de prueba.
  #3. Dejar los campos opcionales y las preferencias con sus valores por defecto.
  #4. Hacer clic en el botón **Save Account Information**.
  #* **Resultado Esperado:**
  # El sistema procesa la solicitud y redirige automáticamente al usuario a `/catalog`.
  # No se genera sesión activa ni autenticación automática (según §2 y §5).
  # En la base de datos se crea el registro en estado `ACTIVE`, con la contraseña cifrada mediante algoritmo robusto.

  Background:
    Given ingreso a "https://petstore.octoperf.com/catalog"
    And hago clic en "Sign In"
    And hago clic en "Register Now!"
    Then estoy en la página de registro "https://petstore.octoperf.com/account/new"

  @TC-SIGNUP-01
  Scenario: Registro exitoso con campos obligatorios
    And hago clic en "Sign In"
    When ingreso el username "testerqa01"
    And ingreso el password "P@ssword2026"
    And repito el password "P@ssword2026"
    And ingreso el primer nombre "Ana"
    And ingreso el apellido "Perez"
    And ingreso el email "ana.perez@testqa.com"
    And ingreso el teléfono "912345678"
    And ingreso la dirección "Calle Sol 123"
    And ingreso la ciudad "Santiago"
    And ingreso el estado "RM"
    And ingreso el zip "8320000"
    And ingreso el país "Chile"
    And hago clic en "Save Account Information"
    Then me redirecciona a la página del catálogo de animales
    And no tengo una sesión iniciada
    #aca debo dejar en blanco el adress 2


  @TC-SIGNUP-02
  Scenario: Registro exitoso con campos opcionales y preferencias personalizadas
    When ingreso el username "testerqa02"
    #aca tengo el segundo registro que termina 02 porque el registro anterior ya está registrado  entonces debe ser uno nuevo
    And ingreso el password "P@ssword2026"
    And repito el password "P@ssword2026"
    And ingreso el primer nombre "Ana"
    And ingreso el apellido "Perez"
    And ingreso el email "ana.perez@testqa.com"
    And ingreso el teléfono "912345678"
    And ingreso la dirección "Calle Sol 123"
    And ingreso la ciudad "Santiago"
    And ingreso el estado "RM"
    And ingreso el zip "8320000"
    And ingreso el país "Chile"
    And ingreso la dirección 2 "Depto 402, Torre B"
    # aca debo soleccionar japanese
    And selecciono el idioma "japanese"
    #aca debo seleccionar DOGS
    And selecciono la categoría favorita "DOGS"
    And hacer check en la casilla "Enable MyList"
    And hacer check en la casilla "Enable MyBanner"
    And hacer clic en "Save Account Information"
    Then me redirecciona a la página del catálogo de animales

  @TC-SIGNUP-03
  Scenario: Verificar que el sistema rechaza nombres de usuario con longitud inferior al límite estricto de 10 caracteres (§6.1).
    When    ingreso el username "user9char"
    And ingreso el password "P@ssword2026"
    And repito el password "P@ssword2026"
    And ingreso el primer nombre "Ana"
    And ingreso el apellido "Perez"
    And ingreso el email "ana.perez@testqa.com"
    And ingreso el teléfono "912345678"
    And ingreso la dirección "Calle Sol 123"
    And ingreso la ciudad "Santiago"
    And ingreso el estado "RM"
    And ingreso el zip "8320000"
    And ingreso el país "Chile"
    And hacer clic en "Save Account Information"
    Then sigo estando en en la página de registro
    And validar que aparezca mensaje de error que dice que el User ID debe tener 10 caracteres
    #aca se pide que el maximo de caracteres para username sea hasta 9
    # dejar en blanco el adress 2 porque en el caso 1 es opcional




  @TC-SIGNUP-04
  Scenario: Registro exitoso de un usuario nuevo
    Given ingreso la informacion del nuevo usuario
    |UserId|New Password|Repeat Password|
    |testerqa01|P@ssword2026|P@ssword2026|
    And ingreso la informacion personal de la cuenta
      |First name|First name|Email|Phone|Address 1|Address 2|City|State|Zip|Country|
      |Ana  | Perez | ana.perez@testqa.com | 912345678| Calle Sol 123  |         | Santiago  |  RM   | 8320000  |Chile|
    When hago clic en "Save Account Information"
    Then me redirecciona a la página del catálogo de animales



|




