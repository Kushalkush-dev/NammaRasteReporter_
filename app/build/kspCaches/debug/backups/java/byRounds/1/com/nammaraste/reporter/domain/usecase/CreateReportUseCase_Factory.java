package com.nammaraste.reporter.domain.usecase;

import com.nammaraste.reporter.domain.repository.ReportRepository;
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
public final class CreateReportUseCase_Factory implements Factory<CreateReportUseCase> {
  private final Provider<ReportRepository> repositoryProvider;

  public CreateReportUseCase_Factory(Provider<ReportRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CreateReportUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static CreateReportUseCase_Factory create(Provider<ReportRepository> repositoryProvider) {
    return new CreateReportUseCase_Factory(repositoryProvider);
  }

  public static CreateReportUseCase newInstance(ReportRepository repository) {
    return new CreateReportUseCase(repository);
  }
}
