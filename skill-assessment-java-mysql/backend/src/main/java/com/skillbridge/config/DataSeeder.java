package com.skillbridge.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.skillbridge.model.Course;
import com.skillbridge.model.Question;
import com.skillbridge.repository.CourseRepository;
import com.skillbridge.repository.QuestionRepository;

@Configuration
public class DataSeeder {
 @Bean CommandLineRunner seed(CourseRepository courses,QuestionRepository questions){return args->{
  add(courses,questions,"CSE","Python Programming","python","Python syntax, data structures, functions and OOP.","Beginner","PY",
   new String[][]{
    {"Which symbol starts a Python comment?","Python Basics","//","#","<!--","**","1","A single-line Python comment begins with #."},
    {"Which type stores key-value pairs?","Data Types","List","Tuple","Dictionary","Set","2","A dictionary stores key-value pairs."},
    {"Which keyword defines a function?","Functions","func","define","def","function","2","Python functions are defined using def."},
    {"Which library is commonly used for numerical arrays?","Python Libraries","NumPy","Flask","Django","Requests","0","NumPy provides multidimensional arrays."},
    {"Which keyword is used to create a class in Python?","OOP Concepts","class","def","object","new","0","The class keyword defines a class in Python."},
    {"Which method is called when an object is created in Python?","Constructors","__init__()","__new__()","__create__()","__start__()","0","The __init__() method initializes a new object."},
    {"Which operator is used for exponentiation in Python?","Operators","^","**","exp()","pow()","1","The ** operator performs exponentiation in Python."},
    {"Which data type is used to store a sequence of characters in Python?","Data Types","str","int","float","bool","0","The str data type stores a sequence of characters."},
    {"Which keyword is used to handle exceptions in Python?","Exception Handling","try-except","catch-finally","handle-exception","error-handler","0","The try-except block handles exceptions in Python."},
    {"Which method is used to add an item to the end of a list in Python?","List Methods",".append()",".add()",".insert()",".push()","0",".append() adds an item to the end of a list."}
   });
  add(courses,questions,"CSE","JavaScript Fundamentals","javascript","Variables, functions, arrays, DOM and events.","Beginner","JS",
   new String[][]{
    {"Which keyword declares a reassignable block-scoped variable?","Variables","const","let","static","define","1","let declares a reassignable block-scoped variable."},
    {"Which method adds an item to the end of an array?","Arrays","pop()","shift()","push()","unshift()","2","push() appends elements to an array."},
    {"Which method selects an element by ID?","DOM","queryClass()","getElementById()","selectId()","findId()","1","getElementById selects by ID."},
    {"Which event occurs when a user clicks an element?","Events","change","hover","click","load","2","The click event fires when an element is clicked."},
    {"Which operator is used for strict equality comparison?","Operators","==","===","!=","!==","1","=== checks for strict equality."},
    {"Which method removes the last item from an array?","Arrays","pop()","shift()","push()","unshift()","0","pop() removes the last item from an array."},
    {"Which method adds an item to the beginning of an array?","Arrays","pop()","shift()","push()","unshift()","3","unshift() adds an item to the beginning of an array."},
    {"Which method selects elements by class name?","DOM","getElementsByClassName()","querySelectorAll()","selectClass()","findClass()","0","getElementsByClassName selects elements by class name."},
    {"Which event occurs when a user hovers over an element?","Events","change","hover","click","load","1","The hover event fires when a user hovers over an element."},
    {"Which operator is used for loose equality comparison?","Operators","==","===","!=","!==","0","== checks for loose equality."}
   });
  add(courses,questions,"CSE","Web Development","webdev","HTML, CSS, JavaScript and responsive web design.","Beginner","WD",
   new String[][]{
    {"Which tag is used to create a hyperlink in HTML?","HTML Basics","<a>","<link>","<href>","<url>","0","The <a> tag creates a hyperlink."},
    {"Which property controls the space inside an element's border in CSS?","CSS Box Model","margin","padding","border-width","outline","1","Padding controls the space inside an element's border."},
    {"Which method adds an item to the end of an array in JavaScript?","JavaScript Arrays",".push()",".pop()",".shift()",".unshift()","0",".push() adds an item to the end of an array."},
    {"Which event occurs when a user clicks an element in JavaScript?","JavaScript Events","click","hover","change","load","0","The click event occurs when a user clicks an element."},
    {"Which media query is used for responsive design in CSS?","Responsive Design","@media screen and (max-width: 600px)","@media only screen and (max-width: 600px)","@responsive only screen and (max-width: 600px)","@screen only (max-width: 600px)","1","@media only screen and (max-width: 600px) is commonly used for responsive design."}
   });
  add(courses,questions,"CSE","Java Programming","java","Core Java, OOP, collections and exception handling.","Intermediate","JV",
   new String[][]{
    {"Which keyword declares a class in Java?","Java Basics","class","struct","define","object","0","The class keyword declares a Java class."},
    {"Which concept lets one class acquire another class's properties?","Inheritance","Encapsulation","Inheritance","Abstraction","Compilation","1","Inheritance enables reuse from a parent class."},
    {"Which collection does not allow duplicate elements?","Collections","ArrayList","LinkedList","HashSet","Vector","2","A Set stores unique elements."},
    {"Which block handles an exception?","Exception Handling","catch","final","throws","import","0","A catch block handles an exception."},
    {"Which keyword is used to inherit a class in Java?","Inheritance","implements","extends","inherits","super","1","The extends keyword is used when one class inherits another class."},
    {"Which method is called when an object is created?","Constructors","init()","create()","new()","constructor()","3","A constructor initializes a new object."},
    {"Which method is the entry point of a Java program?","Java Basics","start()","run()","main()","execute()","2","The main() method is the entry point of a Java application."},
    {"Which keyword is used to create an object in Java?","OOP Concepts","class","new","this","object","1","The new keyword creates an object in Java."},
    {"Which data type is used to store a single character in Java?","Data Types","String","int","char","boolean","2","The char data type stores a single character."},
    {"Which keyword prevents a method from being overridden?","Polymorphism","static","final","private","abstract","1","A final method cannot be overridden by subclasses."},
    {"Which exception is thrown when an array index is out of bounds?","Exception Handling","ArrayIndexOutOfBoundsException","NullPointerException","ClassCastException","IOException","0","ArrayIndexOutOfBoundsException occurs when accessing an invalid array index."},
    {"Which keyword is used to define an interface in Java?","Interfaces","interface","class","implements","extends","0","The interface keyword defines an interface."},
    {"Which method is used to compare two strings for equality?","String Methods","equals()","compareTo()","==","equalsIgnoreCase()","0","The equals() method compares string content for equality."},
    {"Which access modifier allows visibility only within the same package?","Access Modifiers","public","private","protected","default (no modifier)","3","Default access (no modifier) restricts visibility to the same package."},
    {"Which keyword is used to create a subclass in Java?","Inheritance","extends","implements","inherits","superclass","0","The extends keyword is used to create a subclass."}
   });
  add(courses,questions,"CSE","Data Structures & Algorithms","dsa","Arrays, linked lists, stacks, queues and sorting algorithms.","Intermediate","DS",
   new String[][]{
    {"Which data structure uses LIFO principle?","Stacks","Queue","Stack","Linked List","Array","1","A stack follows Last In First Out (LIFO) principle."},
    {"Which data structure uses FIFO principle?","Queues","Stack","Queue","Linked List","Array","1","A queue follows First In First Out (FIFO) principle."},
    {"Which algorithm is used to sort an array by repeatedly swapping adjacent elements?","Sorting Algorithms","Merge Sort","Quick Sort","Bubble Sort","Insertion Sort","2","Bubble Sort repeatedly swaps adjacent elements to sort an array."},
    {"Which data structure is used for implementing recursion?","Recursion Support Structures","Queue","Stack","Linked List","Array","1","A stack is used to manage function calls in recursion."},
    {"Which algorithm divides the input into smaller subproblems and combines the results?","Divide and Conquer Algorithms","Dynamic Programming","Greedy Algorithm","Divide and Conquer Algorithm","Backtracking Algorithm","2","Divide and Conquer solves problems by breaking them into subproblems."},
    {"Which data structure is used to implement a priority queue?","Priority Queue Implementation","Array","Linked List","Heap","Stack","2","A heap is commonly used to implement a priority queue."},
    {"Which algorithm finds the shortest path in a graph?","Graph Algorithms","Dijkstra's Algorithm","Kruskal's Algorithm","Prim's Algorithm","Bellman-Ford Algorithm","0","Dijkstra's algorithm finds the shortest path in a graph."},
    {"Which sorting algorithm has the best average-case time complexity?","Sorting Algorithms","Bubble Sort","Merge Sort","Selection Sort","Insertion Sort","1","Merge Sort has an average-case time complexity of O(n log n)."},
    {"Which data structure is used for breadth-first search (BFS) in graphs?","Graph Traversal Algorithms","Stack","Queue","Linked List","Array","1","A queue is used for breadth-first search (BFS) in graphs."},
    {"Which algorithm is used for finding the minimum spanning tree of a graph?","Graph Algorithms","Dijkstra's Algorithm","Kruskal's Algorithm","Prim's Algorithm","Bellman-Ford Algorithm","1","Kruskal's and Prim's algorithms are used to find the minimum spanning tree of a graph."}
   });
  add(courses,questions,"CSE","Computer Networks","networks","Network models, protocols, IP addressing and communication.","Intermediate","CN",
   new String[][]{
    {"How many layers are present in the OSI model?","OSI Model","4","5","7","8","2","The OSI model contains seven layers."},
    {"Which protocol is used to transfer web pages securely?","Network Protocols","HTTP","FTP","HTTPS","SMTP","2","HTTPS provides secure communication using encryption."},
    {"Which device connects different networks?","Networking Devices","Switch","Hub","Router","Repeater","2","A router forwards packets between different networks."},
    {"What does IP stand for?","IP Addressing","Internet Protocol","Internal Process","Information Program","Internet Provider","0","IP stands for Internet Protocol."},
    {"Which protocol automatically assigns IP addresses to devices?","Network Services","DNS","DHCP","FTP","SMTP","1","DHCP automatically assigns IP addresses to network devices."}
   });
  add(courses,questions,"CSE","Operating Systems","os","Processes, memory management, file systems and scheduling.","Intermediate","OS",
   new String[][]{
    {"Which scheduling algorithm selects the process with the shortest burst time?","CPU Scheduling Algorithms","First-Come, First-Served (FCFS)","Shortest Job Next (SJN)","Round Robin (RR)","Priority Scheduling","1","Shortest Job Next selects the process with the shortest burst time."},
    {"Which memory management technique divides memory into fixed-size blocks?","Memory Management Techniques","Paging","Segmentation","Contiguous Allocation","Non-contiguous Allocation","0","Paging divides memory into fixed-size blocks called pages."},
    {"Which file system structure organizes files in a hierarchical manner?","File System Structures","Flat File System","Hierarchical File System (HFS)","Network File System (NFS)","Distributed File System (DFS)","1","Hierarchical File System organizes files in a tree-like structure."},
    {"Which process state indicates that a process is waiting for an event to occur?","Process States","Ready State","Waiting State","Running State","Terminated State","1","A process in the waiting state is waiting for an event to occur."},
    {"Which algorithm is used for deadlock prevention by resource allocation?","Deadlock Prevention Algorithms","Banker's Algorithm","First-Come, First-Served (FCFS) Algorithm","Round Robin (RR) Algorithm","Priority Scheduling Algorithm","0","Banker's Algorithm prevents deadlock by ensuring safe resource allocation."}
   });
   add(courses,questions,"CSE","Database Management Systems","dbms","Relational databases, SQL queries and normalization.","Intermediate","DB",
   new String[][]{
    {"Which command retrieves data from a database?","SQL Queries","SELECT","INSERT","UPDATE","DELETE","0","The SELECT command retrieves data from a database."},
    {"Which normal form eliminates transitive dependencies?","Normalization","1NF","2NF","3NF","BCNF","2","3NF eliminates transitive dependencies."},
    {"Which SQL clause filters records based on a condition?","SQL Clauses","WHERE","GROUP BY","ORDER BY","HAVING","0","The WHERE clause filters records based on a condition."},
    {"Which type of join returns all records from the left table and matched records from the right table?","SQL Joins","INNER JOIN","LEFT JOIN","RIGHT JOIN","FULL OUTER JOIN","1","LEFT JOIN returns all records from the left table and matched records from the right table."},
    {"Which SQL command modifies existing records in a table?","SQL Commands","INSERT INTO","UPDATE SET","DELETE FROM","ALTER TABLE","1","The UPDATE command modifies existing records in a table."},
    {"Which SQL command removes a table from the database?","SQL Commands","DROP TABLE","DELETE TABLE","REMOVE TABLE","ALTER TABLE","0","The DROP TABLE command removes a table from the database."},
    {"Which SQL function calculates the average value of a column?","SQL Functions","SUM()","AVG()","COUNT()","MAX()","1","The AVG() function calculates the average value of a column."},
    {"Which SQL clause groups records based on a specified column?","SQL Clauses","WHERE","GROUP BY","ORDER BY","HAVING","1","The GROUP BY clause groups records based on a specified column."},
    {"Which SQL command adds a new record to a table?","SQL Commands","INSERT INTO","UPDATE SET","DELETE FROM","ALTER TABLE","0","The INSERT INTO command adds a new record to a table."},
    {"Which SQL operator is used for pattern matching in queries?","SQL Operators","LIKE","IN","BETWEEN","EXISTS","0","The LIKE operator is used for pattern matching in SQL queries."},
    {"Which SQL clause filters groups based on a condition?","SQL Clauses","WHERE","GROUP BY","ORDER BY","HAVING","3","The HAVING clause filters groups based on a condition."},
    {"Which SQL command modifies the structure of an existing table?","SQL Commands","ALTER TABLE","UPDATE TABLE","DROP TABLE","CREATE TABLE","0","The ALTER TABLE command modifies the structure of an existing table."},
    {"Which SQL function counts the number of records in a table?","SQL Functions","SUM()","AVG()","COUNT()","MAX()","2","The COUNT() function counts the number of records in a table."},
    {"Which SQL clause sorts the result set based on specified columns?","SQL Clauses","WHERE","GROUP BY","ORDER BY","HAVING","2","The ORDER BY clause sorts the result set based on specified columns."}
   });
  add(courses,questions,"CSM","Artificial Intelligence & Machine Learning","aiml","AI concepts, supervised learning and model evaluation.","Intermediate","AI",
   new String[][]{
    {"What is the main goal of machine learning?","AI Fundamentals","Learn patterns from data","Replace databases","Create only websites","Increase screen resolution","0","Machine learning learns patterns from data."},
    {"Which is an example of supervised learning?","Supervised Learning","K-means clustering","Linear regression with labelled data","PCA without labels","Manual sorting","1","Supervised learning uses labelled examples."},
    {"Which algorithm is commonly used for clustering?","Unsupervised Learning","K-means","Linear regression","Logistic regression","Naive Bayes","0","K-means groups data without labels."},
    {"Training accuracy high but test accuracy low indicates?","Overfitting","Underfitting","Overfitting","Normalization","Clustering","1","Overfitting occurs when a model fits training data too closely."},
    {"Which metric evaluates classification models?","Model Evaluation","Mean Squared Error","Accuracy, Precision, Recall, F1-score","R-squared","Silhouette Score","1","Classification models are evaluated using accuracy, precision, recall, and F1-score."},
    {"Which technique reduces dimensionality?","Dimensionality Reduction","PCA","K-means","Decision Trees","Random Forests","0","PCA reduces the number of features while retaining variance."},
    {"Which algorithm is used for regression tasks?","Regression Algorithms","Linear Regression","K-means","Naive Bayes","Apriori","0","Linear regression predicts continuous outcomes."},
    {"Which method prevents overfitting in neural networks?","Regularization Techniques","Dropout","Batch Normalization","Gradient Clipping","Data Augmentation","0","Dropout randomly disables neurons during training to prevent overfitting."},
    {"Which technique is used to evaluate model performance?","Model Evaluation Techniques","Cross-Validation","Data Augmentation","Feature Selection","Hyperparameter Tuning","0","Cross-validation assesses model performance on unseen data."},
    {"Which method handles missing data in a dataset?","Data Preprocessing Techniques","Imputation","Normalization","Standardization","Encoding","0","Imputation fills in missing values using statistical methods."},
    {"Which algorithm is commonly used for classification tasks?","Classification Algorithms","K-means","Decision Trees","Linear Regression","PCA","1","Decision Trees are widely used for classification tasks."},
    {"Which technique is used to reduce overfitting in machine learning models?","Regularization Techniques","Dropout","Batch Normalization","Gradient Clipping","Data Augmentation","0","Dropout randomly disables neurons during training to prevent overfitting."}
   });
  add(courses,questions,"CSM","Python Programming","python","Python fundamentals for AI, ML and data applications.","Beginner","PY",
   new String[][]{
    {"Which symbol starts a Python comment?","Python Basics","//","#","<!--","**","1","A single-line Python comment begins with #."},
    {"Which type stores key-value pairs?","Data Types","List","Tuple","Dictionary","Set","2","A dictionary stores key-value pairs."},
    {"Which keyword defines a function?","Functions","func","define","def","function","2","Python functions are defined using def."},
    {"Which library is commonly used for numerical arrays?","Python Libraries","NumPy","Flask","Django","Requests","0","NumPy provides multidimensional arrays."},
    {"Which keyword is used to create a class in Python?","OOP Concepts","class","def","object","new","0","The class keyword defines a class in Python."},
    {"Which method is called when an object is created in Python?","Constructors","__init__()","__new__()","__create__()","__start__()","0","The __init__() method initializes a new object."},
    {"Which operator is used for exponentiation in Python?","Operators","^","**","exp()","pow()","1","The ** operator performs exponentiation in Python."},
    {"Which data type is used to store a sequence of characters in Python?","Data Types","str","int","float","bool","0","The str data type stores a sequence of characters."},
    {"Which keyword is used to handle exceptions in Python?","Exception Handling","try-except","catch-finally","handle-exception","error-handler","0","The try-except block handles exceptions in Python."},
    {"Which method is used to add an item to the end of a list in Python?","List Methods",".append()",".add()",".insert()",".push()","0",".append() adds an item to the end of a list."}
   });
  add(courses,questions,"CSM","Data Structures & Algorithms","dsa","Arrays, linked lists, stacks, queues and sorting algorithms for AI/ML.","Intermediate","DS",
   new String[][]{
    {"Which data structure uses LIFO principle?","Stacks","Queue","Stack","Linked List","Array","1","A stack follows Last In First Out (LIFO) principle."},
    {"Which data structure uses FIFO principle?","Queues","Stack","Queue","Linked List","Array","1","A queue follows First In First Out (FIFO) principle."},
    {"Which algorithm is used to sort an array by repeatedly swapping adjacent elements?","Sorting Algorithms","Merge Sort","Quick Sort","Bubble Sort","Insertion Sort","2","Bubble Sort repeatedly swaps adjacent elements to sort an array."},
    {"Which data structure is used for implementing recursion?","Recursion Support Structures","Queue","Stack","Linked List","Array","1","A stack is used to manage function calls in recursion."},
    {"Which algorithm divides the input into smaller subproblems and combines the results?","Divide and Conquer Algorithms","Dynamic Programming","Greedy Algorithm","Divide and Conquer Algorithm","Backtracking Algorithm","2","Divide and Conquer solves problems by breaking them into subproblems."}
   });
  add(courses,questions,"CSM","Database Management Systems","dbms","Relational databases, SQL queries and normalization.","Intermediate","DB",
   new String[][]{
    {"Which command retrieves data from a database?","SQL Queries","SELECT","INSERT","UPDATE","DELETE","0","The SELECT command retrieves data from a database."},
    {"Which normal form eliminates transitive dependencies?","Normalization","1NF","2NF","3NF","BCNF","2","3NF eliminates transitive dependencies."},
    {"Which SQL clause filters records based on a condition?","SQL Clauses","WHERE","GROUP BY","ORDER BY","HAVING","0","The WHERE clause filters records based on a condition."},
    {"Which type of join returns all records from the left table and matched records from the right table?","SQL Joins","INNER JOIN","LEFT JOIN","RIGHT JOIN","FULL OUTER JOIN","1","LEFT JOIN returns all records from the left table and matched records from the right table."},
    {"Which SQL command modifies existing records in a table?","SQL Commands","INSERT INTO","UPDATE SET","DELETE FROM","ALTER TABLE","1","The UPDATE command modifies existing records in a table."}
   });
  add(courses,questions,"CSM","Web Development","webdev","HTML, CSS, JavaScript and responsive web design.","Beginner","WD",
   new String[][]{
    {"Which tag is used to create a hyperlink in HTML?","HTML Basics","<a>","<link>","<href>","<url>","0","The <a> tag creates a hyperlink."},
    {"Which property controls the space inside an element's border in CSS?","CSS Box Model","margin","padding","border-width","outline","1","Padding controls the space inside an element's border."},
    {"Which method adds an item to the end of an array in JavaScript?","JavaScript Arrays",".push()",".pop()",".shift()",".unshift()","0",".push() adds an item to the end of an array."},
    {"Which event occurs when a user clicks an element in JavaScript?","JavaScript Events","click","hover","change","load","0","The click event occurs when a user clicks an element."},
    {"Which media query is used for responsive design in CSS?","Responsive Design","@media screen and (max-width: 600px)","@media only screen and (max-width: 600px)","@responsive only screen and (max-width: 600px)","@screen only (max-width: 600px)","1","@media only screen and (max-width: 600px) is commonly used for responsive design."}
   });
  add(courses,questions,"CSM","Cloud Computing","cloud","Cloud services, deployment models and virtualization.","Intermediate","CC",
   new String[][]{
    {"Which service model provides virtualized computing resources over the internet?","Cloud Service Models","IaaS","PaaS","SaaS","DaaS","0","IaaS provides virtualized computing resources over the internet."},
    {"Which deployment model is used for a single organization?","Cloud Deployment Models","Public Cloud","Private Cloud","Hybrid Cloud","Community Cloud","1","Private Cloud is used for a single organization."},
    {"Which technology allows multiple virtual machines to run on a single physical machine?","Virtualization Technologies","Containers","Hypervisors","Load Balancers","CDNs","1","Hypervisors enable multiple virtual machines on a single physical machine."},
    {"Which cloud service model provides software applications over the internet?","Cloud Service Models","IaaS","PaaS","SaaS","DaaS","2","SaaS delivers software applications over the internet."},
    {"Which deployment model combines public and private clouds?","Cloud Deployment Models","Public Cloud","Private Cloud","Hybrid Cloud","Community Cloud","2","Hybrid Cloud combines public and private clouds."},
    {"Which technology allows applications to run in isolated environments?","Virtualization Technologies","Containers","Hypervisors","Load Balancers","CDNs","0","Containers allow applications to run in isolated environments."},
    {"Which cloud service model provides a platform for developing applications?","Cloud Service Models","IaaS","PaaS","SaaS","DaaS","1","PaaS provides a platform for developing applications."},
    {"Which deployment model is shared by multiple organizations with similar interests?","Cloud Deployment Models","Public Cloud","Private Cloud","Hybrid Cloud","Community Cloud","3","Community Cloud is shared by multiple organizations with similar interests."},
    {"Which technology distributes network traffic across multiple servers?","Load Balancing Technologies","Containers","Hypervisors","Load Balancers","CDNs","2","Load balancers distribute network traffic across multiple servers."},
    {"Which technology delivers content from servers located closer to users?","Content Delivery Networks (CDNs)","Containers","Hypervisors","Load Balancers","CDNs","3","CDNs deliver content from servers located closer to users."}
   });
  add(courses,questions,"CSM","Cybersecurity Fundamentals","cybersec","Network security, encryption, authentication and threat management.","Intermediate","CS",
   new String[][]{
    {"Which protocol is used for secure communication over the internet?","Network Security","HTTP","HTTPS","FTP","SMTP","1","HTTPS is used for secure communication over the internet."},
    {"Which encryption method uses a single key for both encryption and decryption?","Encryption Methods","Asymmetric Encryption","Symmetric Encryption","Hashing","Digital Signatures","1","Symmetric encryption uses a single key for both encryption and decryption."},
    {"Which authentication method requires two forms of verification?","Authentication Methods","Single-Factor Authentication (SFA)","Two-Factor Authentication (2FA)","Multi-Factor Authentication (MFA)","Password-Based Authentication (PBA)","1","Two-Factor Authentication requires two forms of verification."},
    {"Which type of malware restricts access to a computer system until a ransom is paid?","Malware Types","Virus","Worm","Ransomware","Trojan Horse","2","Ransomware restricts access to a system until a ransom is paid."},
    {"Which security measure protects against unauthorized access to a network?","Network Security Measures","Firewall","Antivirus Software","Intrusion Detection System (IDS)","Virtual Private Network (VPN)","0","A firewall protects against unauthorized access to a network."},
    {"Which protocol is used for secure file transfer over the internet?","Network Protocols","FTP","SFTP","HTTP","SMTP","1","SFTP provides secure file transfer over the internet."},
    {"Which type of attack involves overwhelming a system with traffic to make it unavailable?","Cybersecurity Attacks","Phishing Attack","Denial-of-Service (DoS) Attack","Man-in-the-Middle (MitM) Attack","SQL Injection Attack","1","A Denial-of-Service (DoS) attack overwhelms a system with traffic."},
    {"Which security practice involves regularly updating software to fix vulnerabilities?","Security Practices","Patch Management","Password Management","Access Control Management","Incident Response Management","0","Patch management involves updating software to fix vulnerabilities."},
    {"Which method is used to verify the integrity of data during transmission?","Data Integrity Verification Methods","Checksums and Hash Functions","Encryption and Decryption","Digital Signatures and Certificates","Access Control Lists (ACLs)","0","Checksums and hash functions verify data integrity during transmission."},
    {"Which cybersecurity framework provides guidelines for managing and reducing cybersecurity risk?","Cybersecurity Frameworks","NIST Cybersecurity Framework (CSF)","ISO/IEC 27001 Standard","CIS Controls Framework","COBIT Framework for IT Governance and Management of Enterprise IT (COBIT)","0","The NIST Cybersecurity Framework provides guidelines for managing cybersecurity risk."}
   });
   add(courses,questions,"CSD","UI/UX Design","uiux","User interface design, user experience and design principles.","Intermediate","DESIGN",
   new String[][]{
    {"What does UI stand for?","UI Basics","User Interface","User Interaction","Universal Interface","User Integration","0","UI stands for User Interface."},
    {"What does UX focus on?","UX Basics","Visual appearance only","User experience","Database management","Network security","1","UX focuses on the overall experience of users."},
    {"Which tool is commonly used for UI/UX design?","Design Tools","MySQL","Figma","Git","Docker","1","Figma is commonly used for interface design and prototyping."},
    {"What is a wireframe?","Wireframing","A database table","A basic layout of a screen","A programming language","A network diagram","1","A wireframe represents the basic structure of a user interface."},
    {"What is usability testing?","Usability","Testing network speed","Evaluating how easily users interact with a product","Checking database storage","Testing programming syntax","1","Usability testing evaluates how easy a product is to use."}
   });
  add(courses,questions,"CSD","Data Science","datascience","Data analysis, visualization, statistics and data preprocessing.","Intermediate","DS",
   new String[][]{
    {"What is the main purpose of data science?","Data Science Basics","Extract useful insights from data","Create operating systems","Design hardware","Manage cables","0","Data science extracts meaningful insights from data."},
    {"Which chart is suitable for comparing categories?","Data Visualization","Pie Chart","Bar Chart","Scatter Plot","Line Chart","1","Bar charts are commonly used to compare categories."},
    {"Which measure represents the average value?","Statistics","Median","Mode","Mean","Range","2","Mean is calculated by dividing the sum of values by their count."},
    {"What is data cleaning?","Data Preprocessing","Removing errors and inconsistencies","Creating passwords","Installing software","Compressing images","0","Data cleaning improves data quality by correcting errors and inconsistencies."},
    {"Which library is widely used for data analysis in Python?","Data Science Tools","NumPy","Pandas","Flask","Django","1","Pandas provides data structures and tools for data analysis."},
    {"Which technique is used to reduce the number of features in a dataset?","Dimensionality Reduction","PCA","K-means","Decision Trees","Random Forests","0","PCA reduces the number of features while retaining variance."},
    {"Which method is used to visualize the distribution of a dataset?","Data Visualization Techniques","Histogram","Scatter Plot","Line Chart","Bar Chart","0","Histograms show the frequency distribution of data."},
    {"What is the purpose of feature scaling?","Data Preprocessing Techniques","To normalize data values","To encrypt data","To create backups","To compress files","0","Feature scaling normalizes data values for better model performance."},
    {"Which statistical test compares means between two groups?","Statistical Tests","Chi-Square Test","T-Test","ANOVA","Correlation Test","1","A T-Test compares the means of two groups."},
    {"Which library is commonly used for machine learning in Python?","Machine Learning Libraries","NumPy","Scikit-learn","Flask","Django","1","Scikit-learn provides tools for machine learning in Python."},
    {"Which technique is used to evaluate model performance?","Model Evaluation Techniques","Cross-Validation","Data Augmentation","Feature Selection","Hyperparameter Tuning","0","Cross-validation assesses model performance on unseen data."},
    {"Which method is used to handle missing data in a dataset?","Data Preprocessing Techniques","Imputation","Normalization","Standardization","Encoding","0","Imputation fills in missing values using statistical methods."},
    {"Which algorithm is commonly used for classification tasks?","Classification Algorithms","K-means","Decision Trees","Linear Regression","PCA","1","Decision Trees are widely used for classification tasks."},
    {"Which technique is used to reduce overfitting in machine learning models?","Regularization Techniques","Dropout","Batch Normalization","Gradient Clipping","Data Augmentation","0","Dropout randomly disables neurons during training to prevent overfitting."}
    
   });
  add(courses,questions,"CSD","Computer Graphics","graphics","Computer-generated images, transformations and rendering techniques.","Intermediate","CG",
   new String[][]{
    {"Which coordinate system is commonly used in 2D graphics?","Graphics Basics","Cartesian coordinates","Binary coordinates","Network coordinates","Database coordinates","0","Cartesian coordinates represent positions in 2D graphics."},
    {"Which transformation changes an object's size?","2D Transformations","Translation","Rotation","Scaling","Reflection","2","Scaling changes the size of an object."},
    {"Which transformation moves an object from one position to another?","2D Transformations","Rotation","Translation","Scaling","Shearing","1","Translation moves an object from one position to another."},
    {"What does RGB stand for?","Color Models","Red Green Blue","Red Gray Black","Random Graphics Base","Raster Graphics Bitmap","0","RGB stands for Red Green Blue."},
    {"Which technique creates realistic images by simulating light?","Rendering","Sorting","Ray tracing","Hashing","Indexing","1","Ray tracing simulates light behavior to create realistic images."},
    {"Which transformation rotates an object around a point?","2D Transformations","Scaling","Translation","Rotation","Reflection","2","Rotation turns an object around a fixed point."},
    {"Which color model is used in printing?","Color Models","RGB","CMYK","HSV","HSL","1","CMYK (Cyan, Magenta, Yellow, Key/Black) is used in printing."},
    {"Which technique is used to create 3D graphics on a 2D screen?","3D Graphics Techniques","Rasterization","Vectorization","Texturing","Shading","0","Rasterization converts 3D models into 2D images for display."},
    {"Which transformation flips an object over a line or axis?","2D Transformations","Scaling","Translation","Rotation","Reflection","3","Reflection flips an object over a specified line or axis."}
   });
  add(courses,questions,"CSD","HTML & CSS","htmlcss","Web page structure, styling, layouts and responsive design.","Beginner","HC",
   new String[][]{
    {"What does HTML stand for?","HTML Basics","HyperText Markup Language","HighText Machine Language","Hyper Transfer Main Link","Home Tool Markup Language","0","HTML means HyperText Markup Language."},
    {"Which selector targets an element by its ID?","CSS Selectors",".","#","*","@","1","The # selector targets an element by ID."},
    {"Which property controls space inside an element's border?","CSS Box Model","margin","padding","outline","gap","1","Padding is the space between content and border."},
    {"Which CSS layout is designed for one-dimensional layouts?","Flexbox","Grid","Flexbox","Float","Position","1","Flexbox is designed for one-dimensional layouts."},
    {"Which property is used to change text color in CSS?","CSS Properties","color","font-color","text-color","background-color","0","The color property changes text color."},
    {"Which unit is relative to the font size of the element?","CSS Units","px","em","rem","%","1","The em unit is relative to the font size of the element."},
    {"Which media query is used for responsive design?","Responsive Design","@media screen and (max-width: 600px)","@responsive only screen and (max-width: 600px)","@media only screen and (max-width: 600px)","@screen only (max-width: 600px)","2","@media only screen and (max-width: 600px) is a common media query for responsive design."},
    {"Which property is used to set the background color of an element?","CSS Properties","background-color","color","bg-color","background","0","The background-color property sets the background color."},
    {"Which CSS property controls the size of text?","CSS Properties","font-size","text-size","size","font-style","0","The font-size property controls the size of text."}
   });
  add(courses,questions,"CSD","JavaScript Fundamentals","javascript","Variables, functions, arrays, DOM and events.","Beginner","JS",
   new String[][]{
    {"Which keyword declares a reassignable block-scoped variable?","Variables","const","let","static","define","1","let declares a reassignable block-scoped variable."},
    {"Which method adds an item to the end of an array?","Arrays","pop()","shift()","push()","unshift()","2","push() appends elements to an array."},
    {"Which method selects an element by ID?","DOM","queryClass()","getElementById()","selectId()","findId()","1","getElementById selects by ID."},
    {"Which event occurs when a user clicks an element?","Events","change","hover","click","load","2","The click event fires when an element is clicked."},
    {"Which operator is used for strict equality comparison?","Operators","==","===","!=","!==","1","=== checks for strict equality."},
    {"Which method removes the last item from an array?","Arrays","pop()","shift()","push()","unshift()","0","pop() removes the last item from an array."},
    {"Which method adds an item to the beginning of an array?","Arrays","pop()","shift()","push()","unshift()","3","unshift() adds an item to the beginning of an array."},
    {"Which method selects elements by class name?","DOM","getElementsByClassName()","querySelectorAll()","selectClass()","findClass()","0","getElementsByClassName selects elements by class name."},
    {"Which event occurs when a user hovers over an element?","Events","change","hover","click","load","1","The hover event fires when a user hovers over an element."},
    {"Which operator is used for loose equality comparison?","Operators","==","===","!=","!==","0","== checks for loose equality."},
    {"Which method is used to convert a string to an integer in JavaScript?","String Methods","parseInt()","toInteger()","convertToInt()","stringToInt()","0","parseInt() converts a string to an integer."},
    {"Which method is used to remove whitespace from both ends of a string?","String Methods","trim()","strip()","removeWhitespace()","cleanString()","0","trim() removes whitespace from both ends of a string."},
    {"Which method is used to find the index of an element in an array?","Array Methods","indexOf()","findIndex()","getIndex()","searchIndex()","0","indexOf() returns the index of an element in an array."},
    {"Which method is used to create a new array with elements that pass a test?","Array Methods","filter()","map()","reduce()","forEach()","0","filter() creates a new array with elements that pass a test."}
   });
  add(courses,questions,"CSD","Cloud Computing","cloud","Cloud services, deployment models and virtualization.","Intermediate","CC",
   new String[][]{
    {"Which service model provides virtualized computing resources over the internet?","Cloud Service Models","IaaS","PaaS","SaaS","DaaS","0","IaaS provides virtualized computing resources over the internet."},
    {"Which deployment model is used for a single organization?","Cloud Deployment Models","Public Cloud","Private Cloud","Hybrid Cloud","Community Cloud","1","Private Cloud is used for a single organization."},
    {"Which technology allows multiple virtual machines to run on a single physical machine?","Virtualization Technologies","Containers","Hypervisors","Load Balancers","CDNs","1","Hypervisors enable multiple virtual machines on a single physical machine."},
    {"Which cloud service model provides software applications over the internet?","Cloud Service Models","IaaS","PaaS","SaaS","DaaS","2","SaaS delivers software applications over the internet."},
    {"Which deployment model combines public and private clouds?","Cloud Deployment Models","Public Cloud","Private Cloud","Hybrid Cloud","Community Cloud","2","Hybrid Cloud combines public and private clouds."},
    {"Which cloud service model provides a platform for application development?","Cloud Service Models","IaaS","PaaS","SaaS","DaaS","1","PaaS provides a platform for application development and deployment."},
    {"Which technology allows for the creation of isolated environments on a single OS?","Virtualization Technologies","Containers","Hypervisors","Load Balancers","CDNs","0","Containers create isolated environments on a single operating system."},
    {"Which deployment model is shared by multiple organizations with common concerns?","Cloud Deployment Models","Public Cloud","Private Cloud","Hybrid Cloud","Community Cloud","3","Community Cloud is shared by multiple organizations with common concerns."},
    {"Which cloud service model provides virtual desktops to users?","Cloud Service Models","IaaS","PaaS","SaaS","DaaS","3","DaaS delivers virtual desktops to users over the internet."},
    {"Which technology allows for the orchestration of containerized applications?","Container Orchestration","Kubernetes","Docker Swarm","Mesos","Nomad","0","Kubernetes orchestrates containerized applications across clusters."}
   });
  add(courses,questions,"CSD","Cybersecurity Fundamentals","cybersec","Network security, encryption, authentication and threat management.","Intermediate","CS",
   new String[][]{
    {"Which protocol is used for secure communication over the internet?","Network Security","HTTP","HTTPS","FTP","SMTP","1","HTTPS is used for secure communication over the internet."},
    {"Which encryption method uses a single key for both encryption and decryption?","Encryption Methods","Asymmetric Encryption","Symmetric Encryption","Hashing","Digital Signatures","1","Symmetric encryption uses a single key for both encryption and decryption."},
    {"Which authentication method requires two forms of verification?","Authentication Methods","Single-Factor Authentication (SFA)","Two-Factor Authentication (2FA)","Multi-Factor Authentication (MFA)","Password-Based Authentication (PBA)","1","Two-Factor Authentication requires two forms of verification."},
    {"Which type of malware restricts access to a computer system until a ransom is paid?","Malware Types","Virus","Worm","Ransomware","Trojan Horse","2","Ransomware restricts access to a system until a ransom is paid."},
    {"Which security measure protects against unauthorized access to a network?","Network Security Measures","Firewall","Antivirus Software","Intrusion Detection System (IDS)","Virtual Private Network (VPN)","0","A firewall protects against unauthorized access to a network."},
    {"Which protocol is used for secure file transfer over the internet?","Network Protocols","FTP","SFTP","HTTP","SMTP","1","SFTP provides secure file transfer over the internet."},
    {"Which type of attack involves overwhelming a system with traffic to make it unavailable?","Cybersecurity Attacks","Phishing Attack","Denial-of-Service (DoS) Attack","Man-in-the-Middle (MitM) Attack","SQL Injection Attack","1","A Denial-of-Service (DoS) attack overwhelms a system with traffic."},
    {"Which security practice involves regularly updating software to fix vulnerabilities?","Security Practices","Patch Management","Password Management","Access Control Management","Incident Response Management","0","Patch management involves updating software to fix vulnerabilities."},
    {"Which method is used to verify the integrity of data during transmission?","Data Integrity Verification Methods","Checksums and Hash Functions","Encryption and Decryption","Digital Signatures and Certificates","Access Control Lists (ACLs)","0","Checksums and hash functions verify data integrity during transmission."},
    {"Which cybersecurity framework provides guidelines for managing and reducing cybersecurity risk?","Cybersecurity Frameworks","NIST Cybersecurity Framework (CSF)","ISO/IEC 27001 Standard","CIS Controls Framework","COBIT Framework for IT Governance and Management of Enterprise IT (COBIT)","0","The NIST Cybersecurity Framework provides guidelines for managing cybersecurity risk."}
   });
  add(courses,questions,"CSD","Software Engineering","softwareengineering","Software development life cycle, testing and design methodologies.","Intermediate","SE",
   new String[][]{
    {"What is the first phase of SDLC?","SDLC","Coding","Testing","Requirement Analysis","Deployment","2","Requirement analysis identifies the needs of the users."},
    {"Which model follows a sequential development approach?","Development Models","Agile","Waterfall","Spiral","Prototype","1","The Waterfall model follows sequential development phases."},
    {"What is the main purpose of software testing?","Software Testing","To find defects","To increase file size","To design hardware","To delete code","0","Software testing identifies defects and verifies functionality."},
    {"Which testing checks individual software components?","Testing Types","System Testing","Integration Testing","Unit Testing","Acceptance Testing","2","Unit testing checks individual components or functions."},
    {"Which methodology focuses on iterative development?","Agile Methodology","Waterfall","Agile","Big Bang","V-Model","1","Agile uses iterative and incremental development."}
   });
  add(courses,questions,"CSD","Database Management Systems","dbms","Relational databases, SQL queries and normalization.","Intermediate","DB",
   new String[][]{
    {"Which command retrieves data from a database?","SQL Queries","SELECT","INSERT","UPDATE","DELETE","0","The SELECT command retrieves data from a database."},
    {"Which normal form eliminates transitive dependencies?","Normalization","1NF","2NF","3NF","BCNF","2","3NF eliminates transitive dependencies."},
    {"Which SQL clause filters records based on a condition?","SQL Clauses","WHERE","GROUP BY","ORDER BY","HAVING","0","The WHERE clause filters records based on a condition."},
    {"Which type of join returns all records from the left table and matched records from the right table?","SQL Joins","INNER JOIN","LEFT JOIN","RIGHT JOIN","FULL OUTER JOIN","1","LEFT JOIN returns all records from the left table and matched records from the right table."},
    {"Which SQL command modifies existing records in a table?","SQL Commands","INSERT INTO","UPDATE SET","DELETE FROM","ALTER TABLE","1","The UPDATE command modifies existing records in a table."}
   });
 };}
 private void add(
        CourseRepository cr,
        QuestionRepository qr,
        String branch,
        String name,
        String key,
        String desc,
        String level,
        String symbol,
        String[][] data
) {
    Course c = cr.findByBranchAndCourseKey(branch, key)
            .orElseGet(() -> {
                Course newCourse = new Course();
                newCourse.setBranch(branch);
                newCourse.setName(name);
                newCourse.setCourseKey(key);
                newCourse.setDescription(desc);
                newCourse.setLevel(level);
                newCourse.setSymbol(symbol);

                return cr.save(newCourse);
            });

    // Check existing questions before inserting
    for (String[] d : data) {

        boolean exists = qr.existsByCourseAndQuestionText(
                c, d[0]
        );

        if (exists) {
            continue;
        }

        Question q = new Question();

        q.setCourse(c);
        q.setQuestionText(d[0]);
        q.setTopic(d[1]);
        q.setOptionA(d[2]);
        q.setOptionB(d[3]);
        q.setOptionC(d[4]);
        q.setOptionD(d[5]);
        q.setCorrectOption(Integer.parseInt(d[6]));
        q.setExplanation(d[7]);

        qr.save(q);
    }
}
}
