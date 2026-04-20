# ==========================================
# 第一阶段：编译打包
# 换成了 eclipse-temurin 版本的 maven
# ==========================================
FROM maven:3.8.6-eclipse-temurin-17 AS builder

WORKDIR /build

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

# ==========================================
# 第二阶段：运行环境
# 换成了 eclipse-temurin 的 jre
# ==========================================
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=builder /build/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]