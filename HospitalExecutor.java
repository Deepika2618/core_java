class HospitalExecutor{
	
	public static void main(String[] h){
		
		String ajaySpecializations[] = {"Diabetology","Endocronology"};
		String snehaSpecializations[] = {"general medicine", "dermatologist"};
		String arunSpecializations[] = {"Gynacologist","surgeon"};
		
		Hospital hospital = new Hospital();
		
		Doctor doctor = new Doctor();
		doctor.docId = 1;
		doctor.docName = "Dr.Ajay";
		doctor.designation = "chairman";
		doctor.experience = "20 years";
		doctor.fees = 1500;
		doctor.specializations = ajaySpecializations;
		
		boolean added = hospital.createDoctor(doctor);
		System.out.println(added);
		
		Doctor doctorOne = new Doctor();
		doctorOne.docId = 2;
		doctorOne.docName = "Dr. Sneha";
		doctorOne.designation = "Assistent";
		doctorOne.experience = "10 years";
		doctorOne.fees = 700;
		doctorOne.specializations = snehaSpecializations;
		
		boolean added1 = hospital.createDoctor(doctorOne);
		System.out.println(added1);
		
		Doctor doctorTwo = new Doctor();
		doctorTwo.docId = 3;
		doctorTwo.docName = "Arun";
		doctorTwo.designation = "Manager";
		doctorTwo.experience = "6 years";
		doctorTwo.fees = 2000;
		doctorTwo.specializations = arunSpecializations;
		
		boolean added2 = hospital.createDoctor(doctorTwo);
		System.out.println(added2);
		
		hospital.getDoctors();
		
	}
}
