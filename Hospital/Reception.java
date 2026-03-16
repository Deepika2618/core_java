class Reception{
public static void book(String patientName,String symptom,String email,Long number){
Hospital.bookAppointment(patientName,symptom,email,number);
}
 }