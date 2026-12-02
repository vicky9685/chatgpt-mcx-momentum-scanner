# MCX Momentum Alert Monitor — TradingView Edition

A paper-trading alert monitor for seven MCX commodities: SILVERMIC, NATURALGAS, CRUDEOIL, GOLD, COPPER, ZINC and ALUMINIUM.

## Signal states
- PRE-MOMENTUM — setup developing; not an entry confirmation.
- CONFIRMED — trend, closed-candle pattern and relative-volume conditions align.
- EXIT — invalidation or configured stop/trailing condition.

The intended scan cadence is 10 minutes, with the last fully closed 3-minute candle used for pattern confirmation. TradingView delivers alerts to the Spring Boot webhook receiver. Telegram and WhatsApp delivery are configurable.

## Important limitations
Option-volume analysis can only provide a possible CE/PE writer proxy. Volume and premium movement do not identify the writer, and should never be represented as confirmed writing. Configure exact MCX contract symbols, expiries and strike mappings against your TradingView feed. Paper trading only; no broker order execution is implemented.

## Local validation
Run `python -m unittest discover -s validation -p 'test_*.py' -v`.

Static/unit checks do not replace Pine Editor compilation, historical replay, live-feed verification or paper-forward testing.

## Deployment
A Render Blueprint is provided in `render.yaml`. Set webhook secrets and messaging credentials in Render environment variables; do not commit credentials.
