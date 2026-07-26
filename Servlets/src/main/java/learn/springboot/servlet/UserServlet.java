package learn.springboot.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import learn.springboot.model.User;
import learn.springboot.service.UserService;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {
  private UserService userService;

  public UserServlet() {
    this.userService = new UserService();
  }

  @Override
  public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    String idParam = request.getParameter("id");
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String mobile = request.getParameter("mobile");

    if (idParam == null || name == null || email == null || mobile == null) {
      response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
      response.setContentType("application/json");
      response.getWriter().write("{\"message\": \"Missing required parameters\"}");
      return;
    }

    Integer id;
    try {
      id = Integer.valueOf(idParam);
    } catch (NumberFormatException ex) {
      response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
      response.setContentType("application/json");
      response.getWriter().write("{\"message\": \"Invalid id parameter\"}");
      return;
    }

    User user = new User(name, email, id, mobile);
    User createdUser = userService.createUser(user);
    response.setStatus(HttpServletResponse.SC_CREATED);
    response.setContentType("application/json");
    response.getWriter().write("{\"message\": \"User created successfully\", \"user\": {\"id\": " + createdUser.getId() + ", \"name\": \"" + createdUser.getName() + "\", \"email\": \"" + createdUser.getEmail() + "\", \"mobile\": \"" + createdUser.getMobile() + "\"}}");
  }

  @Override
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
    String idParam = request.getParameter("id");

    if (idParam == null) {
      List<User> users = userService.getAllUsers();
      response.setStatus(HttpServletResponse.SC_OK);
      response.setContentType("application/json");
      response.getWriter().write(usersToJson(users));
      return;
    }

    Integer id;
    try {
      id = Integer.valueOf(idParam);
    } catch (NumberFormatException ex) {
      response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
      response.setContentType("application/json");
      response.getWriter().write("{\"message\": \"Invalid id parameter\"}");
      return;
    }

    User user = userService.getUserById(id);

    if (user == null) {
      response.setStatus(HttpServletResponse.SC_NOT_FOUND);
      response.setContentType("application/json");
      response.getWriter().write("{\"message\": \"User not found\"}");
      return;
    }

    response.setStatus(HttpServletResponse.SC_OK);
    response.setContentType("application/json");
    response.getWriter().write(userToJson(user));
  }

  @Override
  public void doPut(HttpServletRequest request, HttpServletResponse response) {

  }

  @Override
  public void doDelete(HttpServletRequest request, HttpServletResponse response) {

  }

  private String userToJson(User user) {
    return "{\"id\": " + user.getId() + ", \"name\": \"" + user.getName() + "\", \"email\": \"" + user.getEmail() + "\", \"mobile\": \"" + user.getMobile() + "\"}";
  }

  private String usersToJson(List<User> users) {
    StringBuilder json = new StringBuilder("{\"users\": [");

    for (int i = 0; i < users.size(); i++) {
      if (i > 0) {
        json.append(",");
      }
      json.append(userToJson(users.get(i)));
    }

    json.append("]}");
    return json.toString();
  }
}
