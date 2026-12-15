FROM docker-host.csnd.com/openjdk:11-1.0.1-csnd

ARG VERSION=1.0-SNAPSHOT
ARG VERSION_CODE=1.0-20250724.031751-701


RUN wget --http-user=${NEXUS_USER} --http-password=${NEXUS_PASSWD} -O /auto-patrol-application.jar http://172.16.1.37:8081/repository/maven-snapshots/auto/auto-patrol-application/${VERSION}/auto-patrol-application-${VERSION_CODE}.jar
#ADD http://172.16.1.37:8081/repository/maven-snapshots/auto-patrol/auto-patrol-application/${VERSION}/auto-patrol-application-${VERSION_CODE}.jar /auto-patrol-application.jar
#ENTRYPOINT ["sh", "-c", "java -Duser.timezone=Asia/Shanghai -Dfile.encoding=UTF-8 $JAVA_OPTS -jar /auto-patrol-application.jar --spring.config.location=/data/config/application.yml"]
ENTRYPOINT ["java", "-Xms512m", "-Xmx2g","-Duser.timezone=Asia/Shanghai", "-Dfile.encoding=UTF-8","-jar","/auto-patrol-application.jar", "--spring.config.location=/data/config/application.yaml"]
