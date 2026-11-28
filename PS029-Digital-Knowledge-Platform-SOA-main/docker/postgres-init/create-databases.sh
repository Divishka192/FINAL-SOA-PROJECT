#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" <<-EOSQL
    CREATE DATABASE auth_db;
    CREATE DATABASE content_db;
    CREATE DATABASE access_db;
    CREATE DATABASE usage_db;
EOSQL
