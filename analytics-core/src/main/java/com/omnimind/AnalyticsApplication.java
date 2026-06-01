package com.omnimind;

import com.omnimind.api.MetricsResource;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

public class AnalyticsApplication extends Application<AnalyticsConfiguration> {

    public static void main(final String[] args) throws Exception {
        new AnalyticsApplication().run(args);
    }

    @Override
    public String getName() {
        return "Analytics";
    }

    @Override
    public void initialize(final Bootstrap<AnalyticsConfiguration> bootstrap) {
    }

    @Override
    public void run(final AnalyticsConfiguration configuration,
                    final Environment environment) {
        final MetricsResource metricsResource = new MetricsResource();
        environment.jersey().register(metricsResource);
    }

}
