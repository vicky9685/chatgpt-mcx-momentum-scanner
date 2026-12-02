CREATE TABLE signal_events (
 id BIGSERIAL PRIMARY KEY, dedupe_key VARCHAR(128) NOT NULL UNIQUE, symbol VARCHAR(80) NOT NULL,
 direction VARCHAR(20) NOT NULL CHECK(direction IN ('BUY','SELL')), state VARCHAR(24) NOT NULL CHECK(state IN ('PRE_MOMENTUM','CONFIRMED','EXIT')),
 confidence INTEGER NOT NULL CHECK(confidence BETWEEN 0 AND 100), price NUMERIC(20,8) NOT NULL CHECK(price>=0), atr NUMERIC(20,8),
 reason VARCHAR(2000), candle_pattern VARCHAR(100), received_at TIMESTAMPTZ NOT NULL);
CREATE INDEX idx_signal_events_received_at ON signal_events(received_at DESC);
CREATE INDEX idx_signal_events_symbol_state ON signal_events(symbol,state,received_at DESC);