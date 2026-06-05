package kafka

import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.ConsumerRecord
import java.time.Duration
import java.util.Properties
import java.util.Collections
import java.io.File

class KafkaCloudConsumerKeyword {

    static List<String> consumeMessages(
            String bootstrapServers,
            String topic,
            String groupId,
            String username,
            String password,
            String securityProtocol,
            String saslMechanism,
            String caCertPath,
            int timeoutInSeconds
    ) {
        Properties props = new Properties()

        props.put("bootstrap.servers", bootstrapServers)
        props.put("group.id", groupId)
        props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
        props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
        props.put("auto.offset.reset", "earliest")
        props.put("enable.auto.commit", "true")

        props.put("security.protocol", securityProtocol)
        props.put("sasl.mechanism", saslMechanism)

        props.put(
            "sasl.jaas.config",
            "org.apache.kafka.common.security.scram.ScramLoginModule required username=\"" +
            username +
            "\" password=\"" +
            password +
            "\";"
        )

        File caCertFile = new File(caCertPath)

        assert caCertFile.exists() : "CA certificate file not found: " + caCertPath

        props.put("ssl.truststore.type", "PEM")
        props.put("ssl.truststore.certificates", caCertFile.text)

        KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)
        consumer.subscribe(Collections.singletonList(topic))

        List<String> messages = []

        try {
            ConsumerRecords<String, String> records = consumer.poll(Duration.ofSeconds(timeoutInSeconds))

            for (ConsumerRecord<String, String> record : records) {
                messages.add(record.value())

                println("Kafka message consumed:")
                println("Topic     : " + record.topic())
                println("Partition : " + record.partition())
                println("Offset    : " + record.offset())
                println("Value     : " + record.value())
            }

        } finally {
            consumer.close()
        }

        return messages
    }
}