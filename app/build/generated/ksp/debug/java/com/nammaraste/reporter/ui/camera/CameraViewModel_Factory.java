package com.nammaraste.reporter.ui.camera;

import android.content.Context;
import com.nammaraste.reporter.data.local.PreferencesManager;
import com.nammaraste.reporter.domain.usecase.CreateReportUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class CameraViewModel_Factory implements Factory<CameraViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<CreateReportUseCase> createReportUseCaseProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public CameraViewModel_Factory(Provider<Context> contextProvider,
      Provider<CreateReportUseCase> createReportUseCaseProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.contextProvider = contextProvider;
    this.createReportUseCaseProvider = createReportUseCaseProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public CameraViewModel get() {
    return newInstance(contextProvider.get(), createReportUseCaseProvider.get(), preferencesManagerProvider.get());
  }

  public static CameraViewModel_Factory create(Provider<Context> contextProvider,
      Provider<CreateReportUseCase> createReportUseCaseProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new CameraViewModel_Factory(contextProvider, createReportUseCaseProvider, preferencesManagerProvider);
  }

  public static CameraViewModel newInstance(Context context,
      CreateReportUseCase createReportUseCase, PreferencesManager preferencesManager) {
    return new CameraViewModel(context, createReportUseCase, preferencesManager);
  }
}
