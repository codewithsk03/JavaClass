import java.util.Scanner;
class Executionmodel
{
    public static void main(String[] args)
    {
        try (Scanner sc = new Scanner(System.in)) {
            double FinalCAMarks,PP_Attempt, Written, FirstOnline, Secondonline,ActualOnline, Attendance, PP_Eligibility, PP_Actual,AttMarks;
            double ETP_Viva, ETP_Written, ETP_Execution,ActualExecution, FinalETPMarks;
            PP_Attempt = sc.nextDouble();
        Written = sc.nextDouble();
        FirstOnline = sc.nextDouble();
        Secondonline = sc.nextDouble();
        Attendance = sc.nextDouble();
        ETP_Viva = sc.nextDouble();
        ETP_Written = sc.nextDouble();
        ETP_Execution = sc.nextDouble();
        ActualExecution = ((ETP_Viva + ETP_Written)<42 ? ((((ETP_Viva+ETP_Written)/70*100)*ETP_Execution)/100) :ETP_Execution);
        FinalETPMarks = (ActualExecution+ETP_Viva+ETP_Written)/100*45;
        System.out.print("FinalETPMarks out of 45: "+FinalETPMarks);
        ActualOnline = (FirstOnline>Secondonline)? FirstOnline: Secondonline;
        AttMarks = (Attendance>=90?5 : Attendance>=85?4 : Attendance>=80?3 : Attendance>=75?2: 0);
        PP_Eligibility = (PP_Attempt<60?0: ((PP_Attempt/120)*100*15)/100);
        PP_Actual = (((Written+ActualOnline)/60)*100*PP_Eligibility)/100;
            FinalCAMarks = AttMarks+PP_Actual+(Written/30*100*.20)+ (ActualOnline/30*100*.15);
            System.out.print("The CA marks out of 100 is: "+(FinalCAMarks+FinalETPMarks));
        }
    }
}