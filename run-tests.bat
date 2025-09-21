@echo off
REM HRMS Test Execution Script for Windows
REM This script allows you to run individual test suites or all tests

echo HRMS Test Automation Framework
echo ==============================

if "%1"=="login" goto run_login
if "%1"=="dashboard" goto run_dashboard
if "%1"=="pim" goto run_pim
if "%1"=="admin" goto run_admin
if "%1"=="leave" goto run_leave
if "%1"=="time" goto run_time
if "%1"=="employee" goto run_employee
if "%1"=="logout" goto run_logout
if "%1"=="all" goto run_all
if "%1"=="sequential" goto run_sequential
goto show_help

:run_login
echo Running Login Tests...
echo TestNG XML: testng-login.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-login.xml
goto end

:run_dashboard
echo Running Dashboard Tests...
echo TestNG XML: testng-dashboard.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-dashboard.xml
goto end

:run_pim
echo Running PIM Tests...
echo TestNG XML: testng-pim.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-pim.xml
goto end

:run_admin
echo Running Admin Tests...
echo TestNG XML: testng-admin.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-admin.xml
goto end

:run_leave
echo Running Leave Tests...
echo TestNG XML: testng-leave.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-leave.xml
goto end

:run_time
echo Running Time Tests...
echo TestNG XML: testng-time.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-time.xml
goto end

:run_employee
echo Running Employee Tests...
echo TestNG XML: testng-employee.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-employee.xml
goto end

:run_logout
echo Running Logout Tests...
echo TestNG XML: testng-logout.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-logout.xml
goto end

:run_all
echo Running Complete Test Suite...
echo TestNG XML: testng-all.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-all.xml
goto end

:run_sequential
echo Running Sequential Test Suite...
echo TestNG XML: testng-sequential.xml
echo ----------------------------------------
mvn clean test -DsuiteXmlFile=testng-sequential.xml
goto end

:show_help
echo Usage: %0 {login^|dashboard^|pim^|admin^|leave^|time^|employee^|logout^|all^|sequential}
echo.
echo Available test suites:
echo   login       - Run Login Tests only
echo   dashboard   - Run Dashboard Tests only
echo   pim         - Run PIM Tests only
echo   admin       - Run Admin Tests only
echo   leave       - Run Leave Tests only
echo   time        - Run Time Tests only
echo   employee    - Run Employee Tests only
echo   logout      - Run Logout Tests only
echo   all         - Run All Tests (parallel)
echo   sequential  - Run All Tests in sequence (single browser)
echo.
echo Examples:
echo   run-tests.bat login
echo   run-tests.bat sequential
echo   run-tests.bat all
exit /b 1

:end
echo.
echo Test execution completed
echo Reports generated in: target\surefire-reports\
echo ExtentReports generated in: test-output\ExtentReport.html
