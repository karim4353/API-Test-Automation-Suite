
#!/usr/bin/env python3
import json, random, uuid
def generate_user():
    return {
        'name': 'User ' + str(uuid.uuid4())[:8],
        'email': f'user{random.randint(1000,9999)}@example.com'
    }

if __name__ == '__main__':
    users = [generate_user() for _ in range(5)]
    print(json.dumps(users, indent=2))
