
import java.io.File;

import static org.hamcrest.Matchers.containsString;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class FileUploadDownload {
    
    @Test
    void uploadSingleFile() {
        File file = new File("src/test/resources/test.txt");

        given()
            .multiPart("file", file)
            .contentType("multipart/form-data")
        .when()
            .post("https://the-internet.herokuapp.com/upload")
        .then()
            .statusCode(200)
            .body(containsString("File Uploaded!"))
            .body(containsString("test.txt"))
            .log().body();
    }

    /*// @Test
    void uploadMultipleFiles(){
File file = new File("src/test/resources/test.txt");
File file2 = new File("src/test/resources/test2.txt");

        given()
            .multiPart("file", file)
            .multiPart("file", file2)
            .contentType("multipart/form-data")
        .when()
            .post("localhost:8080/uploadMultipleFiles")
        .then()
            .statusCode(200)
            .body("[0].filename", equalTo("test.txt"))
            .body("[1].filename", equalTo("test2.txt"))
            .log().body();
    }*/

    @Test
    void downloadFile() {
        given()
            .pathParam("filename", "test.txt")
        .when()
            .get("https://the-internet.herokuapp.com/download/{filename}")
        .then()
            .statusCode(200)
            .log().body();
    }

    public static void main(String[] args) {
        FileUploadDownload fileUploadDownload = new FileUploadDownload();
        fileUploadDownload.uploadSingleFile();
        // fileUploadDownload.uploadMultipleFiles();
        fileUploadDownload.downloadFile();
    } 
}

