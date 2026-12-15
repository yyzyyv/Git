package com;

import com.config.CommonConfig;
import com.config.KeyStoresConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ExecutionException;

@Slf4j
@SpringBootApplication
public class App {

    // ==================== 注入配置 ====================
    @Value("${kafka.security-protocol}")
    private String securityProtocol;

    @Value("${kafka.sasl-mechanism}")
    private String saslMechanism;

    @Value("${kafka.enabled-protocols}")
    private String enableProtocols;

    @Value("${kafka.ca-type}")
    private String caType;

    @Value("${kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${kafka.ca-username}")
    private String caUsername;

    @Value("${kafka.ca-password}")
    private String caPassword;

    @Value("${kafka.truststore-file}")
    private String truststoreFile;

    @Value("${kafka.truststore-password}")
    private String truststorePassword;

    //    @Value("${kafka.keystore-location}")
    private String keystoreLocation;

    //    @Value("${kafka.keystore-password}")
    private String keystorePassword;

    @Resource
    private KeyStoresConfig kafkaConfig;

    @Resource
    private CommonConfig commonConfig;

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @PostConstruct
    public void init() {
        // 启动后执行连接测试 - 逐个验证所有 keystore
        Map<String, KeyStoresConfig.KeystoreConfig> keystores = kafkaConfig.getKeystores();
        // 启动后执行连接测试 - 逐个验证所有 keystore
        if (keystores == null || keystores.isEmpty()) {
            log.warn("⚠️ 未配置任何 keystore，请检查 kafka.keystores 配置");
            return;
        }

        log.info("========== 开始逐个验证 Kafka keystore 连通性 ==========");
        log.info("共配置了 {} 个 keystore", keystores.size());

        for (Map.Entry<String, KeyStoresConfig.KeystoreConfig> entry : keystores.entrySet()) {
            log.info("验证证书 >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>  {} ", entry.getKey());

            KeyStoresConfig.KeystoreConfig config = entry.getValue();
            keystoreLocation = config.getFile();
            keystorePassword = config.getPassword();

            // 启动后执行连接测试
            Properties commonConfig = createCommonConfig();
            listTopics(commonConfig);
        }
    }

    /**
     * 连通性验证：查询Topic列表
     * 成功打印Topic代表网络、证书、账号权限全部正常
     */
    private static void listTopics(Properties config) {
        log.info("=== Kafka 连通性测试 - 获取Topic列表 ===");
        try (AdminClient adminClient = AdminClient.create(config)) {
            ListTopicsResult topicsResult = adminClient.listTopics();
            Set<String> topicNames = topicsResult.names().get();

            log.info("✅ 连接成功！一共获取到 {} 个Topic", topicNames.size());
            for (String topic : topicNames) {
                log.info("- {}", topic);
            }
        } catch (InterruptedException | ExecutionException e) {
            log.error("❌ 连接Kafka失败：{}", e.getMessage());
            log.error("获取Topic列表异常", e);
        }
    }

    /**
     * 创建 Kafka Client 连接配置
     */
    private Properties createCommonConfig() {
        String jaasConfig = String.format(
                "org.apache.kafka.common.security.scram.ScramLoginModule required username=\"%s\" password=\"%s\";",
                caUsername, caPassword
        );

        // 从 classpath 读取证书并创建临时文件
        String truststoreActualPath = commonConfig.extractResourceToTempFile(truststoreFile, "kafka-truststore");
        String keystoreActualPath = commonConfig.extractResourceToTempFile(keystoreLocation, "kafka-keystore");

        Properties props = new Properties();
        props.put("bootstrap.servers", bootstrapServers);
        props.put("security.protocol", securityProtocol);
        props.put("sasl.mechanism", saslMechanism);
        props.put("sasl.jaas.config", jaasConfig);

        props.put("ssl.truststore.type", caType);
        props.put("ssl.truststore.location", truststoreActualPath);
        props.put("ssl.truststore.password", truststorePassword);

        props.put("ssl.keystore.type", caType);
        props.put("ssl.keystore.location", keystoreActualPath);
        props.put("ssl.keystore.password", keystorePassword);
        props.put("ssl.key.password", keystorePassword);

        props.put("ssl.enabled.protocols", enableProtocols);
        return props;
    }

}