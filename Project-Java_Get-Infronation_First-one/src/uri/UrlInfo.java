//
//import java.io.IOException;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.net.URLConnection;
//import java.util.Date;
//
//
//public class UrlInfo {
//    
//    
//    public static void infor(URL url)throws IOException{
//
//   
//     URLConnection c = url.openConnection();
//     c.connect();
//     System.out.println("content type" + c.getContentType());
//     System.out.println("content Encoding " + c.getContentEncoding());
//     System.out.println("Date" + new Date(c.getDate()));
//     System.out.println("last Modified" + new Date(c.getLastModified()));
//     System.out.println("Expiration" + new Date(c.getExpiration()));
//     
//     if(c instanceof HttpURLConnection){
//     
//     HttpURLConnection h = (HttpURLConnection) c;
//     System.out.println("Request Method : " + h.getRequestMethod());
//     System.out.println("URL : " + h.getURL());
//     System.out.println("Response Message : " + h.getResponseMessage());
//     System.out.println("Response Code : " + h.getResponseCode());
//     }
//     
//     
//   }    
//        
//    
//    
//    
//    
//    
//    
//    
//    
//    
//}
