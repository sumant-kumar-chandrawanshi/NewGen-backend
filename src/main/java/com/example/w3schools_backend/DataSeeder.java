package com.example.w3schools_backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final TutorialRepository repository;

    public DataSeeder(TutorialRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Purana data clear karke fresh complete notes dalne ke liye
        repository.deleteAll();

        // =========================================================================
        // 1. HTML COMPLETE NOTES
        // =========================================================================
        
        // HTML Intro
        Tutorial htmlIntro = new Tutorial();
        htmlIntro.setId("html-intro");
        htmlIntro.setSubject("HTML");
        htmlIntro.setTitle("HTML Introduction");
        htmlIntro.setContent("<h1><b>HTML Introduction</b></h1><br><p>HTML stands for <b>Hyper Text Markup Language</b>. It is the standard markup language for creating Web pages and describes the structure of a Web page.</p><h3>Basic HTML Document Structure:</h3><ul><li><code>&lt;!DOCTYPE html&gt;</code> defines that this document is an HTML5 document.</li><li><code>&lt;html&gt;</code> is the root element of an HTML page.</li><li><code>&lt;head&gt;</code> contains meta information about the page.</li><li><code>&lt;body&gt;</code> contains the visible page content.</li></ul>");
        htmlIntro.setDefaultHtml("<!DOCTYPE html>\n<html>\n<head>\n  <title>Page Title</title>\n</head>\n<body>\n\n  <h1>This is a Heading</h1>\n  <p>This is a paragraph.</p>\n\n</body>\n</html>");
//        htmlIntro.setDefaultCss("h1 {\n  color: #04AA6D;\n}");
//        htmlIntro.setDefaultJs("");
        repository.save(htmlIntro);

        // HTML Elements
        Tutorial htmlElements = new Tutorial();
        htmlElements.setId("html-elements");
        htmlElements.setSubject("HTML");
        htmlElements.setTitle("HTML Elements");
        htmlElements.setContent("<h1><b>HTML Elements</b></h1><br><p>An HTML element is defined by a start tag, some content, and an end tag:</p><p><code>&lt;tagname&gt; Content goes here... &lt;/tagname&gt;</code></p><p>HTML elements can be nested (elements can contain other elements). All HTML documents consist of nested HTML elements.</p>");
        htmlElements.setDefaultHtml("<h1>My First Heading</h1>\n<p>My <b>first</b> paragraph with bold text.</p>");
        htmlElements.setDefaultCss("b {\n  color: red;\n}");
        htmlElements.setDefaultJs("");
        repository.save(htmlElements);

        // HTML Attributes
        Tutorial htmlAttributes = new Tutorial();
        htmlAttributes.setId("html-attributes");
        htmlAttributes.setSubject("HTML");
        htmlAttributes.setTitle("HTML Attributes");
        htmlAttributes.setContent("<h1>HTML Attributes</h1><p>All HTML elements can have <b>attributes</b>. Attributes provide additional information about elements and are always specified in the start tag.</p><p>Common attributes include: <code>href</code> (for links), <code>src</code> (for images), <code>alt</code> (for alternative text), and <code>style</code> (for styling).</p>");
        htmlAttributes.setDefaultHtml("<a href='https://www.google.com' target='_blank'>Visit Google</a>\n<br><br>\n<p style='color:blue;'>This is a blue paragraph using style attribute.</p>");
        htmlAttributes.setDefaultCss("");
        htmlAttributes.setDefaultJs("");
        repository.save(htmlAttributes);


        // =========================================================================
        // 2. CSS COMPLETE NOTES
        // =========================================================================
        
        // CSS Intro
        Tutorial cssIntro = new Tutorial();
        cssIntro.setId("css-intro");
        cssIntro.setSubject("CSS");
        cssIntro.setTitle("CSS Introduction");
        cssIntro.setContent("<h1>CSS Introduction</h1><p>CSS stands for <b>Cascading Style Sheets</b>. It describes how HTML elements are to be displayed on screen, paper, or in other media.</p><p>CSS saves a lot of work! It can control the layout of multiple web pages all at once.</p>");
        cssIntro.setDefaultHtml("<h1>This is a Styled Heading</h1>\n<p>This is a paragraph styled with CSS.</p>");
        cssIntro.setDefaultCss("body {\n  background-color: lightcyan;\n}\nh1 {\n  color: white;\n  background-color: #04AA6D;\n  padding: 10px;\n  text-align: center;\n}\np {\n  font-family: verdana;\n  font-size: 20px;\n}");
        cssIntro.setDefaultJs("");
        repository.save(cssIntro);

        // CSS Selectors
        Tutorial cssSelectors = new Tutorial();
        cssSelectors.setId("css-selectors");
        cssSelectors.setSubject("CSS");
        cssSelectors.setTitle("CSS Selectors");
        cssSelectors.setContent("<h1>CSS Selectors</h1><p>CSS selectors are used to \"find\" (or select) the HTML elements you want to style.</p><ul><li><b>Element Selector:</b> Selects elements based on element name (e.g., <code>p</code>).</li><li><b>Id Selector:</b> Uses the id attribute of an HTML element to select a specific element (uses <code>#</code>).</li><li><b>Class Selector:</b> Selects elements with a specific class attribute (uses <code>.</code>).</li></ul>");
        cssSelectors.setDefaultHtml("<p>This paragraph is styled by element.</p>\n<p id='para1'>This paragraph has an ID!</p>\n<p class='center'>This paragraph has a Class!</p>");
        
        repository.save(cssSelectors);


        // =========================================================================
        // 3. JAVASCRIPT COMPLETE NOTES
        // =========================================================================
        
        // JS Intro
        Tutorial jsIntro = new Tutorial();
        jsIntro.setId("js-intro");
        jsIntro.setSubject("JS");
        jsIntro.setTitle("JavaScript Introduction");
        jsIntro.setContent("<h1>JavaScript Introduction</h1><p>JavaScript is the world's most popular programming language. It is the programming language of the Web.</p><p>JavaScript can change HTML content, change HTML attribute values, change HTML styles (CSS), and hide or show HTML elements.</p>");
        jsIntro.setDefaultHtml("<h2 id='demo'>JavaScript can change HTML content.</h2>\n\n<button type='button' onclick='changeText()'>Click Me!</button>");
        jsIntro.setDefaultJs("function changeText() {\n  document.getElementById('demo').innerHTML = 'Hello JavaScript World!';\n}");
        jsIntro.setDefaultCss("button {\n  padding: 10px 20px;\n  background-color: #04AA6D;\n  color: white;\n  border: none;\n  cursor: pointer;\n}");
        repository.save(jsIntro);

        // JS Output
        Tutorial jsOutput = new Tutorial();
        jsOutput.setId("js-output");
        jsOutput.setSubject("JS");
        jsOutput.setTitle("JS Output & DOM");
        jsOutput.setContent("<h1>JavaScript Output</h1><p>JavaScript can display data in different ways:</p><ul><li>Writing into an HTML element, using <code>innerHTML</code>.</li><li>Writing into the HTML output using <code>document.write()</code>.</li><li>Writing into an alert box, using <code>window.alert()</code>.</li><li>Writing into the browser console, using <code>console.log()</code>.</li></ul>");
        jsOutput.setDefaultHtml("<h2>My First Web Page</h2>\n<p>Activate the alert box by clicking the button:</p>\n<button onclick='showAlert()'>Trigger Alert</button>");
        jsOutput.setDefaultCss("button {\n  background: gold;\n  padding: 8px;\n}");
        jsOutput.setDefaultJs("function showAlert() {\n  window.alert('Success! This is a JavaScript Output Alert.');\n}");
        repository.save(jsOutput);
        
        
     // =========================================================================
     // 4. PYTHON COMPLETE NOTES
     // =========================================================================
     Tutorial pythonIntro = new Tutorial();
     pythonIntro.setId("python-intro");
     pythonIntro.setSubject("PYTHON");
     pythonIntro.setTitle("Python Intro & Syntax");
     pythonIntro.setContent("<h1>Python Introduction</h1><p>Python is a popular programming language created by Guido van Rossum, and released in 1991.</p><p>It is used for web development (server-side), software development, mathematics, and system scripting.</p><h3>Python Indentation:</h3><p>Python uses <b>indentation</b> to indicate a block of code (unlike curly braces <code>{}</code> in other languages).</p>");
     pythonIntro.setDefaultHtml("print(\\\"Hello, World!\\\")");
     pythonIntro.setDefaultCss(".code-block { background: #f3f4f6; padding: 15px; border-left: 4px solid #3572A5; }");
     pythonIntro.setDefaultJs("");
     repository.save(pythonIntro);

     // =========================================================================
     // 5. SQL COMPLETE NOTES
     // =========================================================================
     Tutorial sqlIntro = new Tutorial();
     sqlIntro.setId("sql-intro");
     sqlIntro.setSubject("SQL");
     sqlIntro.setTitle("SQL Select Statement");
     sqlIntro.setContent("<h1>SQL SELECT Statement</h1><p>SQL stands for <b>Structured Query Language</b>. It lets you access and manipulate databases.</p><p>The <code>SELECT</code> statement is used to select data from a database. The data returned is stored in a result table, called the result-set.</p><p><code>SELECT column1, column2 FROM table_name;</code></p>");
     sqlIntro.setDefaultHtml("create table student;\nselect * from student;");
     sqlIntro.setDefaultCss("");
     sqlIntro.setDefaultJs("");
     repository.save(sqlIntro);

     // =========================================================================
     // 6. JAVA COMPLETE NOTES
     // =========================================================================
     Tutorial javaIntro = new Tutorial();
     javaIntro.setId("java-intro");
     javaIntro.setSubject("JAVA");
     javaIntro.setTitle("Java OOPs Concepts");
     javaIntro.setContent("<h1>Java Introduction</h1><p>Java is a high-level, class-based, object-oriented programming language designed to have as few implementation dependencies as possible.</p><p>It is based on the principle of <b>WORA</b> (<i>Write Once, Run Anywhere</i>), meaning compiled Java code can run on all platforms that support Java without the need for recompilation.</p>");
     javaIntro.setDefaultHtml("\npublic class Main {\n  public static void main(String[] args) {\n    System.out.println(\"Hello Java\");\n  }\n}\n");
     javaIntro.setDefaultCss("");
     javaIntro.setDefaultJs("");
     repository.save(javaIntro);

     // =========================================================================
     // 7. C++ COMPLETE NOTES
     // =========================================================================
     Tutorial cppIntro = new Tutorial();
     cppIntro.setId("cpp-intro");
     cppIntro.setSubject("C++");
     cppIntro.setTitle("C++ Basic Structure");
     cppIntro.setContent("<h1>C++ Introduction</h1><p>C++ is a cross-platform language that can be used to create high-performance applications. It was developed by Bjarne Stroustrup as an extension to the C language.</p><p>C++ gives programmers a high level of control over system resources and memory.</p>");
     cppIntro.setDefaultHtml("#include iostream\nusing namespace std;\n\nint main() {\n  cout  \"Hello C++\";\n  return 0;\n}\n ");
//     cppIntro.setDefaultCss(".cpp-card { background: #f8fafc; border: 1px solid #e2e8f0; padding: 12px; color: #0f172a; }");
//     cppIntro.setDefaultJs("");
     repository.save(cppIntro);

     // =========================================================================
     // 8. PHP COMPLETE NOTES
     // =========================================================================
     Tutorial phpIntro = new Tutorial();
     phpIntro.setId("php-intro");
     phpIntro.setSubject("PHP");
     phpIntro.setTitle("PHP Server Scripting");
     phpIntro.setContent("<h1>PHP Introduction</h1><p>PHP is an acronym for \"PHP: Hypertext Preprocessor\". It is a widely-used, open source scripting language that executes on the server.</p><p>PHP files can contain text, HTML, CSS, JavaScript, and PHP code. PHP code is executed on the server, and the result is returned to the browser as plain HTML.</p>");
     phpIntro.setDefaultHtml("<!-- PHP block mimics final safe output -->\n<div class='php-output'>\n  <h3>Rendered Output From Server:</h3>\n  <p>Today is: <span id='date-box'>Loading via emulation...</span></p>\n</div>");
     phpIntro.setDefaultCss(".php-output { background: #f5f3ff; border: 2px dashed #7c3aed; padding: 15px; }");
     phpIntro.setDefaultJs("document.getSelection;\ndocument.getElementById('date-box').innerHTML = new Date().toDateString();");
     repository.save(phpIntro);

     // =========================================================================
     // 9. BOOTSTRAP COMPLETE NOTES
     // =========================================================================
     Tutorial bsIntro = new Tutorial();
     bsIntro.setId("bootstrap-intro");
     bsIntro.setSubject("BOOTSTRAP");
     bsIntro.setTitle("Bootstrap Grid System");
     bsIntro.setContent("<h1>Bootstrap Framework</h1><p>Bootstrap is the most popular HTML, CSS, and JavaScript framework for developing responsive, mobile-first websites.</p><p>It uses a powerful **12-column grid system** built with Flexbox to create complex responsive structures easily.</p>");
     // Dynamic CDN simulation inside the sandbox editor for direct bootstrap check!
     bsIntro.setDefaultHtml("<!-- Link Bootstrap CDN manually inside sandbox to see magical components -->\n<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'>\n\n<div class='container mt-3'>\n  <div class='alert alert-success'>\n    <strong>Success!</strong> Bootstrap CSS Engine is working perfectly in our Clone Editor!\n  </div>\n  <button class='btn btn-primary shadow-sm'>Bootstrap Styled Button</button>\n</div>");
     bsIntro.setDefaultCss("");
     bsIntro.setDefaultJs("");
     repository.save(bsIntro);

     // =========================================================================
     // 10. REACT COMPLETE NOTES
     // =========================================================================
     Tutorial reactIntro = new Tutorial();
     reactIntro.setId("react-intro");
     reactIntro.setSubject("REACT");
     reactIntro.setTitle("React Components & JSX");
     reactIntro.setContent("<h1>React Framework</h1><p>React is a JavaScript library created by Facebook for building fast, interactive user interfaces.</p><p>It breaks the UI down into modular, reusable building blocks called <b>Components</b> and uses **JSX** (JavaScript XML) to write HTML directly inside JS code.</p>");
     reactIntro.setDefaultHtml("<div id='react-root'></div>\n\n<!-- Emulating a React State Component with reactive Vanilla Counter -->\n<div class='react-component'>\n  <h4>React Functional Component Simulation</h4>\n  <p>Count: <span id='count-val'>0</span></p>\n  <button onclick='increment()'>Increment state</button>\n</div>");
     reactIntro.setDefaultCss(".react-component { border: 2px solid #61dafb; border-radius: 8px; padding: 20px; background: #20232a; color: white; }\nbutton { background: #61dafb; color: black; border: none; padding: 5px 15px; font-weight: bold; border-radius: 4px; cursor: pointer; }");
     reactIntro.setDefaultJs("let count = 0;\nfunction increment() {\n  count++;\n  document.getElementById('count-val').innerText = count;\n}");
     repository.save(reactIntro);

        System.out.println(">>> 🚀 Database successfully seeded with COMPLETE High-Quality HTML, CSS, & JS notes!");
    }
}