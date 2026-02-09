#!/bin/bash

# OrbPlugin Build Script
# This script helps compile the plugin easily

echo "====================================="
echo "    OrbPlugin Build Script"
echo "====================================="
echo ""

# Check if Maven is installed
if command -v mvn &> /dev/null; then
    echo "✓ Maven found"
    echo "Building with Maven..."
    echo ""
    
    mvn clean package
    
    if [ $? -eq 0 ]; then
        echo ""
        echo "====================================="
        echo "✓ Build successful!"
        echo "====================================="
        echo ""
        echo "Your plugin JAR is located at:"
        echo "  target/OrbPlugin-1.0.jar"
        echo ""
        echo "To install:"
        echo "  1. Copy target/OrbPlugin-1.0.jar to your server's plugins folder"
        echo "  2. Restart your Minecraft server"
        echo ""
    else
        echo ""
        echo "✗ Build failed! Check the errors above."
        exit 1
    fi
else
    echo "✗ Maven not found!"
    echo ""
    echo "Please install Maven to build this plugin:"
    echo "  Ubuntu/Debian: sudo apt install maven"
    echo "  MacOS: brew install maven"
    echo "  Windows: Download from https://maven.apache.org/"
    echo ""
    echo "Alternatively, see DEVELOPMENT.md for manual compilation instructions."
    exit 1
fi
