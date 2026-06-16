package org.example.di;

import org.example.service.OrderService;

import dagger.Component;

import javax.inject.Singleton;

/**
 * Dagger component (the DI container).
 *
 * At compile time the Dagger annotation processor generates an implementation
 * called {@code DaggerAppComponent} that knows how to instantiate every class in
 * the dependency graph in the right order, respecting the {@code @Singleton} scope.
 *
 * Main asks this component for the root dependency (OrderService) and Dagger
 * supplies it fully wired.
 */
@Singleton
@Component(modules = {AppModule.class})
public interface AppComponent {

    /** Root provision method: returns the fully-wired OrderService. */
    OrderService orderService();
}
