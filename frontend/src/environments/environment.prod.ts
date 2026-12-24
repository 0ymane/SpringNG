const runtimeEnv = typeof window !== 'undefined' ? window.__ENV__ : undefined;

export const environment = {
  production: true,
  shopApiUrl: runtimeEnv?.shopApiUrl ?? '/api/v1',
  stripePublishableKey: runtimeEnv?.stripePublishableKey ?? ''
};
