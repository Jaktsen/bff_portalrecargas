@echo off
@rem Run Gradle using JDK 21 directly, bypassing gradlew.bat JAVA_HOME validation
set "JAVA_EXE=C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin\java.exe"
set "CLASSPATH=%~dp0gradle\wrapper\gradle-wrapper.jar"
"%JAVA_EXE%" "-Xmx64m" "-Xms64m" "-Dorg.gradle.appname=gradlew" -classpath "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %*
