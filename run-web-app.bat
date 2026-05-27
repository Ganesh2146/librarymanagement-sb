@echo off
echo ========================================
echo Library Management System - Web App
echo ========================================
echo.
echo Step 1: Building the project...
call mvn clean install -DskipTests
echo.
echo Step 2: Starting Spring Boot application...
echo.
echo ========================================
echo The application will be available at:
echo http://localhost:8080/api/analytics/report
echo.
echo Web Dashboard:
echo http://localhost:8080/analytics-dashboard.html
echo ========================================
echo.
call mvn spring-boot:run
