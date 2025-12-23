package app.components;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

public class EmployeeViewTag  extends SimpleTagSupport{
    private String empVar;
    private List<EmployeeEntity>empSource;

    public void setEmpVar(String empVar) {
        this.empVar = empVar;
    }
    public void setEmpSource(List<EmployeeEntity> empSource) {
        this.empSource = empSource;
    }

    @Override
    public void doTag()throws JspException, IOException {
        var context = super.getJspContext();
        var body = super.getJspBody();

        for(var empval: empSource){
            context.setAttribute(empVar, empval);
            body.invoke(null);
        }
    }

    
    
}
