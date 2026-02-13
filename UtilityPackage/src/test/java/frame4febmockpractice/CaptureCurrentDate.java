package frame4febmockpractice;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class CaptureCurrentDate {

	public static void main(String[] args) {
		
		Date d=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		sim.format(d);
		//System.out.println(s);
		
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 33);
		
		String datareq=sim.format(cal.getTime());
		System.out.println(datareq);
	}
}
