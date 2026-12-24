declare var Stripe:any;
declare var elements:any;

interface Window {
  __ENV__?: {
    shopApiUrl?: string;
    stripePublishableKey?: string;
  };
}
