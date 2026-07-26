package learn.springboot.repository;

import learn.springboot.model.Student;

import java.sql.*;

public class StudentRepository {
  private final String url = "jdbc:mysql://localhost:3306/mydb";
  private final String username = "user";
  private final String password = "password";

  public void createStudent(Student student) {

    String sql = "INSERT into student (name, age, email) VALUES (?, ?, ?)";

    try(
        Connection connection = DriverManager.getConnection(url, username, password);
        PreparedStatement statement = connection.prepareStatement(sql);
        ){
      System.out.println("Connected to MySQL database!");

      statement.setString(1, student.getName());
      statement.setInt(2, student.getAge());
      statement.setString(3, student.getEmail());

      int res = statement.executeUpdate();

      if(res==1){
        System.out.println("Data inserted successfully!");
      } else {
        System.out.println("Failed to insert data!");
      }

      connection.close();
    } catch (SQLException e) {
      System.out.println("Connection failed!");
      e.printStackTrace();
    }
  }

  public void updateStudent(int id, Student student) {
    String sql = "UPDATE student SET name=?, age=?, email=? WHERE id=?";
    try(
        Connection connection = DriverManager.getConnection(url, username, password);
        PreparedStatement statement = connection.prepareStatement(sql);
        ) {
      statement.setString(1, student.getName());
      statement.setInt(2, student.getAge());
      statement.setString(3, student.getEmail());
      statement.setInt(4, id);

      int res = statement.executeUpdate();
      if(res==1){
        System.out.println("Data updated successfully!");
      } else {
        System.out.println("Failed to update data!");
      }
      connection.close();
    } catch (SQLException e) {
      System.out.println("Connection failed!");
      e.printStackTrace();
    }
  }

  public void deleteStudent(int id) {
    String sql = "DELETE FROM student WHERE id=?";
    try(
        Connection connection = DriverManager.getConnection(url, username, password);
        PreparedStatement statement = connection.prepareStatement(sql);
        ) {
      statement.setInt(1, id);
      int res = statement.executeUpdate();
      if(res==1){
        System.out.println("Data deleted successfully!");
      } else {
        System.out.println("Failed to delete data!");
      }
      connection.close();
    } catch (SQLException e) {
      System.out.println("Connection failed!");
      e.printStackTrace();
    }
  }

  public void getStudentById(int id) {
    try(
        Connection connection = DriverManager.getConnection(url, username, password);
        PreparedStatement statement = connection.prepareStatement("SELECT id, name, age, email FROM student WHERE id=?");
        ) {
      statement.setInt(1, id);
      try (ResultSet res = statement.executeQuery()) {
        res.next();
        Student student = mapToStudent(res);
        System.out.println(student);
      }
    } catch (SQLException e) {
      System.out.println("Connection failed!");
      e.printStackTrace();
    }
  }

  public void getAllStudent() {
    String query = "SELECT id, name, age, email FROM student";
    try (
        Connection connection = DriverManager.getConnection(url, username, password);
        Statement statement = connection.createStatement();
        ResultSet res = statement.executeQuery(query);
    ) {
      while (res.next()) {
        Student student = mapToStudent(res);
        System.out.println(student);
      }
    } catch (SQLException e) {
      System.out.println("Connection failed!");
      e.printStackTrace();
    }
  }

  public void completeCRUD() {
    try {
      Connection connection = DriverManager.getConnection(url, username, password);
      Statement statement = connection.createStatement();

      String query = "SELECT id, name, age, email FROM student";

      boolean result = statement.execute(query);
      if(result==true){
        ResultSet rs = statement.getResultSet();
        while(rs.next()){
          Student student = mapToStudent(rs);
          System.out.println(student);
        }
      } else {
        int updateCount = statement.getUpdateCount();
        System.out.println("Number of rows affected: " + updateCount);
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private Student mapToStudent(ResultSet res) throws SQLException {
    Student student = new Student();
    student.setId(res.getLong("id"));
    student.setName(res.getString("name"));
    student.setAge(res.getInt("age"));
    student.setEmail(res.getString("email"));
    return student;
  }
}
