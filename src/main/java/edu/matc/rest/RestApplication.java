package edu.matc.rest;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

import java.util.HashSet;
import java.util.Set;

/**
 * Configures the REST services for Task Tracker.
 *
 * @author JaQuan Weaver
 */
@ApplicationPath("/services")
public class RestApplication extends Application {

    /**
     * Registers REST service classes.
     *
     * @return the REST service classes
     */
    @Override
    public Set<Class<?>> getClasses() {

        Set<Class<?>> classes = new HashSet<>();

        classes.add(TaskService.class);

        return classes;
    }
}