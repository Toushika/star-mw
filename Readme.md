## To read item:

```yaml
- IoC
- Dependency Injection
- Context
- Profile
- Spring Container:
    - Configuration
    - Bean
    - All Annotations
```

## Terminologies:

```yaml
- clean code:
    - verbose
    - pure function
- Design Pattern:
  - Singleton
```

### Bean
Bean is an object that created, managed and destroyed by Spring.

Ex - A student or Service class object is created by Spring

### Dependency Injection

Dependency injection means Spring gives an object the dependency it needs,  instead of  object creating them by itself.

**Example-**  If a Controller needs a Service, Spring automatically gives the Service to the Controller using Dependency Injection.

**Type Of Injection:**

**Construction Injection:** Dependency is provided through the constructor. This is recommended way

**Setter Injection:** Dependency is provided  using setter method

**Field Injection:** Using @Autowired, Decency is injected directly into the variable


### IoC Container
IoC means inversion of Control. Spring control the objects not you. Ioc container creates, manages, and injects beans (objects).
  
 **What it does**
1. Creates objects (beans)
2. Injects dependencies (Dependency Injection)
3. Manages life cycle of beans (init, destroy, etc.)

**Types of IoC Container**
1. BeanFactory – basic container, only manages beans.
2. ApplicationContext – advanced container, supports events, annotations, i18n, and more.

**Step-by-Step Explanation**
1. When Spring application runs:
    * Spring scans your classes (like @Component, @Service, @Controller)
    * It creates objects (beans) for these classes
    * It stores them in the IoC Container
2. When an object needs a dependency:
    * For example, a Controller needs a Service
    * Spring looks in the IoC Container
    * It injects the existing Service object into the Controller
3. No need to create objects manually using new
    * Spring manages everything automatically

### Profile
* Profile is used to separate configuration for different environments.
* Example environments: development, testing, production.
* Spring will activate only the beans that belong to the active profile.

###  All Important Annotation:

**@Component:** General Purpose Bean

**@Service:** Service Layer Bean

**@Controller:** Web Controller

**@RestController:** Controller for Rest Service

**@Autowired:** Injects dependency automatically

**@Qualifier:** Specifies which bean to inject when multiple beans exist.

**@Configuration:** Marks a class as a Spring configuration class

**@Bean:** Defines a method that returns a bean to be managed by Spring

**@SpringBootApplication:** Main class annotation for Spring Boot apps (includes @Configuration, @EnableAutoConfiguration, @ComponentScan

**@Profile -** activates beans only for a specific environment (dev, test, prod)

**@Transactional:** Marks a method or class to execute in a transaction

**@Aspect:** Marks a class as an aspect (AOP)

**@Valid:** Validates a method parameter or object

**@NotNull, @Size, @Email:** Bean validation constraints

**@Value:** Injects values from properties file or SpEL





