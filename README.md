# spring-ai-tools
Spring AI with Tools
## Ver la lista de metricas
http://localhost:8080/actuator/metrics
## Ver metrica por ejemplo
http://localhost:8080/actuator/metrics/gen_ai.client.operation
{"name":"gen_ai.client.operation","baseUnit":"seconds","measurements":[{"statistic":"COUNT","value":2.0},{"statistic":"TOTAL_TIME","value":4.5772737},{"statistic":"MAX","value":2.967345}],"availableTags":[{"tag":"gen_ai.operation.name","values":["chat"]},{"tag":"gen_ai.response.model","values":["gpt-4-0613"]},{"tag":"gen_ai.request.model","values":["gpt-4"]},{"tag":"error","values":["none"]},{"tag":"gen_ai.system","values":["openai"]}]}

