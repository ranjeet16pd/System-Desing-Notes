URL Shortner

### **Functional Requirements(What the user should be able to do)**

1. Shroten the Long URL

2. Redirect to orignal URL

3. Custom Alias (optional but common) : User can choose a custom short URL

4. Link Expiration (Optional) : Short URL may expires after (fixed duration , one time use , Manual Deletion)

### **Non-Functional Requirements**

1. Low Latency Redirects

i. Redirect should be fast

ii. Target Latency : 200ms or lower

iii . Reads are much more frequent than writes

2. Scalibiity

i. Support 100M DAU (Daily active Users)

ii . Store and serve ~1 billions URLs

iii. Handle very high Read Traffic

3. Uniqueness Guarantee : Each short url must unique map to one long URL

4. High Availability : Eventual Consistensy is acceptable
