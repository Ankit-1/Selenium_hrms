#!/bin/bash

# HRMS Test Execution Script
# This script allows you to run individual test suites or all tests

echo "HRMS Test Automation Framework"
echo "=============================="

# Function to run a specific test suite
run_test_suite() {
    local suite_name=$1
    local xml_file=$2
    
    echo "Running $suite_name..."
    echo "TestNG XML: $xml_file"
    echo "----------------------------------------"
    
    mvn clean test -DsuiteXmlFile=$xml_file
    
    echo "Test execution completed for $suite_name"
    echo "Reports generated in: target/surefire-reports/"
    echo "ExtentReports generated in: test-output/ExtentReport.html"
    echo ""
}

# Function to run all tests
run_all_tests() {
    echo "Running Complete Test Suite..."
    echo "TestNG XML: testng-all.xml"
    echo "----------------------------------------"
    
    mvn clean test -DsuiteXmlFile=testng-all.xml
    
    echo "All tests execution completed"
    echo "Reports generated in: target/surefire-reports/"
    echo "ExtentReports generated in: test-output/ExtentReport.html"
    echo ""
}

# Main menu
case "$1" in
    "login")
        run_test_suite "Login Tests" "testng-login.xml"
        ;;
    "dashboard")
        run_test_suite "Dashboard Tests" "testng-dashboard.xml"
        ;;
    "pim")
        run_test_suite "PIM Tests" "testng-pim.xml"
        ;;
    "admin")
        run_test_suite "Admin Tests" "testng-admin.xml"
        ;;
    "leave")
        run_test_suite "Leave Tests" "testng-leave.xml"
        ;;
    "time")
        run_test_suite "Time Tests" "testng-time.xml"
        ;;
    "employee")
        run_test_suite "Employee Tests" "testng-employee.xml"
        ;;
    "logout")
        run_test_suite "Logout Tests" "testng-logout.xml"
        ;;
    "all")
        run_all_tests
        ;;
    "sequential")
        run_test_suite "Sequential Tests" "testng-sequential.xml"
        ;;
    *)
        echo "Usage: $0 {login|dashboard|pim|admin|leave|time|employee|logout|all|sequential}"
        echo ""
        echo "Available test suites:"
        echo "  login       - Run Login Tests only"
        echo "  dashboard   - Run Dashboard Tests only"
        echo "  pim         - Run PIM Tests only"
        echo "  admin       - Run Admin Tests only"
        echo "  leave       - Run Leave Tests only"
        echo "  time        - Run Time Tests only"
        echo "  employee    - Run Employee Tests only"
        echo "  logout      - Run Logout Tests only"
        echo "  all         - Run All Tests (parallel)"
        echo "  sequential  - Run All Tests in sequence (single browser)"
        echo ""
        echo "Examples:"
        echo "  ./run-tests.sh login"
        echo "  ./run-tests.sh sequential"
        echo "  ./run-tests.sh all"
        exit 1
        ;;
esac
