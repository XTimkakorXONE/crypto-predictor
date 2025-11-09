package com.backend.util.di;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.reflections.Reflections;


public class CustomDiContainer {
    private final Map<Class<?>, Object> instances = new HashMap<>();
    private final Reflections reflections;

    public CustomDiContainer(String basePackage) {
        try {
            this.reflections = new Reflections(basePackage);
            Set<Class<?>> components = reflections.getTypesAnnotatedWith(Component.class);

            if (components.isEmpty()) {
                throw new RuntimeException("No @Component classes found in package: " + basePackage);
            }

            for (Class<?> clazz : components) {
                createInstance(clazz);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize DI Container for package: " + basePackage, e);
        }
    }

    private Object createInstance(Class<?> clazz) {
        if (instances.containsKey(clazz)) return instances.get(clazz);

        try {
            Constructor<?> constructor = findInjectConstructor(clazz);
            if (constructor == null) {
                try {
                    constructor = clazz.getDeclaredConstructor();
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException("No suitable constructor found for " + clazz.getName() + 
                        ". Either add @Inject to a constructor or provide a default constructor.", e);
                }
            }

            Object[] params = Arrays.stream(constructor.getParameterTypes())
                    .map(this::getOrCreateInstance)
                    .toArray();
            constructor.setAccessible(true);
            Object instance = constructor.newInstance(params);
            instances.put(clazz, instance);
            return instance;

        } catch (Exception e) {
            throw new RuntimeException("Failed to create instance of " + clazz.getName() + 
                ". Check if all dependencies are marked with @Component.", e);
        }
    }

    private Object getOrCreateInstance(Class<?> clazz) {
        if (instances.containsKey(clazz)) {
            return instances.get(clazz);
        }
        
        if (clazz.isInterface()) {
            Object impl = findImplementation(clazz);
            if (impl != null) {
                return impl;
            }
            throw new RuntimeException("No @Component implementation found for interface: " + clazz.getName());
        }
        
        if (clazz.isAnnotationPresent(Component.class)) {
            return createInstance(clazz);
        }
        
        throw new RuntimeException("Cannot create instance of " + clazz.getName() + 
            ". It must be marked with @Component or be an interface with a @Component implementation.");
    }
    
    private Object findImplementation(Class<?> interfaceClass) {
        for (Map.Entry<Class<?>, Object> entry : instances.entrySet()) {
            if (interfaceClass.isAssignableFrom(entry.getKey())) {
                return entry.getValue();
            }
        }
        
        try {
            Set<Class<?>> components = reflections.getTypesAnnotatedWith(Component.class);
            
            for (Class<?> componentClass : components) {
                if (interfaceClass.isAssignableFrom(componentClass) && !componentClass.isInterface()) {
                    return createInstance(componentClass);
                }
            }
        } catch (Exception e) {
        }
        
        return null;
    }

    private Constructor<?> findInjectConstructor(Class<?> clazz) {
        for (Constructor<?> c : clazz.getDeclaredConstructors()) {
            if (c.isAnnotationPresent(Inject.class)) return c;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    public <T> T getInstance(Class<T> clazz) {
        return (T) instances.get(clazz);
    }
}
