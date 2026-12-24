import { environment } from 'src/environments/environment';

export function getSandboxPublishableKey(): string {
  const key = (environment.stripePublishableKey ?? '').trim();
  if (!key) {
    return '';
  }
  if (!key.startsWith('pk_test_')) {
    throw new Error('Stripe live keys are not allowed. Use a sandbox key starting with pk_test_.');
  }
  return key;
}
