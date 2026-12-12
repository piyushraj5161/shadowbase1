# ShadowBase Database

## Database
PostgreSQL

## Migration Tool
Flyway

## Table: customers

- id: BIGSERIAL PRIMARY KEY
- full_name: VARCHAR(100) NOT NULL
- created_at: TIMESTAMP
- email: VARCHAR(150)

## Purpose
This table stores customer information for the ShadowBase project.
