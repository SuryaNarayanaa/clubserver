@echo off
REM Run MongoDB Connection Test
echo Running MongoDB Connection Test...
echo.
echo IMPORTANT: Make sure you've replaced ^<db_password^> in MongoClientConnectionExample.java
echo            with your actual MongoDB password before running this.
echo.
pause

.\mvnw.cmd compile exec:java "-Dexec.mainClass=in.ac.psgtech.theeye.clubserver.MongoClientConnectionExample"
