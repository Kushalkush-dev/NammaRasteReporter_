package com.nammaraste.reporter.di;

import android.content.Context;
import com.nammaraste.reporter.util.ReportExporter;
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
public final class UtilsModule_ProvideReportExporterFactory implements Factory<ReportExporter> {
  private final Provider<Context> contextProvider;

  public UtilsModule_ProvideReportExporterFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ReportExporter get() {
    return provideReportExporter(contextProvider.get());
  }

  public static UtilsModule_ProvideReportExporterFactory create(Provider<Context> contextProvider) {
    return new UtilsModule_ProvideReportExporterFactory(contextProvider);
  }

  public static ReportExporter provideReportExporter(Context context) {
    return Preconditions.checkNotNullFromProvides(UtilsModule.INSTANCE.provideReportExporter(context));
  }
}
