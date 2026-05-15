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
public final class GetReportsUseCase_Factory implements Factory<GetReportsUseCase> {
  private final Provider<ReportRepository> repositoryProvider;

  public GetReportsUseCase_Factory(Provider<ReportRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetReportsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetReportsUseCase_Factory create(Provider<ReportRepository> repositoryProvider) {
    return new GetReportsUseCase_Factory(repositoryProvider);
  }

  public static GetReportsUseCase newInstance(ReportRepository repository) {
    return new GetReportsUseCase(repository);
  }
}
