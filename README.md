# 🚀 Java Stream API – 40+ Logical Problems with Solutions

This repository contains **40+ practical coding problems solved using Java Stream API**, 
useful for:
- Interview Preparation
- Real-time coding scenarios
- Learning functional-style programming in Java

## 📂 Topics Covered
✅ Filtering, Mapping, Grouping  
✅ Partitioning (Even/Odd, Custom Conditions)  
✅ Sorting & Finding Min/Max  
✅ Counting, Summarizing, Statistics  
✅ Real-time use cases (Employees, Strings, Numbers)  

Each file contains:
- Problem Statement  
- Step-by-step Explanation  
- Working Java Code  

## 📌 Example
```java
List<Integer> numbers = Arrays.asList(10, 50, 30, 20, 40);
Integer secondHighest = numbers.stream()
       .distinct()
       .sorted(Comparator.reverseOrder())
       .skip(1)
       .findFirst()
       .orElse(null);

System.out.println("Second Highest: " + secondHighest);


🔖 Author

👤 Ramesh Paswan
💻 Backend Developer | Java | Spring Boot | Microservices
