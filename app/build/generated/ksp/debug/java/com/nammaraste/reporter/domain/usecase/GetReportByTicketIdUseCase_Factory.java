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
public final class GetReportByTicketIdUseCase_Factory implements Factory<GetReportByTicketIdUseCase> {
  private final Provider<ReportRepository> repositoryProvider;

  public GetReportByTicketIdUseCase_Factory(Provider<ReportRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetReportByTicketIdUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetReportByTicketIdUseCase_Factory create(
      Provider<ReportRepository> repositoryProvider) {
    return new GetReportByTicketIdUseCase_Factory(repositoryProvider);
  }

  public static GetReportByTicketIdUseCase newInstance(ReportRepository repository) {
    return new GetReportByTicketIdUseCase(repository);
  }
}
