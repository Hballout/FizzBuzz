#!/bin/zsh

echo "Running automation tests..."
mvn clean test

TEST_RESULT=$?

echo "Opening Allure report..."
allure serve allure-results

exit $TEST_RESULT