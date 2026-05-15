package com.nammaraste.reporter.ui.profile;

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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<PreferencesManager> preferencesManagerProvider;

  public ProfileViewModel_Factory(Provider<PreferencesManager> preferencesManagerProvider) {
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(preferencesManagerProvider.get());
  }

  public static ProfileViewModel_Factory create(
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new ProfileViewModel_Factory(preferencesManagerProvider);
  }

  public static ProfileViewModel newInstance(PreferencesManager preferencesManager) {
    return new ProfileViewModel(preferencesManager);
  }
}
