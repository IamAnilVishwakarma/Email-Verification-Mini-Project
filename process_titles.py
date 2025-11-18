import json
import re
from collections import defaultdict

# Assuming titles are provided as JSON string
titles_json = input()  # In real use, read from file or stdin
titles = json.loads(titles_json)

# Function to extract question from title
def extract_question(title):
    # Remove prefixes like "Spring Boot Interview Question - "
    title = re.sub(r'^Spring Boot.*?\s*-\s*', '', title, flags=re.IGNORECASE)
    # If it starts with question words, keep as is
    if re.match(r'^(What|How|Why|When|Where|Which|Can|Do|Is|Are|Explain|Describe|Difference)', title, re.IGNORECASE):
        return title.strip()
    # Otherwise, treat as topic
    return title.strip()

# Group by topics
topics = defaultdict(set)
for title in titles:
    question = extract_question(title)
    # Infer topic from keywords
    if 'spring boot' in title.lower():
        if 'security' in title.lower():
            topics['Spring Boot Security'].add(question)
        elif 'microservice' in title.lower() or 'microservices' in title.lower():
            topics['Microservices with Spring Boot'].add(question)
        elif 'jpa' in title.lower() or 'hibernate' in title.lower():
            topics['Spring Data JPA'].add(question)
        elif 'rest' in title.lower() or 'api' in title.lower():
            topics['REST APIs with Spring Boot'].add(question)
        elif 'annotation' in title.lower():
            topics['Spring Boot Annotations'].add(question)
        elif 'dependency' in title.lower() or 'injection' in title.lower():
            topics['Dependency Injection'].add(question)
        elif 'configuration' in title.lower():
            topics['Configuration'].add(question)
        elif 'testing' in title.lower():
            topics['Testing'].add(question)
        elif 'actuator' in title.lower():
            topics['Spring Boot Actuator'].add(question)
        elif 'profile' in title.lower():
            topics['Profiles'].add(question)
        elif 'logging' in title.lower():
            topics['Logging'].add(question)
        elif 'exception' in title.lower():
            topics['Exception Handling'].add(question)
        elif 'validation' in title.lower():
            topics['Validation'].add(question)
        elif 'cache' in title.lower():
            topics['Caching'].add(question)
        elif 'batch' in title.lower():
            topics['Spring Batch'].add(question)
        elif 'cloud' in title.lower():
            topics['Spring Cloud'].add(question)
        else:
            topics['Spring Boot Basics'].add(question)
    else:
        topics['Other'].add(question)

# Output topic-wise list
for topic, questions in sorted(topics.items()):
    print(f"## {topic}")
    for q in sorted(questions):
        print(f"- {q}")
    print()