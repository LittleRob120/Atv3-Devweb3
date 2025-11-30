# Automanager

Microserviço Spring Boot para gestão de clientes, empresas, mercadorias, serviços, veículos e vendas.

## Stack
- Java 17
- Spring Boot
  - Web, Data JPA, Security
- H2 (dev/test), perfis de execução
- OpenAPI/Swagger UI
- Logback

Arquivos principais:
- Aplicação: [`com.autobots.automanager.AutomanagerApplication`](src/main/java/com/autobots/automanager/AutomanagerApplication.java)
- OpenAPI: [`com.autobots.automanager.config.OpenApiConfig`](src/main/java/com/autobots/automanager/config/OpenApiConfig.java)
- Segurança: [`com.autobots.automanager.config.SecurityConfig`](src/main/java/com/autobots/automanager/config/SecurityConfig.java)
- Web CORS: [`com.autobots.automanager.config.WebConfig`](src/main/java/com/autobots/automanager/config/WebConfig.java)
- Controladores REST:
  - [`com.autobots.automanager.controles.CredencialControle`](src/main/java/com/autobots/automanager/controles/CredencialControle.java)
  - [`com.autobots.automanager.controles.EmpresaControle`](src/main/java/com/autobots/automanager/controles/EmpresaControle.java)
  - [`com.autobots.automanager.controles.MercadoriaControle`](src/main/java/com/autobots/automanager/controles/MercadoriaControle.java)
  - [`com.autobots.automanager.controles.ServicoControle`](src/main/java/com/autobots/automanager/controles/ServicoControle.java)
  - [`com.autobots.automanager.controles.UsuarioControle`](src/main/java/com/autobots/automanager/controles/UsuarioControle.java)
  - [`com.autobots.automanager.controles.VeiculoControle`](src/main/java/com/autobots/automanager/controles/VeiculoControle.java)
  - [`com.autobots.automanager.controles.VendaControle`](src/main/java/com/autobots/automanager/controles/VendaControle.java)

## Perfis e configuração
- application.properties: [`resources/application.properties`](src/main/resources/application.properties)
- Perfis: dev, test, prod
  - `application-dev.properties`, `application-test.properties`, `application-prod.properties`
- Log: [`resources/logback-spring.xml`](src/main/resources/logback-spring.xml)

Selecione o perfil via variável de ambiente `SPRING_PROFILES_ACTIVE` ou argumento `--spring.profiles.active=dev`.

## Build
```sh
# Windows
mvnw.cmd clean package

# Linux/Mac
./mvnw clean package
```

## Execução
```sh
# Dev (H2)
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

# Prod (ajuste propriedades)
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

## API Docs
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

Configuração: [`com.autobots.automanager.config.OpenApiConfig`](src/main/java/com/autobots/automanager/config/OpenApiConfig.java)

## Segurança
- Configuração: [`com.autobots.automanager.config.SecurityConfig`](src/main/java/com/autobots/automanager/config/SecurityConfig.java)
- CORS: [`com.autobots.automanager.config.WebConfig`](src/main/java/com/autobots/automanager/config/WebConfig.java)

## Testes
```sh
./mvnw test
```
Tests em [`com.autobots.automanager.AutomanagerApplicationTests`](src/test/java/com/autobots/automanager/AutomanagerApplicationTests.java) e serviços:
- [`CredencialServiceTests`](src/test/java/com/autobots/automanager/CredencialServiceTests.java)
- [`EmpresaServiceTests`](src/test/java/com/autobots/automanager/EmpresaServiceTests.java)
- [`MercadoriaServiceTests`](src/test/java/com/autobots/automanager/MercadoriaServiceTests.java)
- [`ServicoServiceTests`](src/test/java/com/autobots/automanager/ServicoServiceTests.java)
- [`UsuarioServiceTests`](src/test/java/com/autobots/automanager/UsuarioServiceTests.java)
- [`VeiculoServiceTests`](src/test/java/com/autobots/automanager/VeiculoServiceTests.java)
- [`VendaServiceTests`](src/test/java/com/autobots/automanager/VendaServiceTests.java)

## Estrutura de domínios
Entidades em [`com.autobots.automanager.entidades`](src/main/java/com/autobots/automanager/entidades):
- `Usuario`, `Empresa`, `Mercadoria`, `Servico`, `Veiculo`, `Venda`, `Credencial`, etc.
Enums em [`com.autobots.automanager.enumeracoes`](src/main/java/com/autobots/automanager/enumeracoes):
- `PerfilUsuario`, `TipoDocumento`, `TipoVeiculo`

## HATEOAS
Assemblers em [`com.autobots.automanager.hateoas`](src/main/java/com/autobots/automanager/hateoas):
- `EmpresaModelAssembler`, `MercadoriaModelAssembler`, `CredencialModelAssembler`, etc.

## Execução no VS Code
- Use o terminal integrado para `./mvnw spring-boot:run`.
- Veja logs no Output pane (Spring Boot).
- Rode testes pela aba de Testes integrada.

## Licença
Uso acadêmico/educacional.
