package app.components;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

public class DeptViewTag extends SimpleTagSupport {

    private String deptVar;                     
    private List<DeptEntity> deptSource;       

    public void setDeptVar(String deptVar) {
        this.deptVar = deptVar;
    }

    public void setDeptSource(List<DeptEntity> deptSource) {
        this.deptSource = deptSource;
    }

    @Override
    public void doTag() throws JspException, IOException {
        var context = super.getJspContext();
        var body = super.getJspBody();

        for (var deptval : deptSource) {
            context.setAttribute(deptVar, deptval);   
            body.invoke(null);                       
        }
    }
}
