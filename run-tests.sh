#!/bin/bash

echo "🚀 Starting Selenium Automation Tests..."
echo "=================================="

# Compile the project
echo "📦 Compiling project..."
mvn clean compile test-compile

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    
    # Run tests
    echo "🧪 Running tests..."
    mvn test
    
    if [ $? -eq 0 ]; then
        echo ""
        echo "✅ Tests completed successfully!"
        echo "📊 Opening test report..."
        
        # Check if test report exists and open it
        if [ -f "test-output/ExtentReport.html" ]; then
            echo "📄 Test report generated: test-output/ExtentReport.html"
            # Uncomment the line below to automatically open the report
            # open test-output/ExtentReport.html
        fi
    else
        echo "❌ Tests failed. Check the output above for details."
    fi
else
    echo "❌ Compilation failed. Please check the code for errors."
fi

echo ""
echo "🏁 Test execution finished."
