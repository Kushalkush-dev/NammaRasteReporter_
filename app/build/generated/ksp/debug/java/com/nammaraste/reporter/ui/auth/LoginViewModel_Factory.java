package com.nammaraste.reporter.ui.auth;

import com.nammaraste.reporter.data.local.PreferencesManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class LoginViewModel_Factory implements Factory<LoginViewModel> {
  private final Provider<PreferencesManager> preferencesManagerProvider;

  public LoginViewModel_Factory(Provider<PreferencesManager> preferencesManagerProvider) {
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public LoginViewModel get() {
    return newInstance(preferencesManagerProvider.get());
  }

  public static LoginViewModel_Factory create(
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new LoginViewModel_Factory(preferencesManagerProvider);
  }

  public static LoginViewModel newInstance(PreferencesManager preferencesManager) {
    return new LoginViewModel(preferencesManager);
  }
}
