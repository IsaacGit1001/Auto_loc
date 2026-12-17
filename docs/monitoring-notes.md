
# AutoLoc Monitoring Documentation

## 1. Introduction

This document describes the monitoring system implemented for the AutoLoc Spring Boot application using Prometheus and Grafana.

## 2. Monitoring Architecture

The monitoring system consists of:

- **Spring Boot Actuator:** Exposes application health and monitoring endpoints.
- **Micrometer Prometheus Registry:** Collects application metrics.
- **Prometheus:** Scrapes and stores metrics.
- **Grafana:** Displays metrics through a monitoring dashboard.

## 3. Exposed Endpoints

The following endpoints are enabled:

- `/actuator/health` – Checks application health.
- `/actuator/prometheus` – Exposes metrics for Prometheus.

The application health endpoint returned an UP status, confirming that the application and database were operational during testing.

## 4. Grafana Dashboard

The AutoLoc Monitoring Dashboard contains five panels:

1. JVM Memory – Monitors Java memory usage.
2. CPU Usage – Displays application CPU usage.
3. HTTP Request Rate – Tracks incoming HTTP requests.
4. 95th Percentile Response Time (p95) – Intended to monitor response time performance.
5. Live Threads – Displays the number of active JVM threads.

The Live Threads panel successfully displayed 26 threads during testing.

Note: The p95 panel did not return data during testing and requires further investigation.

## 5. Conclusion

Prometheus and Grafana were successfully integrated with the AutoLoc application. The monitoring dashboard provides visibility into application performance, resource usage, HTTP activity, and JVM activity.
