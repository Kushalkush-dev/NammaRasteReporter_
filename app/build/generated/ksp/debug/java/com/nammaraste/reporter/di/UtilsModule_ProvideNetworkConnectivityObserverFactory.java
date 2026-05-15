package com.nammaraste.reporter.di;

import android.content.Context;
import com.nammaraste.reporter.util.NetworkConnectivityObserver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class UtilsModule_ProvideNetworkConnectivityObserverFactory implements Factory<NetworkConnectivityObserver> {
  private final Provider<Context> contextProvider;

  public UtilsModule_ProvideNetworkConnectivityObserverFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public NetworkConnectivityObserver get() {
    return provideNetworkConnectivityObserver(contextProvider.get());
  }

  public static UtilsModule_ProvideNetworkConnectivityObserverFactory create(
      Provider<Context> contextProvider) {
    return new UtilsModule_ProvideNetworkConnectivityObserverFactory(contextProvider);
  }

  public static NetworkConnectivityObserver provideNetworkConnectivityObserver(Context context) {
    return Preconditions.checkNotNullFromProvides(UtilsModule.INSTANCE.provideNetworkConnectivityObserver(context));
  }
}
