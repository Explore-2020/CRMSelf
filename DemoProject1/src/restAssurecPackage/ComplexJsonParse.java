package restAssurecPackage;

import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		

		JsonPath js = new JsonPath(payload.CoursePrice());
		
		//No of courses return by API
		int no_of_courses = js.getInt("courses.size()");
		System.out.println(no_of_courses);
		
		//Print Purchase Amount
		double purchase_amt = js.getDouble("dashboard.purchaseAmount");
		System.out.println(purchase_amt);
		
		//Print Title of first course
		String firsttitle_course = js.getString("courses[0].title");
		System.out.println(firsttitle_course);
		
		//Print all courses title and prices
		for(int i =0 ; i < no_of_courses ; i++)
		{
			System.out.println(i+" Title of course : "+js.getString("courses["+i+"].title"));
			System.out.println(i+" Price of course : "+js.getInt("courses["+i+"].price"))	;
			
		}
		
		//Print no of copies sold by RPA course
		
		for(int i =0 ; i < no_of_courses ; i++)
		{
			if(js.getString("courses["+i+"].title").equalsIgnoreCase("RPA"))
			{
				System.out.println("Title "+js.getString("courses["+i+"].title"));
				System.out.println("Copies "+js.getInt("courses["+i+"].copies"));
			break;
			}
		}
		
		int sum = 0;
		
		//All courses price * copies summation equal to purchase amount
		for(int i =0 ; i < no_of_courses ; i++)
		{
			double value = (js.getInt("courses["+i+"].price"))*(js.getInt("courses["+i+"].copies"));
			sum += value;
			System.out.println(sum);
			if(sum == js.getInt("dashboard.purchaseAmount")) {
				System.out.println("Purchase amount matched");
			}
		}
		
	}

}
