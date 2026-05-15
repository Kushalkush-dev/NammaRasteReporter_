package com.nammaraste.reporter.ui.reports;

import com.nammaraste.reporter.data.local.PreferencesManager;
import com.nammaraste.reporter.domain.usecase.GetReportsUseCase;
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
public final class MyReportsViewModel_Factory implements Factory<MyReportsViewModel> {
  private final Provider<GetReportsUseCase> getReportsUseCaseProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public MyReportsViewModel_Factory(Provider<GetReportsUseCase> getReportsUseCaseProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.getReportsUseCaseProvider = getReportsUseCaseProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public MyReportsViewModel get() {
    return newInstance(getReportsUseCaseProvider.get(), preferencesManagerProvider.get());
  }

  public static MyReportsViewModel_Factory create(
      Provider<GetReportsUseCase> getReportsUseCaseProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new MyReportsViewModel_Factory(getReportsUseCaseProvider, preferencesManagerProvider);
  }

  public static MyReportsViewModel newInstance(GetReportsUseCase getReportsUseCase,
      PreferencesManager preferencesManager) {
    return new MyReportsViewModel(getReportsUseCase, preferencesManager);
  }
}
