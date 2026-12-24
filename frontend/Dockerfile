FROM node:18-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=build /app/dist/angular-ecommerce/browser /usr/share/nginx/html
COPY default.conf /etc/nginx/conf.d/default.conf
COPY nginx.conf /etc/nginx/nginx.conf

ARG SHOP_API_URL=/api/v1
ARG STRIPE_PUBLISHABLE_KEY=""
RUN case "${STRIPE_PUBLISHABLE_KEY}" in \
      ""|pk_test_*) ;; \
      *) echo "Stripe live keys are not allowed; use a pk_test_ sandbox key" >&2; exit 1 ;; \
    esac
RUN printf 'window.__ENV__ = { shopApiUrl: "%s", stripePublishableKey: "%s" };\n' \
      "${SHOP_API_URL}" "${STRIPE_PUBLISHABLE_KEY}" > /usr/share/nginx/html/assets/env.js

EXPOSE 4000
