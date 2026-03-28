========================================
LeetCode 2573 - Find the String with LCP
Beginner Friendly Explanation
=============================

📌 1. CLASS & FUNCTION KYA HAI?

class Solution {
public String findTheString(int[][] lcp)
}

👉 "class Solution"

* Ye ek Java class hai
* LeetCode automatically isi class ko run karta hai

👉 "findTheString"

* Ye ek function (method) hai
* Input: 2D matrix (lcp)
* Output: String

---

📌 2. INPUT KYA HAI?

int[][] lcp

👉 Ye ek matrix hai (n x n)
👉 lcp[i][j] ka matlab:

* substring i se start aur j se start hone wale parts ka
* longest common prefix kitna hai

Example:
lcp[0][2] = 2
👉 matlab index 0 aur 2 se start hone wale string ka first 2 letters same hai

---

📌 3. STEP 1: DIAGONAL CHECK

for (int i = 0; i < n; i++) {
if (lcp[i][i] != n - i) return "";
}

👉 Logic:

* Jab i == j ho (same index)
* to pura suffix same hoga

Example:
String = "abcd"

i = 1 → substring = "bcd" → length = 3

👉 Isliye:
lcp[i][i] = n - i hona chahiye

❌ Agar nahi hai → INVALID → return ""

---

📌 4. RESULT ARRAY BANANA

char[] res = new char[n];
Arrays.fill(res, '#');

👉 res array final string banane ke liye hai
👉 '#' ka matlab → abhi assign nahi hua

Example:
res = ['#', '#', '#', '#']

---

📌 5. CHARACTER START KARNA

char ch = 'a';

👉 hum lexicographically smallest string banana chahte hai
👉 isliye 'a' se start karte hai

---

📌 6. STEP 2: STRING BUILD KARNA

for (int i = 0; i < n; i++) {
if (res[i] == '#') {

👉 agar position i pe abhi tak koi character assign nahi hua

---

📌 7. CHARACTER LIMIT CHECK

if (ch > 'z') return "";

👉 sirf 26 characters allowed hai (a-z)
👉 agar z cross ho gaya → impossible

---

📌 8. SAME CHARACTER ASSIGN KARNA

for (int j = i; j < n; j++) {
if (lcp[i][j] > 0) {
res[j] = ch;
}
}

👉 Logic:

* agar lcp[i][j] > 0 hai
  👉 iska matlab:
  res[i] == res[j]

👉 isliye same character assign karte hai

Example:
lcp[0][2] = 2 → res[0] = res[2]

---

📌 9. NEXT CHARACTER

ch++;

👉 next group ke liye next character

---

📌 10. STEP 3: VALIDATION (MOST IMPORTANT)

int[][] calc = new int[n][n];

👉 hum ek new matrix bana rahe hai
👉 jo humari string se LCP calculate karega

---

📌 11. REVERSE LOOP

for (int i = n - 1; i >= 0; i--) {
for (int j = n - 1; j >= 0; j--) {

👉 reverse me isliye:
👉 kyunki hum future values (i+1, j+1) use kar rahe hai

---

📌 12. MATCH CASE

if (res[i] == res[j]) {
if (i == n - 1 || j == n - 1)
calc[i][j] = 1;
else
calc[i][j] = calc[i + 1][j + 1] + 1;
}

👉 agar characters same hai:
👉 to LCP = next position ka LCP + 1

---

📌 13. NOT MATCH CASE

else {
calc[i][j] = 0;
}

👉 agar characters different hai
👉 to LCP = 0

---

📌 14. VALIDATION CHECK

if (calc[i][j] != lcp[i][j]) return "";

👉 agar humari calculated LCP match nahi karti
👉 to input invalid hai

---

📌 15. FINAL RESULT

return new String(res);

👉 char array ko string me convert karke return

---

🎯 FINAL SUMMARY

1. Pehle check kiya input valid hai ya nahi
2. Fir smallest string banayi
3. Fir us string ko validate kiya

👉 Agar sab correct → string return
👉 warna → empty string ""

---

🔥 INTERVIEW LINE

"First construct the string using greedy approach, then validate using dynamic programming."

---

END
