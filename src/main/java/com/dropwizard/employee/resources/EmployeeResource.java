package com.dropwizard.employee.resources;

import com.dropwizard.employee.auth.User;
import com.dropwizard.employee.core.Employee;
import com.dropwizard.employee.db.EmployeeDAO;
import io.dropwizard.hibernate.UnitOfWork;

import javax.annotation.security.RolesAllowed;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * Created by mchougule on 1/16/2017.
 */
@Path("/employee")
@Produces(MediaType.APPLICATION_JSON)
public class EmployeeResource {

    private final EmployeeDAO employeeDAO;

    public EmployeeResource(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @POST
    @UnitOfWork
    @RolesAllowed(User.ROLE_WRITER)
    public Employee createEmployee(Employee employee) {
        return employeeDAO.create(employee);
    }

    // Mustache view endpoint, disabled until an EmployeeView class exists:
//    @GET
//    @Path("/view_mustache")
//    @UnitOfWork
//    @Produces(MediaType.TEXT_HTML)
//    public EmployeeView getPersonViewMustache(@PathParam("personId") LongParam personId) {
//        return new EmployeeView(EmployeeView.Template.MUSTACHE, findSafely(personId.get()));
//    }

    @GET
    @UnitOfWork
    @RolesAllowed({User.ROLE_READER, User.ROLE_WRITER})
    public List<Employee> listEmployee() {
        return employeeDAO.findAll();
    }
}
