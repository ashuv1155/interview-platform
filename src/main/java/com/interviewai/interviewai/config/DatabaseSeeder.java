package com.interviewai.interviewai.config;

import com.interviewai.interviewai.entity.Question;
import com.interviewai.interviewai.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final QuestionRepository questionRepository;

    public DatabaseSeeder(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (questionRepository.count() == 0) {
            List<Question> questions = new ArrayList<>();
            
            // Java (20 Questions)
            questions.add(new Question(null, "Explain the concept of OOPs. What are the main pillars?", "Java", "EASY", "Core"));
            questions.add(new Question(null, "What is the difference between JDK, JRE, and JVM?", "Java", "EASY", "Core"));
            questions.add(new Question(null, "Explain the difference between equals() and == in Java.", "Java", "EASY", "Core"));
            questions.add(new Question(null, "What is the String Pool and how does String immutability help?", "Java", "EASY", "Core"));
            questions.add(new Question(null, "What are the differences between an Interface and an Abstract Class?", "Java", "MEDIUM", "Core"));
            questions.add(new Question(null, "How does exception propagation work in Java?", "Java", "MEDIUM", "Core"));
            questions.add(new Question(null, "Explain the Java Collection framework hierarchy.", "Java", "MEDIUM", "Collections"));
            questions.add(new Question(null, "What is the difference between ArrayList and LinkedList?", "Java", "EASY", "Collections"));
            questions.add(new Question(null, "What is the difference between HashMap and ConcurrentHashMap?", "Java", "MEDIUM", "Collections"));
            questions.add(new Question(null, "Explain the lifecycle of a Thread in Java.", "Java", "MEDIUM", "Concurrency"));
            questions.add(new Question(null, "What is volatile keyword in Java? How is it different from synchronized?", "Java", "HARD", "Concurrency"));
            questions.add(new Question(null, "What are functional interfaces and lambda expressions in Java 8?", "Java", "MEDIUM", "Java 8+"));
            questions.add(new Question(null, "Explain Stream API intermediate and terminal operations.", "Java", "MEDIUM", "Java 8+"));
            questions.add(new Question(null, "What is the difference between Optional.of() and Optional.ofNullable()?", "Java", "EASY", "Java 8+"));
            questions.add(new Question(null, "How does Java Virtual Machine (JVM) manage memory? Explain heap and stack.", "Java", "HARD", "JVM"));
            questions.add(new Question(null, "What is Garbage Collection in Java? How does it work?", "Java", "HARD", "JVM"));
            questions.add(new Question(null, "Explain the concept of Reflection in Java and its use cases.", "Java", "HARD", "Advanced"));
            questions.add(new Question(null, "What is the difference between fail-fast and fail-safe iterators?", "Java", "MEDIUM", "Collections"));
            questions.add(new Question(null, "Explain Generics in Java. What is Type Erasure?", "Java", "HARD", "Core"));
            questions.add(new Question(null, "What is ClassLoader in Java and how does it load classes?", "Java", "HARD", "JVM"));

            // Spring Boot (20 Questions)
            questions.add(new Question(null, "What is Spring Boot and how does it differ from Spring Framework?", "Spring Boot", "EASY", "Basic"));
            questions.add(new Question(null, "Explain Dependency Injection and Inversion of Control.", "Spring Boot", "EASY", "Core"));
            questions.add(new Question(null, "What are the different types of Dependency Injection in Spring?", "Spring Boot", "EASY", "Core"));
            questions.add(new Question(null, "What is the use of @SpringBootApplication annotation?", "Spring Boot", "EASY", "Basic"));
            questions.add(new Question(null, "Explain Bean lifecycle in Spring framework.", "Spring Boot", "MEDIUM", "Core"));
            questions.add(new Question(null, "What are the different bean scopes in Spring?", "Spring Boot", "MEDIUM", "Core"));
            questions.add(new Question(null, "Explain the difference between @Component, @Service, and @Repository.", "Spring Boot", "EASY", "Core"));
            questions.add(new Question(null, "How does Spring Boot resolve auto-configuration?", "Spring Boot", "HARD", "Advanced"));
            questions.add(new Question(null, "What is the difference between @RestController and @Controller?", "Spring Boot", "EASY", "MVC"));
            questions.add(new Question(null, "How do you handle exceptions globally in Spring Boot?", "Spring Boot", "MEDIUM", "MVC"));
            questions.add(new Question(null, "Explain the role of Spring Boot Actuator.", "Spring Boot", "MEDIUM", "DevOps"));
            questions.add(new Question(null, "What is the purpose of Spring Profiles and how do you configure them?", "Spring Boot", "MEDIUM", "Config"));
            questions.add(new Question(null, "How does Spring Security manage authentication and authorization?", "Spring Boot", "HARD", "Security"));
            questions.add(new Question(null, "Explain the difference between JWT validation using Filter vs Spring Security Context.", "Spring Boot", "HARD", "Security"));
            questions.add(new Question(null, "What is Spring Data JPA? Explain the difference between JPA and Hibernate.", "Spring Boot", "MEDIUM", "JPA"));
            questions.add(new Question(null, "Explain @Transactional annotation. How does it handle rollbacks?", "Spring Boot", "HARD", "JPA"));
            questions.add(new Question(null, "What is N+1 query problem in JPA/Hibernate and how do you solve it?", "Spring Boot", "HARD", "JPA"));
            questions.add(new Question(null, "How does Spring Boot implement rate limiting or API caching?", "Spring Boot", "HARD", "Advanced"));
            questions.add(new Question(null, "Explain @Qualifier annotation and when to use it.", "Spring Boot", "EASY", "Core"));
            questions.add(new Question(null, "What is the purpose of CommandLineRunner interface in Spring Boot?", "Spring Boot", "EASY", "Basic"));

            // React (20 Questions)
            questions.add(new Question(null, "What is React and how does the Virtual DOM work?", "React", "EASY", "Core"));
            questions.add(new Question(null, "Explain the lifecycle methods of React class components.", "React", "MEDIUM", "Core"));
            questions.add(new Question(null, "What are React Hooks? Why were they introduced?", "React", "EASY", "Hooks"));
            questions.add(new Question(null, "Explain useState and useEffect hooks with examples.", "React", "EASY", "Hooks"));
            questions.add(new Question(null, "What are the rules of using React Hooks?", "React", "EASY", "Hooks"));
            questions.add(new Question(null, "Explain the difference between Controlled and Uncontrolled components.", "React", "MEDIUM", "Forms"));
            questions.add(new Question(null, "What is React Context API and when should it be used?", "React", "MEDIUM", "State"));
            questions.add(new Question(null, "What is Redux? How does it differ from Context API?", "React", "MEDIUM", "State"));
            questions.add(new Question(null, "What is Prop Drilling and how do you prevent it?", "React", "EASY", "Core"));
            questions.add(new Question(null, "What is React Router? How do you configure protected routes?", "React", "MEDIUM", "Routing"));
            questions.add(new Question(null, "Explain React.memo and when you should use it.", "React", "MEDIUM", "Performance"));
            questions.add(new Question(null, "What are useMemo and useCallback hooks? How do they differ?", "React", "HARD", "Performance"));
            questions.add(new Question(null, "What is the difference between Server-Side Rendering (SSR) and Client-Side Rendering (CSR) in React?", "React", "HARD", "Architecture"));
            questions.add(new Question(null, "How does React handle reconciliation and the diffing algorithm?", "React", "HARD", "Core"));
            questions.add(new Question(null, "What are Higher-Order Components (HOC) in React?", "React", "MEDIUM", "Advanced"));
            questions.add(new Question(null, "Explain React error boundaries and how to implement them.", "React", "MEDIUM", "Advanced"));
            questions.add(new Question(null, "How do you optimize a React application's rendering performance?", "React", "HARD", "Performance"));
            questions.add(new Question(null, "What is React Fiber and how does it support concurrent rendering?", "React", "HARD", "Advanced"));
            questions.add(new Question(null, "How do you pass data from child component to parent component in React?", "React", "EASY", "Core"));
            questions.add(new Question(null, "What is the purpose of keys in React lists?", "React", "EASY", "Core"));

            // AWS (20 Questions)
            questions.add(new Question(null, "What is cloud computing and what are the main service models (IaaS, PaaS, SaaS)?", "AWS", "EASY", "Basic"));
            questions.add(new Question(null, "What is AWS EC2 and what are the different instance types?", "AWS", "EASY", "Compute"));
            questions.add(new Question(null, "Explain the differences between S3, EBS, and EFS.", "AWS", "MEDIUM", "Storage"));
            questions.add(new Question(null, "What is AWS IAM? Explain Policies, Roles, and Groups.", "AWS", "EASY", "Security"));
            questions.add(new Question(null, "What is a VPC (Virtual Private Cloud)? What are its core components?", "AWS", "MEDIUM", "Networking"));
            questions.add(new Question(null, "Explain the difference between Public Subnet and Private Subnet.", "AWS", "EASY", "Networking"));
            questions.add(new Question(null, "What is a NAT Gateway and why do we use it in a VPC?", "AWS", "MEDIUM", "Networking"));
            questions.add(new Question(null, "What is AWS Lambda? What are the benefits of Serverless architecture?", "AWS", "MEDIUM", "Serverless"));
            questions.add(new Question(null, "Explain AWS RDS and DynamoDB. When would you choose one over the other?", "AWS", "MEDIUM", "Database"));
            questions.add(new Question(null, "What is AWS Route 53 and what are its routing policies?", "AWS", "MEDIUM", "Networking"));
            questions.add(new Question(null, "What is AWS CloudFront and how does it accelerate content delivery?", "AWS", "MEDIUM", "CDN"));
            questions.add(new Question(null, "What is Elastic Load Balancing (ELB) and what are its different types?", "AWS", "MEDIUM", "Compute"));
            questions.add(new Question(null, "What is AWS Auto Scaling and how does it work?", "AWS", "EASY", "Compute"));
            questions.add(new Question(null, "Explain AWS API Gateway and its benefits.", "AWS", "MEDIUM", "Integration"));
            questions.add(new Question(null, "What is Infrastructure as Code (IaC)? Explain AWS CloudFormation.", "AWS", "HARD", "DevOps"));
            questions.add(new Question(null, "What is AWS ECS and EKS? How do they differ?", "AWS", "HARD", "Containers"));
            questions.add(new Question(null, "Explain the AWS Shared Responsibility Model.", "AWS", "EASY", "Security"));
            questions.add(new Question(null, "What are AWS Security Groups and Network ACLs? How do they differ?", "AWS", "MEDIUM", "Security"));
            questions.add(new Question(null, "What is AWS KMS and how does it handle data encryption?", "AWS", "HARD", "Security"));
            questions.add(new Question(null, "How do you monitor resources on AWS? Explain CloudWatch and CloudTrail.", "AWS", "MEDIUM", "DevOps"));

            // DSA (20 Questions)
            questions.add(new Question(null, "What is the difference between an Array and a Linked List?", "DSA", "EASY", "Data Structures"));
            questions.add(new Question(null, "Explain Big O notation and how to calculate time complexity.", "DSA", "EASY", "Analysis"));
            questions.add(new Question(null, "What is a Stack? How is it implemented, and what are its real-world applications?", "DSA", "EASY", "Data Structures"));
            questions.add(new Question(null, "What is a Queue? What is the difference between a Queue and a Double-Ended Queue (Deque)?", "DSA", "EASY", "Data Structures"));
            questions.add(new Question(null, "Explain the binary search algorithm and its time complexity.", "DSA", "EASY", "Algorithms"));
            questions.add(new Question(null, "What is a Hash Table and how does collision resolution work (Chaining vs Open Addressing)?", "DSA", "MEDIUM", "Data Structures"));
            questions.add(new Question(null, "What is a Binary Search Tree (BST)? What are its properties?", "DSA", "EASY", "Trees"));
            questions.add(new Question(null, "Explain Tree Traversals (Inorder, Preorder, Postorder, and Level-order).", "DSA", "MEDIUM", "Trees"));
            questions.add(new Question(null, "What is a Graph? Explain BFS and DFS traversals.", "DSA", "MEDIUM", "Graphs"));
            questions.add(new Question(null, "What is recursion? Explain stack overflow and memory implications of recursion.", "DSA", "EASY", "Algorithms"));
            questions.add(new Question(null, "Explain the concept of Dynamic Programming. How is it different from Memoization?", "DSA", "HARD", "Algorithms"));
            questions.add(new Question(null, "What is a Heap (Min-Heap / Max-Heap) and what is its time complexity for insertion and deletion?", "DSA", "MEDIUM", "Trees"));
            questions.add(new Question(null, "Explain the Merge Sort and Quick Sort algorithms. What are their best, worst, and average complexities?", "DSA", "MEDIUM", "Algorithms"));
            questions.add(new Question(null, "What is a Trie data structure and when should it be used?", "DSA", "HARD", "Data Structures"));
            questions.add(new Question(null, "Explain Dijkstra's shortest path algorithm.", "DSA", "HARD", "Graphs"));
            questions.add(new Question(null, "What is a Red-Black Tree or AVL Tree? Why do we need self-balancing trees?", "DSA", "HARD", "Trees"));
            questions.add(new Question(null, "Explain the sliding window technique with a code example concept.", "DSA", "MEDIUM", "Algorithms"));
            questions.add(new Question(null, "What is the two-pointer approach? Give a common problem solved by it.", "DSA", "EASY", "Algorithms"));
            questions.add(new Question(null, "Explain Greedy Algorithms. What is an example of a greedy approach?", "DSA", "MEDIUM", "Algorithms"));
            questions.add(new Question(null, "What is the Travelling Salesperson Problem (TSP) and how is it classified in complexity theory (NP-hard)?", "DSA", "HARD", "Algorithms"));

            // Design / Software Architecture (10 Questions)
            questions.add(new Question(null, "Explain the SOLID design principles.", "Java", "MEDIUM", "Design"));
            questions.add(new Question(null, "What is a Singleton Design Pattern? How do you make it thread-safe in Java?", "Java", "MEDIUM", "Design"));
            questions.add(new Question(null, "Explain the Factory and Abstract Factory Design Patterns.", "Java", "MEDIUM", "Design"));
            questions.add(new Question(null, "What is the Observer Design Pattern? Give an example.", "Java", "MEDIUM", "Design"));
            questions.add(new Question(null, "Explain the difference between Monolithic and Microservices architectures.", "Spring Boot", "HARD", "Architecture"));
            questions.add(new Question(null, "What is REST? Explain the main constraints of RESTful API design.", "Spring Boot", "EASY", "MVC"));
            questions.add(new Question(null, "What is CORS (Cross-Origin Resource Sharing) and why does the browser enforce it?", "React", "EASY", "Security"));
            questions.add(new Question(null, "Explain OAuth2.0 authentication flow.", "Spring Boot", "HARD", "Security"));
            questions.add(new Question(null, "What is Docker? How does it differ from a Virtual Machine?", "AWS", "MEDIUM", "Containers"));
            questions.add(new Question(null, "Explain CI/CD (Continuous Integration/Continuous Deployment) pipeline concepts.", "AWS", "MEDIUM", "DevOps"));

            questionRepository.saveAll(questions);
        }
    }
}
