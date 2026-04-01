class PodcastExecutor {
    public static void main(String[] args) {
           
		   Podcast pod1 = new Podcast();
pod1.podcastId=1;
pod1.podcastName="TechTalk India";
pod1.host="Rahul Sharma";
pod1.category="Tech";
pod1.episodes=15;

Guest gu1=new Guest();
gu1.guestId=901;
gu1.guestName="Ankit Verma";
gu1.profession="Entrepreneur";
gu1.topic="Startup Growth";
gu1.rating="2/5";

pod1.guest=gu1;
pod1.getPodcastDetails();


Podcast pod2 = new Podcast();
pod2.podcastId=2;
pod2.podcastName="Business Insights";
pod2.host="Neha Kapoor";
pod2.category="Business";
pod2.episodes=20;

Guest gu2=new Guest();
gu2.guestId=902;
gu2.guestName="Priya Nair";
gu2.profession="Developer";
gu2.topic="FinTech Trends";
gu2.rating="3/5";

pod2.guest=gu2;
pod2.getPodcastDetails();


Podcast pod3 = new Podcast();
pod3.podcastId=3;
pod3.podcastName="Healthy Living";
pod3.host="Dr. Meera";
pod3.category="Health";
pod3.episodes=25;

Guest gu3=new Guest();
gu3.guestId=903;
gu3.guestName="Dr. Arjun";
gu3.profession="Doctor";
gu3.topic="Mental Wellness";
gu3.rating="4/5";

pod3.guest=gu3;
pod3.getPodcastDetails();


Podcast pod4 = new Podcast();
pod4.podcastId=4;
pod4.podcastName="Comedy Nights";
pod4.host="Rohit Shetty";
pod4.category="Comedy";
pod4.episodes=30;

Guest gu4=new Guest();
gu4.guestId=904;
gu4.guestName="Kapil Sharma";
gu4.profession="Artist";
gu4.topic="Standup Journey";
gu4.rating="5/5";

pod4.guest=gu4;
pod4.getPodcastDetails();


Podcast pod5 = new Podcast();
pod5.podcastId=5;
pod5.podcastName="Learn Daily";
pod5.host="Suresh Kumar";
pod5.category="Education";
pod5.episodes=35;

Guest gu5=new Guest();
gu5.guestId=905;
gu5.guestName="Dr. Ramesh";
gu5.profession="Scientist";
gu5.topic="Space Research";
gu5.rating="1/5";

pod5.guest=gu5;
pod5.getPodcastDetails();


Podcast pod6 = new Podcast();
pod6.podcastId=6;
pod6.podcastName="Future Tech";
pod6.host="Ananya Rao";
pod6.category="Tech";
pod6.episodes=40;

Guest gu6=new Guest();
gu6.guestId=906;
gu6.guestName="Kiran Raj";
gu6.profession="Entrepreneur";
gu6.topic="AI Revolution";
gu6.rating="2/5";

pod6.guest=gu6;
pod6.getPodcastDetails();


Podcast pod7 = new Podcast();
pod7.podcastId=7;
pod7.podcastName="Startup Stories";
pod7.host="Amit Jain";
pod7.category="Business";
pod7.episodes=45;

Guest gu7=new Guest();
gu7.guestId=907;
gu7.guestName="Vikram Patel";
gu7.profession="Developer";
gu7.topic="App Development";
gu7.rating="3/5";

pod7.guest=gu7;
pod7.getPodcastDetails();


Podcast pod8 = new Podcast();
pod8.podcastId=8;
pod8.podcastName="Fitness First";
pod8.host="Riya Singh";
pod8.category="Health";
pod8.episodes=50;

Guest gu8=new Guest();
gu8.guestId=908;
gu8.guestName="Sunil Shetty";
gu8.profession="Doctor";
gu8.topic="Workout Tips";
gu8.rating="4/5";

pod8.guest=gu8;
pod8.getPodcastDetails();


Podcast pod9 = new Podcast();
pod9.podcastId=9;
pod9.podcastName="Laugh Out Loud";
pod9.host="Johnny Lever";
pod9.category="Comedy";
pod9.episodes=55;

Guest gu9=new Guest();
gu9.guestId=909;
gu9.guestName="Rajpal Yadav";
gu9.profession="Artist";
gu9.topic="Comedy Acting";
gu9.rating="5/5";

pod9.guest=gu9;
pod9.getPodcastDetails();


Podcast pod10 = new Podcast();
pod10.podcastId=10;
pod10.podcastName="Knowledge Hub";
pod10.host="Deepika Sharma";
pod10.category="Education";
pod10.episodes=60;

Guest gu10=new Guest();
gu10.guestId=910;
gu10.guestName="ISRO Scientist";
gu10.profession="Scientist";
gu10.topic="Mars Mission";
gu10.rating="1/5";

pod10.guest=gu10;
pod10.getPodcastDetails();


Podcast pod11 = new Podcast();
pod11.podcastId=11;
pod11.podcastName="Code World";
pod11.host="Ravi Teja";
pod11.category="Tech";
pod11.episodes=65;

Guest gu11=new Guest();
gu11.guestId=911;
gu11.guestName="Manoj Kumar";
gu11.profession="Entrepreneur";
gu11.topic="Cloud Computing";
gu11.rating="2/5";

pod11.guest=gu11;
pod11.getPodcastDetails();


Podcast pod12 = new Podcast();
pod12.podcastId=12;
pod12.podcastName="Corporate Talks";
pod12.host="Kavya Reddy";
pod12.category="Business";
pod12.episodes=70;

Guest gu12=new Guest();
gu12.guestId=912;
gu12.guestName="Rohit Agarwal";
gu12.profession="Developer";
gu12.topic="Corporate Growth";
gu12.rating="3/5";

pod12.guest=gu12;
pod12.getPodcastDetails();


Podcast pod13 = new Podcast();
pod13.podcastId=13;
pod13.podcastName="Health Matters";
pod13.host="Dr. Vinay";
pod13.category="Health";
pod13.episodes=75;

Guest gu13=new Guest();
gu13.guestId=913;
gu13.guestName="Dr. Sneha";
gu13.profession="Doctor";
gu13.topic="Diet Plans";
gu13.rating="4/5";

pod13.guest=gu13;
pod13.getPodcastDetails();


Podcast pod14 = new Podcast();
pod14.podcastId=14;
pod14.podcastName="Fun Time";
pod14.host="Ali Asgar";
pod14.category="Comedy";
pod14.episodes=80;

Guest gu14=new Guest();
gu14.guestId=914;
gu14.guestName="Sunil Grover";
gu14.profession="Artist";
gu14.topic="Comedy Shows";
gu14.rating="5/5";

pod14.guest=gu14;
pod14.getPodcastDetails();


Podcast pod15 = new Podcast();
pod15.podcastId=15;
pod15.podcastName="Edu Talks";
pod15.host="Sanjay Sir";
pod15.category="Education";
pod15.episodes=85;

Guest gu15=new Guest();
gu15.guestId=915;
gu15.guestName="Dr. Kalam Team";
gu15.profession="Scientist";
gu15.topic="Innovation";
gu15.rating="1/5";

pod15.guest=gu15;
pod15.getPodcastDetails();

Podcast pod16 = new Podcast();
pod16.podcastId=16;
pod16.podcastName="AI Future Talks";
pod16.host="Nikhil Verma";
pod16.category="Tech";
pod16.episodes=90;

Guest gu16=new Guest();
gu16.guestId=916;
gu16.guestName="Siddharth Jain";
gu16.profession="Entrepreneur";
gu16.topic="Machine Learning";
gu16.rating="2/5";

pod16.guest=gu16;
pod16.getPodcastDetails();


Podcast pod17 = new Podcast();
pod17.podcastId=17;
pod17.podcastName="Market Leaders";
pod17.host="Pooja Mehta";
pod17.category="Business";
pod17.episodes=95;

Guest gu17=new Guest();
gu17.guestId=917;
gu17.guestName="Arvind Gupta";
gu17.profession="Developer";
gu17.topic="Stock Market";
gu17.rating="3/5";

pod17.guest=gu17;
pod17.getPodcastDetails();


Podcast pod18 = new Podcast();
pod18.podcastId=18;
pod18.podcastName="Wellness Guide";
pod18.host="Dr. Ritu";
pod18.category="Health";
pod18.episodes=100;

Guest gu18=new Guest();
gu18.guestId=918;
gu18.guestName="Dr. Kunal";
gu18.profession="Doctor";
gu18.topic="Heart Care";
gu18.rating="4/5";

pod18.guest=gu18;
pod18.getPodcastDetails();


Podcast pod19 = new Podcast();
pod19.podcastId=19;
pod19.podcastName="Comedy Junction";
pod19.host="Krushna Abhishek";
pod19.category="Comedy";
pod19.episodes=105;

Guest gu19=new Guest();
gu19.guestId=919;
gu19.guestName="Bharti Singh";
gu19.profession="Artist";
gu19.topic="Comedy Life";
gu19.rating="5/5";

pod19.guest=gu19;
pod19.getPodcastDetails();


Podcast pod20 = new Podcast();
pod20.podcastId=20;
pod20.podcastName="Smart Learning";
pod20.host="Rakesh Sir";
pod20.category="Education";
pod20.episodes=110;

Guest gu20=new Guest();
gu20.guestId=920;
gu20.guestName="Dr. Shankar";
gu20.profession="Scientist";
gu20.topic="Physics Concepts";
gu20.rating="1/5";

pod20.guest=gu20;
pod20.getPodcastDetails();


Podcast pod21 = new Podcast();
pod21.podcastId=21;
pod21.podcastName="Digital World";
pod21.host="Sneha Iyer";
pod21.category="Tech";
pod21.episodes=115;

Guest gu21=new Guest();
gu21.guestId=921;
gu21.guestName="Aditya Rao";
gu21.profession="Entrepreneur";
gu21.topic="Cyber Security";
gu21.rating="2/5";

pod21.guest=gu21;
pod21.getPodcastDetails();


Podcast pod22 = new Podcast();
pod22.podcastId=22;
pod22.podcastName="Business Minds";
pod22.host="Karan Malhotra";
pod22.category="Business";
pod22.episodes=120;

Guest gu22=new Guest();
gu22.guestId=922;
gu22.guestName="Naveen Reddy";
gu22.profession="Developer";
gu22.topic="Startup Funding";
gu22.rating="3/5";

pod22.guest=gu22;
pod22.getPodcastDetails();


Podcast pod23 = new Podcast();
pod23.podcastId=23;
pod23.podcastName="Healthy Habits";
pod23.host="Dr. Asha";
pod23.category="Health";
pod23.episodes=125;

Guest gu23=new Guest();
gu23.guestId=923;
gu23.guestName="Dr. Rohit";
gu23.profession="Doctor";
gu23.topic="Yoga Benefits";
gu23.rating="4/5";

pod23.guest=gu23;
pod23.getPodcastDetails();


Podcast pod24 = new Podcast();
pod24.podcastId=24;
pod24.podcastName="Fun Factory";
pod24.host="Sugandha Mishra";
pod24.category="Comedy";
pod24.episodes=130;

Guest gu24=new Guest();
gu24.guestId=924;
gu24.guestName="Gaurav Gera";
gu24.profession="Artist";
gu24.topic="Mimicry";
gu24.rating="5/5";

pod24.guest=gu24;
pod24.getPodcastDetails();


Podcast pod25 = new Podcast();
pod25.podcastId=25;
pod25.podcastName="Knowledge Boost";
pod25.host="Anil Sir";
pod25.category="Education";
pod25.episodes=135;

Guest gu25=new Guest();
gu25.guestId=925;
gu25.guestName="Dr. Mehta";
gu25.profession="Scientist";
gu25.topic="Biology Research";
gu25.rating="1/5";

pod25.guest=gu25;
pod25.getPodcastDetails();


Podcast pod26 = new Podcast();
pod26.podcastId=26;
pod26.podcastName="Tech Titans";
pod26.host="Varun Shah";
pod26.category="Tech";
pod26.episodes=140;

Guest gu26=new Guest();
gu26.guestId=926;
gu26.guestName="Ritesh Agarwal";
gu26.profession="Entrepreneur";
gu26.topic="Startup Success";
gu26.rating="2/5";

pod26.guest=gu26;
pod26.getPodcastDetails();


Podcast pod27 = new Podcast();
pod27.podcastId=27;
pod27.podcastName="Corporate Stories";
pod27.host="Divya Nair";
pod27.category="Business";
pod27.episodes=145;

Guest gu27=new Guest();
gu27.guestId=927;
gu27.guestName="Sanjay Gupta";
gu27.profession="Developer";
gu27.topic="Leadership Skills";
gu27.rating="3/5";

pod27.guest=gu27;
pod27.getPodcastDetails();


Podcast pod28 = new Podcast();
pod28.podcastId=28;
pod28.podcastName="Fit & Fine";
pod28.host="Dr. Kiran";
pod28.category="Health";
pod28.episodes=150;

Guest gu28=new Guest();
gu28.guestId=928;
gu28.guestName="Dr. Pooja";
gu28.profession="Doctor";
gu28.topic="Nutrition Tips";
gu28.rating="4/5";

pod28.guest=gu28;
pod28.getPodcastDetails();


Podcast pod29 = new Podcast();
pod29.podcastId=29;
pod29.podcastName="Comedy Adda";
pod29.host="Harsh Gujral";
pod29.category="Comedy";
pod29.episodes=155;

Guest gu29=new Guest();
gu29.guestId=929;
gu29.guestName="Zakir Khan";
gu29.profession="Artist";
gu29.topic="Standup Comedy";
gu29.rating="5/5";

pod29.guest=gu29;
pod29.getPodcastDetails();
}
}