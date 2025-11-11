# GirlHook Android Application - Code Structure

This document describes the refactored code structure for better maintainability and extensibility.

## Package Structure

```
com.lynnette.girlhook/
├── MainActivity.java          - Main activity orchestrating the demo
├── constants/
│   └── UIConstants.java       - Application-wide constants
├── factory/
│   └── TestDataFactory.java   - Factory for creating test data objects
├── hook/
│   └── HookTestHandler.java   - Handler for hook testing logic
├── model/
│   ├── InnerStruct.java       - Nested structure model
│   └── TestStruct.java        - Main test structure model
└── ui/
    └── DriftAnimationController.java - UI animation controller
```

## Design Principles

### Separation of Concerns
- **MainActivity**: Coordinates UI and delegates business logic
- **Models**: Pure data structures without business logic
- **Factory**: Centralized test data creation
- **Handler**: Encapsulates hook testing logic
- **Controller**: Manages UI animations independently

### Single Responsibility
Each class has a single, well-defined purpose:
- `UIConstants`: Holds configuration constants
- `TestDataFactory`: Creates test data objects
- `HookTestHandler`: Processes hook callbacks and logging
- `DriftAnimationController`: Manages drift animation
- `InnerStruct` / `TestStruct`: Represent data structures

### Dependency Management
- MainActivity depends on all other components
- Other components have minimal dependencies
- Easy to test components in isolation

## Key Improvements

### Before Refactoring
- 264 lines in a single MainActivity class
- Mixed UI, business logic, and data models
- Static variables causing potential memory leaks
- Magic numbers scattered throughout code
- Poor testability

### After Refactoring
- 7 focused classes with clear responsibilities
- ~100 lines per class on average
- No static fields (except for constants)
- Centralized configuration
- Full unit test coverage for models and factories

## Usage

### Creating Test Data
```java
// Use factory methods instead of constructors
TestStruct struct = TestDataFactory.createTestStruct(UIConstants.TEST_CHAR_A);
double[] array = TestDataFactory.createDoubleArray();
```

### Hook Testing
```java
// Delegate to handler for clean separation
HookTestHandler handler = new HookTestHandler();
TestStruct result = handler.loopFunction(params...);
int callCount = handler.getInstanceCallCount();
```

### UI Animation
```java
// Initialize and start animation controller
DriftAnimationController controller = 
    new DriftAnimationController(floatWrapper, updateCallback);
controller.start();
```

## Testing

Unit tests are located in `app/src/test/java/com/lynnette/girlhook/`:
- `model/InnerStructTest.java` - Tests for InnerStruct
- `model/TestStructTest.java` - Tests for TestStruct  
- `factory/TestDataFactoryTest.java` - Tests for TestDataFactory

Run tests with:
```bash
./gradlew test
```

## Extending the Code

### Adding New Test Data
1. Add constants to `UIConstants.java`
2. Add factory method to `TestDataFactory.java`
3. Add corresponding unit tests

### Adding New Hook Handlers
1. Create new handler class in `hook/` package
2. Implement hook logic methods
3. Call from MainActivity

### Adding New UI Components
1. Create controller class in `ui/` package
2. Initialize in MainActivity
3. Manage lifecycle (start/stop)

## Migration Notes

The refactoring maintains full backward compatibility with the GirlHook framework:
- Method signatures for `loopFunction` and `loopFunction_static` are preserved
- All hook callback points remain unchanged
- Native library loading continues to work as before
