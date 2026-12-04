package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Patientmodel;

public class PatientServices {

String insert ="insert into patienttable(patientname,age,phoneno,"
		+ "problem,doctorname,timing) value(?,?,?,?,?,?)";	
Dbconnection dbconnection= new Dbconnection();
Connection conn= dbconnection.dbconnection();
public String Addappointment(Patientmodel patientmodel) {
	String response=null;
	try {
		PreparedStatement ps= conn.prepareStatement(insert);
		ps.setString(1, patientmodel.getPatientname());
		ps.setByte(2, patientmodel.getAge());
		ps.setLong(3,patientmodel.getPhoneno());
		ps.setString(4, patientmodel.getProblem());
		ps.setString(5, patientmodel.getDoctorname());
		ps.setString(6, patientmodel.getTiming());
		int row=ps.executeUpdate();
		if(row==1) {
			System.out.println("Appointment is added");
			response="Appointment is added";
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		response=e.getMessage();
	}
	return response;
}
}
