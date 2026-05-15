package com.nammaraste.reporter.ui.reports;

import com.nammaraste.reporter.domain.usecase.GetReportByTicketIdUseCase;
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
public final class StatusTrackerViewModel_Factory implements Factory<StatusTrackerViewModel> {
  private final Provider<GetReportByTicketIdUseCase> getReportByTicketIdUseCaseProvider;

  public StatusTrackerViewModel_Factory(
      Provider<GetReportByTicketIdUseCase> getReportByTicketIdUseCaseProvider) {
    this.getReportByTicketIdUseCaseProvider = getReportByTicketIdUseCaseProvider;
  }

  @Override
  public StatusTrackerViewModel get() {
    return newInstance(getReportByTicketIdUseCaseProvider.get());
  }

  public static StatusTrackerViewModel_Factory create(
      Provider<GetReportByTicketIdUseCase> getReportByTicketIdUseCaseProvider) {
    return new StatusTrackerViewModel_Factory(getReportByTicketIdUseCaseProvider);
  }

  public static StatusTrackerViewModel newInstance(
      GetReportByTicketIdUseCase getReportByTicketIdUseCase) {
    return new StatusTrackerViewModel(getReportByTicketIdUseCase);
  }
}
