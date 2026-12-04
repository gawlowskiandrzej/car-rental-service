#!/bin/bash
set -e
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" <<-EOSQL
  CREATE USER gateway   WITH PASSWORD '${GATEWAY_DB_PASSWORD}';
  CREATE USER rental    WITH PASSWORD '${RENTAL_DB_PASSWORD}';
  CREATE USER insurance WITH PASSWORD '${INSURANCE_DB_PASSWORD}';

  CREATE DATABASE gateway   OWNER gateway;
  CREATE DATABASE rental    OWNER rental;
  CREATE DATABASE insurance OWNER insurance;
EOSQL

# rozszerzenie potrzebne do exclusion constraint na rezerwacjach
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname rental \
  -c "CREATE EXTENSION IF NOT EXISTS btree_gist;"