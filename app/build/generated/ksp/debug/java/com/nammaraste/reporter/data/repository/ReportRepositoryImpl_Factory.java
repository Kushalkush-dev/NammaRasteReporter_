package com.nammaraste.reporter.data.repository;

import com.nammaraste.reporter.data.local.dao.ReportDao;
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
public final class ReportRepositoryImpl_Factory implements Factory<ReportRepositoryImpl> {
  private final Provider<ReportDao> reportDaoProvider;

  public ReportRepositoryImpl_Factory(Provider<ReportDao> reportDaoProvider) {
    this.reportDaoProvider = reportDaoProvider;
  }

  @Override
  public ReportRepositoryImpl get() {
    return newInstance(reportDaoProvider.get());
  }

  public static ReportRepositoryImpl_Factory create(Provider<ReportDao> reportDaoProvider) {
    return new ReportRepositoryImpl_Factory(reportDaoProvider);
  }

  public static ReportRepositoryImpl newInstance(ReportDao reportDao) {
    return new ReportRepositoryImpl(reportDao);
  }
}
