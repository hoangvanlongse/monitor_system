### cli to start ELK
```sh
docker compose up -d

# log pipeline
docker logs -f logstash

# Verify index
http://localhost:9200/nginx-logs/_search

# Kibana
http://localhost:5601

# Index Pattern
nginx-logs*

# delete volume
docker compose down -v

# delete volume & image
docker compose down -v --rmi all
```

### Config Kibana
```sh
# Management -> Stack Management -> Data Views -> Create data view
Name: nginx-logs
Index pattern: nginx-logs*
Timestamp field: @timestamp
# Discover -> data view
```