<link rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

<div class="container mt-4">
    <h2 class="text-center mb-4">Add Employee</h2>

    <form:form action="save" modelAttribute="employee" class="card p-4">

        <div class="mb-3">
            <label class="form-label">Name</label>
            <form:input path="name" class="form-control"/>
            <form:errors path="name" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Department</label>
            <form:input path="department" class="form-control"/>
            <form:errors path="department" cssClass="text-danger"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Salary</label>
            <form:input path="salary" class="form-control"/>
            <form:errors path="salary" cssClass="text-danger"/>
        </div>

        <button class="btn btn-success">Save</button>
        <a href="list" class="btn btn-secondary">Back</a>

    </form:form>
</div>
