#!/bin/bash
mkdir -p webapp/WEB-INF/classes
find webapp/WEB-INF/classes -name "*.java" > sources.txt
javac -d webapp/WEB-INF/classes @sources.txt
cd webapp && jar -cvf ../ROOT.war *
