<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>DevOps CI/CD Lab</title>
  <style>
    body { font-family: Arial, sans-serif; max-width: 720px; margin: 40px auto; line-height: 1.5; }
    input, select, button { padding: 8px; margin: 5px; }
    .panel { border: 1px solid #ccc; border-radius: 8px; padding: 20px; }
  </style>
</head>
<body>
  <h1>DevOps CI/CD Demonstration Application</h1>
  <p>Built with Maven, tested with JUnit 4, measured with JaCoCo, analysed by SonarQube and deployed to Tomcat.</p>
  <div class="panel">
    <h2>Integer Calculator</h2>
    <form action="calculate" method="get">
      <label>First number <input type="number" name="a" required></label><br>
      <label>Second number <input type="number" name="b" required></label><br>
      <label>Operation
        <select name="operation">
          <option value="add">Add</option>
          <option value="subtract">Subtract</option>
          <option value="multiply">Multiply</option>
        </select>
      </label><br>
      <button type="submit">Calculate</button>
    </form>
  </div>
  <p>Application context: <strong>/devops-webapp</strong></p>
</body>
</html>
