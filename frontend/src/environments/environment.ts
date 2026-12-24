const runtimeEnv = typeof window !== 'undefined' ? window.__ENV__ : undefined;

export const environment = {
  production: false,
  shopApiUrl: runtimeEnv?.shopApiUrl ?? 'http://localhost:8080/api/v1',
  stripePublishableKey: runtimeEnv?.stripePublishableKey ?? ''
};
