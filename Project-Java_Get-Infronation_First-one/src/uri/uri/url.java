
package uri;
import java.net.HttpURLConnection;
//=============================================================================-|
import  java.net.MalformedURLException;//                                       |
import java.io.IOException;                                                /**/      
import java.net.URISyntaxException;                                       /**/       
import java.net.URL;                                                     /**/
import java.util.List;
import java.util.Map;
import java.util.Scanner;                                                /**/
import java.util.Set;      
public class url {                                                          /**/ /**/ /**/ /**/ /**/ /**/ /**/ /**/ /**/     

    /**
     *
     * @param args
     * @throws java.net.MalformedURLException
     * @throws java.net.URISyntaxException
     */
     
    
    public static void main(String[] args)throws MalformedURLException, IOException, URISyntaxException{
    	Scanner iop = new Scanner(System.in);
        System.out.println("[+]Welcome In The Mini Program For Get Information From Websites\n"
        		+ "this is the program getting for you different information about the website\n"
        		+ "content type, content Encoding, time, SchemeSpecific, Expiration, last Modified, \n"
        		+ "and other things ... .... .  ... "
        		+ "[+]Enter the URL to getting info.. . . .. .... .. . \n[+]:-");
        String o = iop.nextLine();
        infopo.infor(new URL(o));
//        --------------------------
		URL ei = new URL(o);
		HttpURLConnection huc =(HttpURLConnection)ei.openConnection();
		Map <String, List<String>> header =huc.getHeaderFields();
		Set<String> hky =header.keySet();
		
		for(String s :hky)
		System.out.println("Key: " + s + "Value" + header.get(s));
        System.out.println("completed -------- ---------- -------------- ------------- ---------------- \n"
        		+ "programming by prog:Abdullah Alkhalidy");
        
        
        
        
        
        
    }
    
}
