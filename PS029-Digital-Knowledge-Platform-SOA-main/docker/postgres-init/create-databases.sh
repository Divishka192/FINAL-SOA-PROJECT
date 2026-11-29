#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname postgres <<-EOSQL
    SELECT 'CREATE DATABASE auth_db' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname='auth_db')\gexec
    SELECT 'CREATE DATABASE content_db' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname='content_db')\gexec
    SELECT 'CREATE DATABASE access_db' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname='access_db')\gexec
    SELECT 'CREATE DATABASE usage_db' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname='usage_db')\gexec
EOSQL
