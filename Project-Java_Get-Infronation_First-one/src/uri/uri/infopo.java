
package uri;

        import java.io.IOException;
        import java.net.HttpURLConnection;
        import java.net.URI;
        import java.net.URISyntaxException;
        import java.net.URL;
        import java.net.URLConnection;
        import java.util.Date;
        import java.util.List;
        import java.util.Map;
        import java.util.Scanner;
        import java.util.Set;


public class infopo {


    public static void infor(URL url)throws URISyntaxException, IOException{
        //---------------------------------------------------------------------
        Scanner iopu = new Scanner(System.in);
        URLConnection c = url.openConnection();
        System.out.println(" pleace reEnter URL or Link : ");
        String iop = iopu.nextLine();
        URI i = new URI(iop);
        c.connect();
        //---------------------------------------------------------------------
        // code with URI
        System.out.println("content type : " + c.getContentType());
        System.out.println("content Encoding : " + c.getContentEncoding());
        System.out.println("Date : " + new Date(c.getDate()));
        System.out.println("last Modified : " + new Date(c.getLastModified()));
        System.out.println("Expiration : " + new Date(c.getExpiration()));
        System.out.println("Content Length : " + c.getContentLength());
        System.out.println("Timeout : " + c.getReadTimeout());
        System.out.println("Permission : " + c.getPermission());
        System.out.println("Content Timeout : " + c.getConnectTimeout());
        //---------------------------------------------------------------------
        System.out.println("----------------------------------------------");
        // code with URL
        System.out.println("Auth =" +i.getAuthority());
        System.out.println("Fragment = " + i.getFragment());
        System.out.println("Host =" +i.getHost());
        System.out.println("Path =" +i.getPath());
        System.out.println("Port =" +i.getPort());
        System.out.println("Query =" +i.getQuery());
        System.out.println("Scheme =" +i.getScheme());
        System.out.println("SchemeSpecific =" +i.getSchemeSpecificPart());
        System.out.println("UserNmae =" +i.getUserInfo());
        System.out.println("URL is absolute =" +i.isAbsolute());
        System.out.println("URL is opaque =" +i.isOpaque());
        System.out.println("User Info =" + i.getUserInfo());
        System.out.println("----------------------------------------------");
        System.out.println("ParseServerAuthority = " + i.parseServerAuthority());
        //---------------------------------------------------------------------


        if(c instanceof HttpURLConnection){
            HttpURLConnection h = (HttpURLConnection) c;
            System.out.println("Request Method : " + h.getRequestMethod());
            System.out.println("URL : " + h.getURL());
            System.out.println("Response Message : " + h.getResponseMessage());
            System.out.println("Response Code : " + h.getResponseCode());
        }

    }
}
