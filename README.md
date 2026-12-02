# MCX Momentum Alert Monitor — Java 21 / Spring Boot

TradingView webhook receiver with PostgreSQL persistence (Flyway), duplicate-alert idempotency, Telegram and WhatsApp Cloud API notifications, health endpoint, Docker and Render Blueprint.

## Scope
Seven MCX symbols: SILVERMIC, NATURALGAS, CRUDEOIL, GOLD, COPPER, ZINC and ALUMINIUM. Apply the TradingView Pine Script separately to each 10-minute chart. It uses the last fully closed 3-minute candle for pattern confirmation. Configure exact option tickers manually for each active expiry/strike.

Signal states: PRE_MOMENTUM, CONFIRMED and EXIT. Alert-only and paper-trading only; no broker order execution. CE/PE premium-volume observations are possible writer proxies only and do not prove who wrote options. Open interest may be unavailable or delayed.

## Render deployment
1. Push this repository to GitHub and open **New → Blueprint** in Render.
2. Select this repository and apply `render.yaml`. Render provisions a web service and PostgreSQL database.
3. Copy the generated `WEBHOOK_SECRET` from Render. Keep it private.
4. Optionally configure Telegram and WhatsApp environment variables. WhatsApp needs a Meta Cloud API app, phone-number ID, access token and permitted recipient.
5. Verify `https://YOUR-SERVICE.onrender.com/api/health` returns `status=UP`.
6. In TradingView, set the Pine input `webhookSecret` to the same Render secret. Add the script to a 10-minute chart; create an alert using **Any alert() function call** and webhook URL `https://YOUR-SERVICE.onrender.com/api/webhooks/tradingview`. The JSON body carries the secret, which the receiver compares in constant time.

## Local run
Requires JDK 21, Maven 3.9+ and PostgreSQL 15+.
```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/mcx
export DB_USERNAME=mcx DB_PASSWORD=mcx WEBHOOK_SECRET='replace-with-long-random-secret'
mvn test
mvn spring-boot:run
```
Health: `GET /api/health` and `/actuator/health`.

## Validation before live alert use
Run Maven tests and build. Compile Pine in TradingView, replay historical MCX sessions with realistic fees/spread/slippage, verify webhook receipt, DB migrations, Telegram/WhatsApp delivery, and run at least two weeks of paper-forward testing. No profitability is implied.
