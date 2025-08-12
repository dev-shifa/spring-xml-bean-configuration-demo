# Spring Boot Bean Configuration Demo

A comprehensive demonstration project showcasing Spring Framework's core concepts including XML-based bean configuration, dependency injection, and factory method patterns.

## 🚀 App Name Suggestions

Choose any of these names for your GitHub repository:
- `spring-bean-config-demo`
- `spring-xml-di-tutorial`
- `springboot-bean-factory-demo`
- `spring-dependency-injection-guide`

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Step-by-Step Code Explanation](#step-by-step-code-explanation)
- [How to Run](#how-to-run)
- [Debugging Guide](#debugging-guide)
- [Key Concepts](#key-concepts)
- [Common Issues & Solutions](#common-issues--solutions)

## 🎯 Project Overview

This project demonstrates:
- **XML-based Bean Configuration** in Spring Boot
- **Constructor Dependency Injection**
- **Property Injection**
- **Factory Method Pattern** for bean creation
- **ApplicationContext** usage

## 📋 Prerequisites

- Java 8 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)
- Basic understanding of Spring Framework

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── springboot/
│   │       └── project/
│   │           ├── App.java                    # Main Application Class
│   │           ├── bean/
│   │           │   └── UserConfig.java         # Configuration Bean
│   │           └── service/
│   │               ├── UserService.java        # Service with Constructor DI
│   │               └── OrderService.java       # Factory Method Bean
│   └── resources/
│       └── applicationContext.xml              # XML Bean Configuration
├── pom.xml                                    # Maven Dependencies
└── README.md                                  # This file
```

## 🔍 Step-by-Step Code Explanation

### 1. **Main Application Class (`App.java`)**

```java
@SpringBootApplication
public class App {
    public static void main(String[] args) {
        // Step 1: Start Spring Boot Application
        SpringApplication.run(App.class, args);
        
        // Step 2: Load XML Configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Step 3: Fetch Bean from Context
        UserConfig config = (UserConfig) context.getBean("userConfigBean");
    }
}
```

**What happens here:**
1. `@SpringBootApplication` annotation enables auto-configuration
2. `SpringApplication.run()` starts the Spring Boot application
3. `ClassPathXmlApplicationContext` loads XML configuration from resources
4. `getBean()` retrieves the configured bean from Spring container

### 2. **Configuration Bean (`UserConfig.java`)**

```java
public class UserConfig {
    private String name;
    private String className;
    
    // Getters and Setters for Property Injection
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
}
```

**What happens here:**
- Simple POJO (Plain Old Java Object)
- Properties will be injected via XML configuration
- Follows JavaBean convention with getter/setter methods

### 3. **Service with Constructor DI (`UserService.java`)**

```java
public class UserService {
    private final UserConfig userConfig;
    
    // Constructor Dependency Injection
    public UserService(UserConfig userConfig) {
        this.userConfig = userConfig;
    }
    
    public UserConfig getUserConfig() {
        return userConfig;
    }
}
```

**What happens here:**
- Constructor accepts `UserConfig` as dependency
- Spring will automatically inject the `userConfigBean` when creating `UserService`
- `final` keyword ensures immutability

### 4. **Factory Method Bean (`OrderService.java`)**

```java
public class OrderService {
    public static OrderService createInstance(UserService userService, UserConfig userConfig) {
        // TODO: Implement factory logic
        return new OrderService(); // Currently returns null - needs implementation
    }
}
```

**What happens here:**
- Static factory method for creating `OrderService` instances
- Accepts dependencies as parameters
- **Current Issue:** Returns `null` - needs proper implementation

### 5. **XML Configuration (`applicationContext.xml`)**

```xml
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       http://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- Step 1: Define UserConfig Bean with Property Injection -->
    <bean id="userConfigBean" class="springboot.project.bean.UserConfig">
        <property name="name" value="Test User"/>
        <property name="className" value="Test Class"/>
    </bean>
    
    <!-- Step 2: Define UserService Bean with Constructor Injection -->
    <bean id="userService" class="springboot.project.service.UserService">
       <constructor-arg ref="userConfigBean"/>
    </bean>
    
    <!-- Step 3: Define OrderService Bean using Factory Method -->
    <bean id="orderService" class="springboot.project.service.OrderService" 
          factory-method="createInstance">
        <constructor-arg ref="userService"/>
        <constructor-arg ref="userConfigBean"/>
    </bean>
</beans>
```

**What happens here:**
1. **Property Injection**: `userConfigBean` gets `name` and `className` values
2. **Constructor Injection**: `userService` gets `userConfigBean` injected via constructor
3. **Factory Method**: `orderService` created using static factory method

## 🚀 How to Run

### Option 1: Using IDE
1. Open project in your IDE
2. Navigate to `App.java`
3. Right-click and select "Run App.main()"

### Option 2: Using Maven
```bash
# Navigate to project directory
cd your-project-directory

# Clean and compile
mvn clean compile

# Run the application
mvn spring-boot:run
```

### Option 3: Using Command Line
```bash
# Compile
javac -cp "path/to/spring-jars/*" src/main/java/springboot/project/*.java

# Run
java -cp "path/to/spring-jars/*:src/main/java" springboot.project.App
```

## 🐛 Debugging Guide

### 1. **Setting Breakpoints**

**In IntelliJ IDEA:**
- Click on line number to set breakpoint
- Right-click → "Debug App.main()"

**Key places to set breakpoints:**
```java
// App.java - Line 8
SpringApplication.run(App.class, args);

// App.java - Line 11
ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

// App.java - Line 14
UserConfig config = (UserConfig) context.getBean("userConfigBean");

// UserService.java - Line 7 (Constructor)
public UserService(UserConfig userConfig) {
```

### 2. **Debug Step-by-Step**

**Step 1: Start Debug Mode**
- Set breakpoint on `SpringApplication.run()`
- Start debug mode
- Press F8 to step over

**Step 2: Check Context Loading**
- Breakpoint on `ClassPathXmlApplicationContext`
- Check if XML file is found
- Verify beans are being created

**Step 3: Verify Bean Retrieval**
- Breakpoint on `getBean()`
- Check if bean exists in context
- Verify property values

### 3. **Common Debug Scenarios**

**Scenario 1: Bean Not Found**
```java
// Add this for debugging
System.out.println("Available beans: " + Arrays.toString(context.getBeanDefinitionNames()));
```

**Scenario 2: Property Not Injected**
```java
// In UserConfig constructor or setter
System.out.println("Setting name: " + name);
```

**Scenario 3: Constructor Injection Issue**
```java
// In UserService constructor
System.out.println("UserService created with: " + userConfig.getName());
```

## 📚 Key Concepts

### 1. **Dependency Injection (DI)**
Spring automatically provides dependencies to objects instead of objects creating them manually.

### 2. **Bean Lifecycle**
1. Bean Definition Reading
2. Bean Instantiation
3. Property Population
4. Bean Ready for Use

### 3. **Types of Injection**
- **Constructor Injection**: Dependencies provided via constructor
- **Property Injection**: Dependencies set via setter methods
- **Factory Method**: Custom creation logic

### 4. **ApplicationContext**
Spring's central interface for providing configuration information to an application.

## ⚠️ Common Issues & Solutions

### Issue 1: `FileNotFoundException` for XML
**Error:** `applicationContext.xml` not found
**Solution:** 
- Ensure XML file is in `src/main/resources/`
- Check file name spelling
- Verify classpath configuration

### Issue 2: `NoSuchBeanDefinitionException`
**Error:** Bean not found in context
**Solution:**
- Check bean ID in XML matches `getBean()` parameter
- Verify XML syntax is correct
- Ensure class path is correct in XML

### Issue 3: `NullPointerException` in OrderService
**Error:** `createInstance()` returns null
**Solution:**
```java
public static OrderService createInstance(UserService userService, UserConfig userConfig) {
    OrderService service = new OrderService();
    // Add initialization logic here
    return service;
}
```

### Issue 4: Constructor Injection Fails
**Error:** No matching constructor found
**Solution:**
- Verify constructor parameter types match XML configuration
- Check if constructor is public
- Ensure referenced beans exist

## 🎯 Learning Path

1. **Start Here**: Run the application and observe console output
2. **Add Logging**: Insert `System.out.println()` statements to trace execution
3. **Debug**: Use breakpoints to understand bean creation process
4. **Modify**: Change XML values and observe effects
5. **Extend**: Add more beans and dependencies

## 📖 Next Steps

1. **Fix OrderService**: Implement proper factory method
2. **Add Logging**: Integrate Spring Boot logging
3. **Add Tests**: Create unit tests for services
4. **Annotation Config**: Convert XML to Java configuration
5. **Add Database**: Integrate with JPA/Hibernate

## 🤝 Contributing

Feel free to fork this project and submit pull requests for improvements!

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

**Happy Coding! 🚀**

For questions or issues, please open a GitHub issue or contact the maintainer.
