# POSH BY ELLY storefront preview

This repository currently contains a static, browser-only storefront demo. To view it locally, serve this folder over HTTP (for example, `python -m http.server 8000`) and open `http://localhost:8000`. Product photography is loaded from Unsplash and needs an internet connection.

The storefront is also an installable Progressive Web App on supported browsers. Use the browser's **Install app / Add to Home Screen** menu. Installation requires HTTPS in production; localhost is suitable for development. The service worker caches the app shell, while product photography still needs an internet connection.

## Android APK

The [POSH BY ELLY Android demo APK](https://github.com/egyaambele/posh-by-elly/releases/download/android-demo/posh-by-elly.apk) is built by GitHub Actions. It opens the hosted storefront in an Android WebView and needs an internet connection. The APK is debug-signed for sideload testing, not signed for Google Play or production commerce. Android may ask you to allow APK installation from your browser. Updates signed by a different debug key may require uninstalling the previous APK first.

The homepage opening panel features the supplied Elly's Imports logo image, stored in the repository and cached with the offline app shell.

## What works in the preview

- Responsive product browsing, category filters, search and a locally persisted shopping bag.
- Demo account creation and sign-in using a password-derived verifier stored in this browser. This is not a production identity system.
- Delivery-detail forms, local demo orders, order history and a locally reviewed sub-agent application flow.
- Browser-local product, application and order controls under **Owner demo tools**. Changes are visible only in this browser.
- Optional agent prices, local referral attribution, and owner-entered demo commission amounts/statuses.
- Call and WhatsApp links for **054 523 8258**. The contact form opens a prefilled WhatsApp message; the user must review and send it.

The browser demo stores data in local storage, which is accessible to people using the same browser profile. Do not enter real customer information, real passwords or payment details. Demo orders are not transmitted, no inventory is shared, no messages or confirmations are sent, and no payment is taken.

## Required before a real launch

This static site does not provide a backend, shared database, secure administrator login, customer verification, image storage service, order notification, or production-ready agent/commission accounting. Those require a server-side application, persistent database, authenticated role-based authorization, protected image storage, verified referral attribution, payment and commission reconciliation, backups, and operational support processes. The public website must not expose owner controls or browser-stored credentials as a substitute for server-side authorization.

To accept MTN Mobile Money, Telecel Cash, AT Money or cards, the business must open and configure its payment-provider account and implement a server-side hosted-checkout flow, verified payment callbacks/webhooks, and server-side transaction verification. Keep provider secret keys on the server in the hosting provider's secret manager; never put them in HTML, JavaScript, the browser, source control, or a customer form. Do not request or store a Mobile Money PIN. This preview intentionally has no payment credentials, gateway calls, or claim of successful payment.

Before collecting personal information or going live in Ghana, configure HTTPS, access controls, retention and deletion processes, a reviewed privacy notice and terms, and the business's applicable Ghana Data Protection Act and consumer-protection obligations. Publish only product images the business has rights to use, and verify stock, pricing, delivery terms and support coverage.
