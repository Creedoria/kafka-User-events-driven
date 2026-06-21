kafka commands:

Run: bin/kafka-server-start.sh config/server.properties

check topic: kafka-topics.sh --describe --topic your-topic --bootstrap-server localhost:9092

path: cd /mnt/c/java-related-stuff/kafka_2.13-4.3.0

kafka flow:

Spring Boot App (HTTP Request)
         ↓
   KafkaController (/kafka/send)
         ↓
   KafkaProducerConfig.sendMessage()
         ↓
   KafkaTemplate.send("practise-topic", message)
         ↓
   Kafka Broker (::1:9092)
         ↓
   practise-topic (1 partition: practise-topic-0)
         ↓
   KafkaConsumerConfig (@KafkaListener)
         ↓
   System.out.println("Received message: " + message)
   
   
   ToDO:
   
   The next valuable concepts are:

Producer keys and partitioning
Consumer groups with multiple consumers
Manual offset commits
Retry handling
Dead Letter Topics (DLT)
Running the same setup on
