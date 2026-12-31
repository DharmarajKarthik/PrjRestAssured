import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class XMLParsing {
     @Test (priority=1)
    void XMLReponseTest()
    {
    System.out.println("#=----- XML Response Test -----+#");
       given()
        .when()
            .get("https://httpbin.org/xml")
        .then() 
            .statusCode(200)
            .contentType("application/xml")
            .body("slideshow.slide[0].title",equalTo("Wake up to WonderWidgets!"))
            .body("slideshow.slide[1].item[0].localText()[0].trim()",equalTo("Why"))
            .log().body();
    }
    @Test (priority=2)
    void ParsedXMLTest(){
    System.out.println("#=-----Parsed XML Test -----+#");
        Response xmlResp = given().when()
            .get("https://httpbin.org/xml")
        .then()
            .statusCode(200)
            .extract().response();

            XmlPath xmlPath = new XmlPath(xmlResp.asString());

            //capturing titles of slides in the response

            List<String> slideTitles = xmlPath.getList("slideshow.slide.title");
            //validate slide titles
		assertThat(slideTitles.get(0),is("Wake up to WonderWidgets!")); //specific title
		assertThat(slideTitles.get(1),is("Overview")); // specific title
		assertThat(slideTitles,hasItems("Wake up to WonderWidgets!","Overview"));

        System.out.println("Slide Titles: " + slideTitles);

        //counting slides
		assertThat(slideTitles.size(), is(2));

        // no.of items
        List<String> items = xmlPath.getList("slideshow.slide.item");
        int listSize = items.size();
        System.out.println("No. Of Items "+listSize);
        assertEquals(listSize, 3);

        //validate items data
		assertThat(items.get(0), is("WonderWidgets"));
		assertThat(items.get(2), is("buys"));
        assertThat(items, hasItems("WonderWidgets", "buys"));

        boolean status = false;
        for(String item:items)
        {
        
            if(item.equals("WonderWidgets")){
                status = true;
                break;
            }
        }
        assertEquals(status, true);
    }

    public static void main(String[] args) {
        XMLParsing xmlParsing = new XMLParsing();
        
        //xmlParsing.XMLReponseTest();
        xmlParsing.ParsedXMLTest();
    }
}
