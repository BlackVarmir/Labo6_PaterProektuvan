package org.example.di;

import dagger.Module;

/**
 * Dagger module. All bindings here come from @Inject constructors on the classes
 * themselves, so the module body stays empty — Dagger discovers the graph by
 * walking the constructor signatures starting from {@link AppComponent#orderService()}.
 *
 * If you ever need to bind an interface to an implementation, or to provide a
 * type whose constructor you don't control (e.g. a third-party class), you would
 * add an @Provides method here:
 *
 *   @Provides @Singleton
 *   SomeInterface provideSomething(SomeImpl impl) { return impl; }
 */
@Module
public class AppModule {
}
