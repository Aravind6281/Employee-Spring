
<link rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
<%@ page isELIgnored="false" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="container mt-4">

    <h2 class="text-center mb-4">Employee List</h2>

    <div class="mb-3">
        <a href="add" class="btn btn-primary">Add Employee</a>
    </div>

    <table class="table table-bordered table-striped table-hover">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Dept</th>
                <th>Salary</th>
                <th>Actions</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="e" items="${list}">
                <tr>
                    <td>${e.id}</td>
                    <td>${e.name}</td>
                    <td>${e.department}</td>
                    <td>${e.salary}</td>
                    <td>
                        <a href="edit/${e.id}" class="btn btn-warning btn-sm">Edit</a>
                        <a href="delete/${e.id}"
                           onclick="return confirm('Delete this employee?');"
                           class="btn btn-danger btn-sm">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
