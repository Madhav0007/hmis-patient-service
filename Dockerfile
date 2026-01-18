# Use a base image with Java
FROM openjdk:17-jdk-alpine

RUN apk update && apk upgrade && apk add --no-cache ttf-dejavu && apk add --no-cache msttcorefonts-installer && update-ms-fonts && fc-cache -f
RUN apk add --no-cache tzdata
ENV TZ=Asia/Kolkata
# Copy the fonts from your repo into the container
COPY fonts /usr/share/fonts/

RUN apk add --no-cache fontconfig
RUN ln -s /usr/lib/libfontconfig.so.1 /usr/lib/libfontconfig.so && \
    ln -s /lib/libuuid.so.1 /usr/lib/libuuid.so.1 && \
    ln -s /lib/libc.musl-x86_64.so.1 /usr/lib/libc.musl-x86_64.so.1
ENV LD_LIBRARY_PATH /usr/lib

# Set the working directory
WORKDIR /app

# Copy the JAR file from the build stage
COPY ./target/*.jar ./app.jar

# Command to run the JAR file
CMD ["java", "-jar", "app.jar"]
# ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=qa","-Djava.awt.headless=true", "app.jar"]
