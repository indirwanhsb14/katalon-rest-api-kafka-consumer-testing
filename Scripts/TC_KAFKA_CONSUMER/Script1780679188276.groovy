import kafka.KafkaCloudConsumerKeyword
import groovy.json.JsonSlurper
import internal.GlobalVariable

String groupId = "katalon-cloud-consumer-group-" + System.currentTimeMillis()

List<String> messages = KafkaCloudConsumerKeyword.consumeMessages(
    GlobalVariable.KAFKA_BOOTSTRAP_SERVERS,
    GlobalVariable.KAFKA_TOPIC,
    groupId,
    GlobalVariable.KAFKA_USERNAME,
    GlobalVariable.KAFKA_PASSWORD,
    GlobalVariable.KAFKA_SECURITY_PROTOCOL,
    GlobalVariable.KAFKA_SASL_MECHANISM,
    GlobalVariable.KAFKA_CA_CERT_PATH,
    30
)

assert messages != null : "Kafka messages should not be null"
assert messages.size() > 0 : "No Kafka messages consumed from topic: " + GlobalVariable.KAFKA_TOPIC

def targetMessage = messages.find { it.contains("POST_CREATED") }

assert targetMessage != null : "Expected Kafka message with eventType POST_CREATED was not found"

def json = new JsonSlurper().parseText(targetMessage)

assert json.eventId == "EVT-001"
assert json.eventType == "POST_CREATED"
assert json.title == "Katalon Kafka Consumer Test"
assert json.source == "Katalon Technical Test"

println("Kafka cloud consumer test successfully validated.")
println("Validated Kafka message: " + targetMessage)