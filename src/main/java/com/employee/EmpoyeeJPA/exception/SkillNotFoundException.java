package com.employee.EmpoyeeJPA.exception;

public class SkillNotFoundException extends Exception{
    private String message;

    public SkillNotFoundException(String msg){
        super(msg);
        this.message=msg;
    }
}
