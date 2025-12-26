package testcases;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.BeforeClass;
import routes.Routes;
import utils.ConfigReader;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class BaseClass {

    ConfigReader configReader;

    RequestLoggingFilter requestLoggingFilter;
    ResponseLoggingFilter responseLoggingFilter;

    @BeforeClass
    public  void setUp() throws FileNotFoundException {
        RestAssured.baseURI = Routes.BASE_URL;
        configReader = new ConfigReader();

        //Set up for filters
        FileOutputStream file = new FileOutputStream(".\\logs\\test_logging.log");
        PrintStream log = new PrintStream(file,true);

        requestLoggingFilter =new RequestLoggingFilter(log);
        responseLoggingFilter = new ResponseLoggingFilter(log);

        RestAssured.filters(requestLoggingFilter,responseLoggingFilter);
    }
    // check list whether is in descending order
    public boolean isSortedDescending(List<Integer> list) {

        for (int i=0;i< list.size()-1;i++)
        {
            if(list.get(i)<list.get(i+1))
            {
                return false;
            }
        }
        return  true;
    }

    //Checked list is in ascending order
    public boolean isSortedAscending(List<Integer> list) {

        for (int i=0;i< list.size()-1;i++)
        {
            if(list.get(i)>list.get(i+1))
            {
                return false;
            }
        }
        return  true;
    }

    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public boolean validateCartDateWithInRange(List<String> cartDates,String startDate,String endDate){

        LocalDate start = LocalDate.parse(startDate,FORMATTER);
        LocalDate end = LocalDate.parse(endDate,FORMATTER);
        for(String dateTime: cartDates)
        {
            LocalDate cartDate = LocalDate.parse(dateTime.substring(0,10),FORMATTER);
            if(cartDate.isBefore(start) || cartDate.isAfter(end))
            {
                return false;
            }
        }
        return true;
    }
}
