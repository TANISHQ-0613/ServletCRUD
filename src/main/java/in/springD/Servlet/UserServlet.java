
package in.springD.Servlet;

import in.springD.model.User;
import in.springD.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    public void doPost(HttpServletRequest Request,
                       HttpServletResponse Response) throws IOException {

        String idParam = Request.getParameter("id");
        String name = Request.getParameter("name");
        String email = Request.getParameter("email");
        String mobile = Request.getParameter("mobile");

        Response.setContentType("application/json");

        if (idParam == null || idParam.isEmpty() ||
                email == null || name == null || mobile == null) {

            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"Invalid user details\"}"
            );
            return;
        }

        Integer id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"Invalid user ID\"}"
            );
            return;
        }

        User user = new User(id, name, email, mobile);

        User createdUser = userService.createUser(user);

        Response.setStatus(201);
        Response.getWriter().write(
                "{\"message\":\"User added successfully\"}"
        );
    }

    @Override
    public void doGet(HttpServletRequest Request,
                      HttpServletResponse Response) throws IOException {

        String idParam = Request.getParameter("id");

        Response.setContentType("application/json");

        // Get all users
        if (idParam == null) {

            List<User> users = userService.getAllUsers();

            Response.setStatus(200);
            Response.getWriter().write(userToJson(users));

            return;
        }

        // Get user by ID
        Integer id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {

            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"Invalid user ID\"}"
            );
            return;
        }

        User userResp = userService.getUserById(id);

        if (userResp == null) {

            Response.setStatus(404);
            Response.getWriter().write(
                    "{\"message\":\"User not found\"}"
            );
            return;
        }

        Response.setStatus(200);
        Response.getWriter().write(userToJson(userResp));
    }

    @Override
    public void doPut(HttpServletRequest Request,
                      HttpServletResponse Response) throws IOException {

        Response.setContentType("application/json");

        String idParam = Request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"User ID is required\"}"
            );
            return;
        }

        Integer id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"Invalid user ID\"}"
            );
            return;
        }

        User existingUser = userService.getUserById(id);

        if (existingUser == null) {
            Response.setStatus(404);
            Response.getWriter().write(
                    "{\"message\":\"User not found\"}"
            );
            return;
        }

        String name = Request.getParameter("name");
        String email = Request.getParameter("email");
        String mobile = Request.getParameter("mobile");

        if (name == null || email == null || mobile == null) {
            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"Invalid user details\"}"
            );
            return;
        }

        User updatedUser = new User(id, name, email, mobile);

        userService.updateUser(updatedUser);

        Response.setStatus(200);
        Response.getWriter().write(
                userToJson(updatedUser)
        );
    }

    @Override
    public void doDelete(HttpServletRequest Request,
                         HttpServletResponse Response) throws IOException {

        Response.setContentType("application/json");

        String idParam = Request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"User ID is required\"}"
            );
            return;
        }

        Integer id;

        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            Response.setStatus(400);
            Response.getWriter().write(
                    "{\"message\":\"Invalid user ID\"}"
            );
            return;
        }

        User userResp = userService.getUserById(id);

        if (userResp == null) {
            Response.setStatus(404);
            Response.getWriter().write(
                    "{\"message\":\"User not found\"}"
            );
            return;
        }

        userService.deleteUser(id);

        Response.setStatus(200);
        Response.getWriter().write(
                "{\"message\":\"User deleted successfully\"}"
        );
    }

    // Convert single user into JSON
    private String userToJson(User user) {

        return "{" +
                "\"id\":" + user.getId() + "," +
                "\"name\":\"" + user.getName() + "\"," +
                "\"email\":\"" + user.getEmail() + "\"," +
                "\"mobile\":\"" + user.getMobile() + "\"" +
                "}";
    }

    // Convert list of users into JSON
    private String userToJson(List<User> users) {

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("[");

        for (int i = 0; i < users.size(); i++) {

            stringBuilder.append(userToJson(users.get(i)));

            if (i < users.size() - 1) {
                stringBuilder.append(",");
            }
        }

        stringBuilder.append("]");

        return stringBuilder.toString();
    }
}
