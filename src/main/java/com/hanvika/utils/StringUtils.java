package com.hanvika.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.hanvika.hibernate.managers.CentralDBUniqueCodeMasterManager;

import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;


public class StringUtils
{
	private static final Log LOG = LogFactory.getLog(StringUtils.class);

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final AtomicInteger SECRET_RANDOM_SEQUENCE =
	        new AtomicInteger(0);

	private static final int SECRET_RANDOM_MAX_SEQUENCE = 100;
	private static final String SECRET_CHARACTERS =
	        "0123456789abcdefghijklmnopqrstuvwxyz@A$%^&*()_+=ABCDEFGHIJKLMNOPQRSTUVWXYZ";

	private static final int SEQUENCE_MAX = 9999;
	private static String CURRENT_SECRET_RANDOM_PREFIX = null;

	private static int UID_SEQUENCE = 0;
    /**
     * @param str1
     * @return
     */
    public static boolean isNumeric(String str1)
    {

        boolean flag = false;
        try
        {
            Double.parseDouble(str1); /* incorrect integer results Exception */
            flag = true;
        }
        catch (NumberFormatException e)
        {
            flag = false;
        }
        return flag;
    }

    /**
     * Filters out newline characters.
     * 
     * @param s the String to filter
     * @return the filtered String
     */
    public static String filterNewlines(String s)
    {

        if (s == null)
        {
            return null;
        }

        StringBuffer buf = new StringBuffer(s.length());

        // loop through every character and replace if necessary
        int length = s.length();
        for (int i = 0; i < length; i++)
        {
            switch (s.charAt(i))
            {
                case '\r':
                    break;

                default:
                    buf.append(s.charAt(i));
            }
        }

        return buf.toString();
    }

    /**
     * @param fullPath
     * @param extensionSeparator
     * @return
     */
    public static String getExtension(String fullPath, String extensionSeparator)
    {
        int dot = fullPath.lastIndexOf(extensionSeparator);
        return fullPath.substring(dot + 1);
    }

    /**
     * @param fullPath
     * @param pathSeparator
     * @param extensionSeparator
     * @return
     */
    public static String getFileName(String fullPath, String pathSeparator, String extensionSeparator)
    { // gets filename without extension
        int dot = fullPath.lastIndexOf(extensionSeparator);
        int sep = fullPath.lastIndexOf(pathSeparator);
        return fullPath.substring(sep + 1, dot);
    }

    /**
     * @param fullPath
     * @param pathSeparator
     * @return
     */
    public String getPath(String fullPath, String pathSeparator)
    {
        int sep = fullPath.lastIndexOf(pathSeparator);
        return fullPath.substring(0, sep);
    }

    /**
     * @param inputString
     * @return
     */
    public int getWordsCount(String inputString)
    {
        int count = 0;
        StringTokenizer stringTokenizer = new StringTokenizer(inputString, " ");
        count = stringTokenizer.countTokens();
        return count;
    }

    /**
     * @param csvString
     * @return
     */
    public static List<String> csvToList(String csvString)
    {
        return deliStringsToList(csvString, ",");
    }

    /**
     * @param commaSeperatedStrings
     * @return
     */
    public static List<String> deliStringsToList(String delimiterSeperatedStrings, String delimiter)
    {
        ArrayList<String> arraylist = new ArrayList<String>();
        StringTokenizer stringTokenizer = new StringTokenizer(delimiterSeperatedStrings, delimiter);
        while (stringTokenizer.hasMoreTokens())
        {
            String token = stringTokenizer.nextToken();
            arraylist.add(token);
        }
        return arraylist;
    }

    /**
     * @param list
     * @return
     */
    public static String listToCsv(ArrayList<String> list)
    {
        String commaSeperatedStrings = "";
        StringBuffer buffer = new StringBuffer();
        if (!list.isEmpty())
        {
            for (int i = 0; i < list.size(); i++)
            {
                buffer.append(list.get(i));
                buffer.append(",");
            }
            commaSeperatedStrings = buffer.toString().substring(0, buffer.toString().length() - 1);
        }
        return commaSeperatedStrings;
    }

    /**
     * @param list
     * @return
     */
    public static Object[] listToArray(ArrayList<Object> list)
    {
        if (list != null)
        {
            Object[] objects = new Object[list.size()];
            for (int i = 0; i < list.size(); i++)
            {
                Object obj = list.get(i);
                objects[i] = obj;
            }
            return objects;
        }
        return null;
    }

    /**
     * @param list
     * @param searchString
     * @return
     */
    public static boolean containsStringIngoreCase(ArrayList<String> list, String searchString)
    {
        for (String listValue : list)
        {
            if (listValue.trim().toLowerCase().equalsIgnoreCase(searchString.trim().toLowerCase()))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * @param objects
     * @return
     */

    public static List<Object> arrayToList(Object[] objects)
    {
        if (objects != null)
        {
            ArrayList<Object> list = new ArrayList<Object>();
            for (int i = 0; i < objects.length; i++)
            {
                Object obj = objects[i];
                list.add(obj);
            }

            return list;
        }
        return null;
    }

    public static List<String> arrayToList(String[] objects)
    {
        if (objects != null)
        {
            ArrayList<String> list = new ArrayList<String>();
            for (int i = 0; i < objects.length; i++)
            {
                String obj = objects[i];
                list.add(obj);
            }

            return list;
        }
        return null;
    }

    /**
     * @param tokenizedString
     * @return
     */
    public static String filterDuplicates(String tokenizedString, String delimiter)
    {
        StringBuffer filteredString = new StringBuffer();
        String filteredStringValues = "";
        StringTokenizer stkr = new StringTokenizer(tokenizedString, delimiter);
        TreeMap<String, String> stringMap = new TreeMap<String, String>();
        while (stkr.hasMoreTokens())
        {
            String token = stkr.nextToken();
            if (token != null)
            {
                stringMap.put(token, token);
            }
        }
        for (String key : stringMap.keySet())
        {
            filteredString.append(key);
            filteredString.append(delimiter);
        }
        if (filteredString.toString().length() > 0)
        {
            filteredStringValues = filteredString.toString().substring(0, filteredString.toString().length());
        }
        return filteredStringValues;
    }

    /**
     * @param s
     * @return
     */
    public static String capitalizeFirstLetters(String s)
    {

        for (int i = 0; i < s.length(); i++)
        {

            if (i == 0)
            {
                // Capitalize the first letter of the string.
                s = String.format("%s%s", Character.toUpperCase(s.charAt(0)), s.substring(1));
            }

            // Is this character a non-letter or non-digit? If so
            // then this is probably a word boundary so let's capitalize
            // the next character in the sequence.
            if (!Character.isLetterOrDigit(s.charAt(i)))
            {
                if (i + 1 < s.length())
                {
                    s = String.format("%s%s%s", s.subSequence(0, i + 1), Character.toUpperCase(s.charAt(i + 1)), s.substring(i + 2));
                }
            }

        }

        return s;

    }

    /**
     * @param s
     * @return
     */
    public static String capitalizeFirstLettersTokenizer(String s)
    {

        final StringTokenizer st = new StringTokenizer(s, " ", true);
        final StringBuilder sb = new StringBuilder();

        while (st.hasMoreTokens())
        {
            String token = st.nextToken();
            token = String.format("%s%s", Character.toUpperCase(token.charAt(0)), token.substring(1));
            sb.append(token);
        }

        return sb.toString();

    }

    /**
     * Checks the input str whether null or not
     * 
     * @param str
     * @return
     */
    public static String checkNull(String str)
    {
        return (str == null) ? "" : str;
    }

    /**
     * @param commaSeperatedUserTypes
     * @param token
     * @return
     */
    public static boolean containsToken(String commaSeperatedTokens, String token, String delimiter)
    {

        boolean tokenExists = false;
        if (commaSeperatedTokens != null && token != null)
        {
            StringTokenizer stkr = new StringTokenizer(commaSeperatedTokens, delimiter);
            while (stkr.hasMoreTokens())
            {
                if (token.equalsIgnoreCase(stkr.nextToken()))
                {
                    tokenExists = true;
                    break;
                }
            }
        }

        return tokenExists;
    }

    /**
     * @param list
     * @return
     */
    public static String listToString(List<String> list)
    {
        String listString = "";
        for (String string : list)
        {
            listString += string + " ";
        }
        return listString.trim();
    }

    /**
     * Validates the value against the given pattern (regular expression)
     * 
     * @param value The value to be validated against regular expression
     * @param pattern The pattern (regular expression)
     * @return boolean The boolean value
     */
    public static boolean isValidPattern(String value, String pattern)
    {
        Pattern ptrn = null;
        ptrn = Pattern.compile(pattern);
        Matcher matcher = ptrn.matcher(value);
        return matcher.matches();
    }

    /**
     * @param value
     * @return
     */
    public static String splitByPattern(String value)
    {
        Pattern ptrn = null;
        ptrn = Pattern.compile("[A][<][f][o][n][t][\\s][\\d]*[\\s][\"][\"][>]");
        String[] tokens = ptrn.split(value);
        StringBuffer strBuffer = new StringBuffer();
        for (int i = 0; i < tokens.length; i++)
        {
            strBuffer.append(tokens[i]);
        }
        return strBuffer.toString();
    }

    /**
     * @param inputString
     * @param delimiter
     * @return
     */
    public static String getFirstToken(String inputString, String delimiter)
    {
        String[] tokens = inputString.split(delimiter);
        return (tokens.length > 0) ? tokens[0] : "";
    }

    public static Long parseLong(String val)
    {
        if (val != null && !"".equals(val))
        {
            return Long.parseLong(val);
        }
        return new Long(0);
    }

    public static double parseDouble(String val)
    {
        if (val != null && !"".equals(val))
        {
            return Double.parseDouble(val);
        }
        return 0.0;
    }

    public static int parseInt(String val)
    {
        if (val != null && !"".equals(val))
        {
            return Integer.parseInt(val);
        }
        return 0;
    }

    /**
     * @param val
     * @return
     */
    public static String removeSpaces(String val)
    {
        return (val == null) ? "" : removeChar(removeChar(val, " "), ".");
    }

    /**
     * @param val
     * @param character
     * @return
     */
    public static String removeChar(String val, String character)
    {
        StringTokenizer tokenizer = new StringTokenizer(val, character);
        String out = "";
        while (tokenizer.hasMoreTokens())
        {
            String str1 = tokenizer.nextToken();
            out += str1;
        }
        return out;
    }

    /**
     * @param val
     * @param noOfDigits
     * @return
     */
    public static String appendZerosToString(String val, int noOfDigits)
    {
        String str = val;
        for (int index = val.length(); index < noOfDigits; index++)
        {
            str = "0" + str;
        }
        return str;
    }

    /**
     * @param val
     * @return
     */
    public static String getFistLettersFromAllWords(String val)
    {
        StringTokenizer tokenizer = new StringTokenizer(val, " ");
        String str = "";
        while (tokenizer.hasMoreTokens())
        {
            str += tokenizer.nextToken().substring(0, 1);
        }
        return str.toUpperCase();
    }

    /**
     * @param request
     * @return
     */
    public static String getRequestedURIPath(HttpServletRequest request)
    {
        String path = request.getRequestURI();
        String requestedFilePath = path.substring(path.indexOf("/", 1) + 1);
        return requestedFilePath;
    }

    public static String getApplicationURL(HttpServletRequest request)
    {
        String path = request.getRequestURL().toString();
        String servletPath = request.getServletPath();
        String requestedFilePath = path.substring(0, path.indexOf(servletPath));
        return requestedFilePath;
    }

    public static String lowerCaseFirstLetter(final String value)
    {
        return Character.toLowerCase(value.charAt(0)) + value.substring(1);
    }

    public static String stringify(String value)
    {
        return value == null ? "" : value;
    }
    
    public static long getTendigitsRandomUniqueId() 
   	{
   		long LIMIT = 10000000000L;
   		long last = 0;
   		
   	  // 10 digits.
   	  long id = System.currentTimeMillis() % LIMIT;
   	  if ( id <= last ) {
   	    id = (last + 1) % LIMIT;
   	  }
   	  last = id;
   	  return last;
   	}
       
       public static long getTendigitsSequenceNumber(long counter) 
   	{
   		if(counter==0)
   			counter = 1000000001;
   		else
   			counter=counter+1;
   		
   		
   		/*while(counter <= 1099999999) // You can change this constant if you want the loop to break sooner
   	    {
   	        counter++;
   	    }
   	    */
   		
   	  return counter;
   	}
       
       public static String generateRandomWithSpecificDigits(int digits) 
       {
           Random rand = new Random();
           long num = (long)(rand.nextDouble()*100000000000000L);
           String s = String.format("%0"+digits+"d", num);
           //return Long.valueOf(s);
           return s;
       }
       
       
       public static String generateRandomStringWithLength(int len) {
   		String aToZ="1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"; 
   		Random rand=new Random();
   	    StringBuilder res=new StringBuilder();
   	    for (int i = 0; i<len; i++) {
   	       int randIndex=rand.nextInt(aToZ.length()); 
   	       res.append(aToZ.charAt(randIndex));            
   	    }
   	    return res.toString();
   	}
       public static String generateRandomStringWithLengthNew(int len) {

    	    String aToZ =
    	            "1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    	    Random rand = new Random();

    	    StringBuilder res =
    	            new StringBuilder(len);

    	    for (int i = 0; i < len; i++) {

    	        int randIndex =
    	                rand.nextInt(aToZ.length());

    	        res.append(
    	                aToZ.charAt(randIndex));
    	    }

    	    return res.toString();
    	}
       
    
       public static String getCharecterByNumber(Integer num)
       {
           final HashMap<Integer, String> alphabets =
                   new HashMap<Integer, String>();

           // =========================================================
           // NUMBERS : 0 - 9
           // =========================================================

           alphabets.put(0, "0");
           alphabets.put(1, "1");
           alphabets.put(2, "2");
           alphabets.put(3, "3");
           alphabets.put(4, "4");
           alphabets.put(5, "5");
           alphabets.put(6, "6");
           alphabets.put(7, "7");
           alphabets.put(8, "8");
           alphabets.put(9, "9");


           // =========================================================
           // SMALL LETTERS : a - z
           // =========================================================

           alphabets.put(10, "a");
           alphabets.put(11, "b");
           alphabets.put(12, "c");
           alphabets.put(13, "d");
           alphabets.put(14, "e");
           alphabets.put(15, "f");
           alphabets.put(16, "g");
           alphabets.put(17, "h");
           alphabets.put(18, "i");
           alphabets.put(19, "j");
           alphabets.put(20, "k");
           alphabets.put(21, "l");
           alphabets.put(22, "m");
           alphabets.put(23, "n");
           alphabets.put(24, "o");
           alphabets.put(25, "p");
           alphabets.put(26, "q");
           alphabets.put(27, "r");
           alphabets.put(28, "s");
           alphabets.put(29, "t");
           alphabets.put(30, "u");
           alphabets.put(31, "v");
           alphabets.put(32, "w");
           alphabets.put(33, "x");
           alphabets.put(34, "y");
           alphabets.put(35, "z");


           // =========================================================
           // SPECIAL CHARACTERS : 36 - 47
           // =========================================================

           alphabets.put(36, "@");
           alphabets.put(37, "A");
           alphabets.put(38, "$");
           alphabets.put(39, "%");
           alphabets.put(40, "^");
           alphabets.put(41, "&");
           alphabets.put(42, "*");
           alphabets.put(43, "(");
           alphabets.put(44, ")");
           alphabets.put(45, "_");
           alphabets.put(46, "+");
           alphabets.put(47, "=");


           // =========================================================
           // CAPITAL LETTERS : A - Z
           // =========================================================

           alphabets.put(48, "A");
           alphabets.put(49, "B");
           alphabets.put(50, "C");
           alphabets.put(51, "D");
           alphabets.put(52, "E");
           alphabets.put(53, "F");
           alphabets.put(54, "G");
           alphabets.put(55, "H");
           alphabets.put(56, "I");
           alphabets.put(57, "J");
           alphabets.put(58, "K");
           alphabets.put(59, "L");
           alphabets.put(60, "M");
           alphabets.put(61, "N");
           alphabets.put(62, "O");
           alphabets.put(63, "P");
           alphabets.put(64, "Q");
           alphabets.put(65, "R");
           alphabets.put(66, "S");
           alphabets.put(67, "T");
           alphabets.put(68, "U");
           alphabets.put(69, "V");
           alphabets.put(70, "W");
           alphabets.put(71, "X");
           alphabets.put(72, "Y");
           alphabets.put(73, "Z");


           // =========================================================
           // RETURN
           // =========================================================

           return alphabets.get(num);
       }
       
       public static String generateUniqueString(
    	        String generatedBy,
    	        String version,
    	        int mfgYr,
    	        int cmp,
    	        int plnt,
    	        int lin)
    	{
    	    final int SECRET_BASE = 74;

    	    StringBuffer sb = new StringBuffer();

    	    int r = cmp / SECRET_BASE;
    	    String first = getCharecterByNumber(r);

    	    int add = cmp - (r * SECRET_BASE);
    	    String sec = getCharecterByNumber(add);

    	    int r1 = mfgYr / SECRET_BASE;
    	    int mf = mfgYr - (r1 * SECRET_BASE);

    	    sb.append(generatedBy)
    	      .append(version)
    	      .append(first)
    	      .append(sec)
    	      .append(getCharecterByNumber(plnt))
    	      .append(getCharecterByNumber(lin))
    	      .append(getCharecterByNumber(r1))
    	      .append(getCharecterByNumber(mf));

    	    return sb.toString();
    	}
//       public static String generateUniqueString(String generatedBy,String version,int mfgYr,int cmp,int plnt,int lin)
//       {
//   			StringBuffer sb = new StringBuffer();
//   			
//   			Integer r = (int)cmp/52;
//   			String first = getCharecterByNumber(r);
//   			Integer add = (int)(cmp-(r*52));
//   			String sec = getCharecterByNumber(add);
//   			
//   			Integer r1 = (int)mfgYr/52;
//   			int mf=mfgYr-r1;
//   			
//   			sb.append(generatedBy).append(version).append(first).append(sec).append(getCharecterByNumber(plnt)).append(getCharecterByNumber(lin)).append(getCharecterByNumber(r1)).append(getCharecterByNumber(mf));
//   			return sb.toString();
//       }
//       public static String generateStringByParams(
//    	        int mfgYr,
//    	        int cmp,
//    	        int plnt,
//    	        int lin)
//    	{
//    	    StringBuffer sb = new StringBuffer();
//
//    	    // =========================================================
//    	    // COMPANY CODE
//    	    // =========================================================
//
//    	    Integer r = cmp / 52;
//
//    	    String first = getCharecterByNumber(r);
//
//    	    Integer add = cmp - (r * 52);
//
//    	    String sec = getCharecterByNumber(add);
//
//    	    // =========================================================
//    	    // MANUFACTURE YEAR
//    	    // =========================================================
//
//    	    Integer r1 = mfgYr / 52;
//
//    	    int mf = mfgYr - r1;
//
//    	    // =========================================================
//    	    // FINAL SECRET STRING
//    	    //
//    	    // 1. Company first secret character
//    	    // 2. Company second secret character
//    	    // 3. Plant secret character
//    	    // 4. Line secret character
//    	    // 5. Year first secret character
//    	    // 6. Year second secret character
//    	    //
//    	    // Total = 6 characters
//    	    // =========================================================
//
//    	    sb.append(first)
//    	      .append(sec)
//    	      .append(getCharecterByNumber(plnt))
//    	      .append(getCharecterByNumber(lin))
//    	      .append(getCharecterByNumber(r1))
//    	      .append(getCharecterByNumber(mf));
//
//    	    return sb.toString();
//    	}
       public static String generateStringByParams(
    	        int mfgYr,
    	        int cmp,
    	        int plnt,
    	        int lin)
    	{
    	    final int SECRET_BASE = 74;

    	    StringBuffer sb = new StringBuffer();

    	    // =========================================================
    	    // COMPANY CODE
    	    // =========================================================

    	    int r = cmp / SECRET_BASE;

    	    String first = getCharecterByNumber(r);

    	    int add = cmp - (r * SECRET_BASE);

    	    String sec = getCharecterByNumber(add);

    	    // =========================================================
    	    // MANUFACTURE YEAR
    	    // =========================================================

    	    int r1 = mfgYr / SECRET_BASE;

    	    int mf = mfgYr - (r1 * SECRET_BASE);

    	    // =========================================================
    	    // FINAL SECRET STRING
    	    //
    	    // 1. Company first secret character
    	    // 2. Company second secret character
    	    // 3. Plant secret character
    	    // 4. Line secret character
    	    // 5. Year first secret character
    	    // 6. Year second secret character
    	    //
    	    // Total = 6 characters
    	    // =========================================================

    	    sb.append(first)
    	      .append(sec)
    	      .append(getCharecterByNumber(plnt))
    	      .append(getCharecterByNumber(lin))
    	      .append(getCharecterByNumber(r1))
    	      .append(getCharecterByNumber(mf));

    	    return sb.toString();
    	}
//       public static String generateStringByParams(int mfgYr,int cmp,int plnt,int lin)
//       {
//   			StringBuffer sb = new StringBuffer();
//   			
//   			Integer r = (int)cmp/52;
//   			String first = getCharecterByNumber(r);
//   			Integer add = (int)(cmp-(r*52));
//   			String sec = getCharecterByNumber(add);
//   			
//   			Integer r1 = (int)mfgYr/52;
//   			int mf=mfgYr-r1;
//   			
//   			sb.append(first).append(sec).append(getCharecterByNumber(plnt)).append(getCharecterByNumber(lin)).append(getCharecterByNumber(r1)).append(getCharecterByNumber(mf));
//   			return sb.toString();
//       }
       
       
       public static String unicodeGeneration()
	   	{
	   		Random rand = new Random(); String
	   		yourValue = String.format((Locale)null,
	   				"UID-%02d%02d%04d%04d%04d",
	   				rand.nextInt(100),
	   				rand.nextInt(100), 
	   				rand.nextInt(10000),
	   				rand.nextInt(10000), 
	   				rand.nextInt(10000));
	   				return yourValue;
	   	}
       
       

       private static String generateRandomLetters(int length) {

           String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

           StringBuilder result = new StringBuilder(length);

           for (int i = 0; i < length; i++) {
               result.append(
                   characters.charAt(
                       SECURE_RANDOM.nextInt(characters.length())
                   )
               );
           }

           return result.toString();
       }


 


    	/**
    	 * Generates 26 character unique UID.
    	 *
    	 * Format:
    	 *
    	 * 3  chars  -> Generated By + Version Name + Version Code
    	 * 2  chars  -> Secret Year
    	 * 2  chars  -> Secret Month
    	 * 2  chars  -> Secret Date
    	 * 7  chars  -> Secret Time + Milliseconds
    	 * 6  chars  -> Random Number
    	 * 4  chars  -> Sequence 0001 - 9999
    	 *
    	 * Total = 26 characters
    	 */
    	
       public static synchronized String getUIDWithDynamicKeyIndexNew(
    	        String genby,
    	        String vn,
    	        String vc,
    	        String s1,
    	        String s2) {

    	    try {

    	        String prefix =
    	                safeValue(genby)
    	                + safeValue(vn)
    	                + safeValue(vc);

    	        if (prefix.length() > 3) {
    	            prefix = prefix.substring(0, 3);
    	        }

    	        while (prefix.length() < 3) {
    	            prefix = prefix + "0";
    	        }


    	        /*
    	         * s1 = Company + Plant + Line + Year secret code
    	         */
    	        String secretCompanyPlantLineYear =
    	                safeValue(s1);

    	        if (secretCompanyPlantLineYear.length() != 6) {

    	            LOG.error(
    	                    "Invalid secret company/plant/line/year code"
    	                    + " ==> "
    	                    + secretCompanyPlantLineYear);

    	            return null;
    	        }


    	        Calendar calendar =
    	                Calendar.getInstance();

    	        int month =
    	                calendar.get(Calendar.MONTH) + 1;

    	        int date =
    	                calendar.get(Calendar.DAY_OF_MONTH);

    	        int hour =
    	                calendar.get(Calendar.HOUR_OF_DAY);

    	        int minute =
    	                calendar.get(Calendar.MINUTE);

    	        int second =
    	                calendar.get(Calendar.SECOND);

    	        int millisecond =
    	                calendar.get(Calendar.MILLISECOND);


    	        /*
    	         * Month = 2
    	         */
    	        String secretMonth =
    	                encodeNumber(month, 2);


    	        /*
    	         * Date = 2
    	         */
    	        String secretDate =
    	                encodeNumber(date, 2);


    	        /*
    	         * Time + milliseconds = 3
    	         */
    	        long timeValue =
    	                (((hour * 60L)
    	                + minute) * 60L
    	                + second) * 1000L
    	                + millisecond;

    	        String secretTime =
    	                encodeNumber(timeValue, 3);


    	        /*
    	         * Random = 6
    	         */
    	        String randomNumber =
    	                safeValue(s2);

//    	        if (randomNumber.length() != 6) {
//
//    	            LOG.error(
//    	                    "Invalid random number length"
//    	                    + " ==> "
//    	                    + randomNumber.length());
//
//    	            return null;
//    	        }
    	        if (randomNumber == null || randomNumber.trim().isEmpty()) {

    	            LOG.error("Invalid random number generated ==> " + randomNumber);

    	            return null;
    	        }

    	        /*
    	         * Sequence = 4
    	         */
    	        UID_SEQUENCE++;

    	        if (UID_SEQUENCE > SEQUENCE_MAX) {
    	            UID_SEQUENCE = 1;
    	        }

    	        String sequence =
    	                String.format(
    	                        "%04d",
    	                        UID_SEQUENCE);


    	        /*
    	         * FINAL 26 CHARACTER UID
    	         *
    	         * 3  = Version
    	         * 6  = Company + Plant + Line + Year
    	         * 2  = Month
    	         * 2  = Date
    	         * 3  = Time
    	         * 6  = Random
    	         * 4  = Sequence
    	         *
    	         * TOTAL = 26
    	         */

    	        String uid =
    	                prefix
    	                + secretCompanyPlantLineYear
    	                + secretMonth
    	                + secretDate
    	                + secretTime
    	                + randomNumber
    	                + sequence;


    	        if (uid.length() != 26) {

    	            LOG.error(
    	                    "Generated UID length is not 26"
    	                    + " ==> "
    	                    + uid
    	                    + " ==> LENGTH="
    	                    + uid.length());

    	            return null;
    	        }


    	        LOG.info(
    	                "Generated 26 Character UID ==> "
    	                + uid);

    	        return uid;

    	    } catch (Exception e) {

    	        LOG.error(
    	                "Error generating UID",
    	                e);

    	        return null;
    	    }
    	}

    	/**
    	 * Converts numeric value into secret characters.
    	 *
    	 * Example:
    	 *
    	 * 2026 -> secret characters
    	 * 10   -> secret characters
    	 * 25   -> secret characters
    	 *
    	 * Output length is fixed.
    	 */
    	private static String encodeNumber(long value, int length) {

    	    StringBuilder result = new StringBuilder();

    	    int base = SECRET_CHARACTERS.length();

    	    if (value < 0) {
    	        value = Math.abs(value);
    	    }

    	    do {

    	        int index = (int) (value % base);

    	        result.append(SECRET_CHARACTERS.charAt(index));

    	        value = value / base;

    	    } while (value > 0);

    	    while (result.length() < length) {
    	        result.append(SECRET_CHARACTERS.charAt(0));
    	    }

    	    result.reverse();

    	    if (result.length() > length) {

    	        result.delete(
    	                0,
    	                result.length() - length
    	        );
    	    }

    	    return result.toString();
    	}


    	/**
    	 * Generates one secure random secret character.
    	 */
    	private static String generateRandomCharacter() {

    	    int index = SECURE_RANDOM.nextInt(
    	            SECRET_CHARACTERS.length()
    	    );

    	    return String.valueOf(
    	            SECRET_CHARACTERS.charAt(index)
    	    );
    	}


    	/**
    	 * Null safe String.
    	 */
    	private static String safeValue(String value) {

    	    if (value == null) {
    	        return "";
    	    }

    	    return value.trim();
    	}
	// =========================================================================
	// S3 ENCODED TIMESTAMP CODE CONSTANTS & TABLES (EXACTLY 6 CHARACTERS)
	// Supports Years 2020..2100, Months 1..12, Dates 1..31, Hours 0..23,
	// Minutes 0..59, Seconds 0..59.
	// 100% deterministic, reversible, in-memory, safe character sets, strictly NO '#'.
	// =========================================================================

	// Fixed deterministic mapping table for years 2020 to 2100 (81 distinct safe characters)
	// Year 2020 -> index 0, Year 2026 -> index 6, Year 2100 -> index 80
	// Collision-free, non-exposing, reversible, and free of '#'.
	private static final char[] YEAR_CODE_MAPPING = {
		// 2020-2029 (indices 0..9)
		'V', 'K', '9', 'B', 'x', 'M', '7', 'R', '3', 'H',
		// 2030-2039 (indices 10..19)
		'p', 'T', '8', 'C', 'y', 'N', '1', 'S', '4', 'J',
		// 2040-2049 (indices 20..29)
		'q', 'U', '0', 'D', 'z', 'P', '2', 'W', '5', 'L',
		// 2050-2059 (indices 30..39)
		'r', 'A', '6', 'E', 'a', 'Q', 'b', 'X', 'c', 'F',
		// 2060-2069 (indices 40..49)
		's', 'd', 'G', 'e', 'Y', 'f', 'I', 'g', 'Z', 'h',
		// 2070-2079 (indices 50..59)
		't', 'i', 'O', 'j', 'k', 'l', 'm', 'n', 'o', 'u',
		// 2080-2089 (indices 60..69)
		'v', 'w', '!', '@', '$', '%', '^', '&', '*', '(',
		// 2090-2099 (indices 70..79)
		')', '_', '+', '=', '-', '.', '~', '[', ']', '{',
		// 2100 (index 80)
		'}'
	};

	// Months 1 to 12 -> 'A' to 'L'
	private static final char[] MONTH_CODE_MAPPING = {
		'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L'
	};

	// Dates 1 to 31: 1..26 -> 'A'..'Z', 27..31 -> 'a'..'e'
	private static final char[] DATE_CODE_MAPPING = {
		'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
		'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
		'U', 'V', 'W', 'X', 'Y', 'Z',
		'a', 'b', 'c', 'd', 'e'
	};

	// Hours 0 to 23: 0..9 -> '0'..'9', 10..23 -> 'A'..'N'
	private static final char[] HOUR_CODE_MAPPING = {
		'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
		'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
		'K', 'L', 'M', 'N'
	};

	// Minutes 0 to 59: 0..9 -> '0'..'9', 10..35 -> 'A'..'Z', 36..59 -> 'a'..'x'
	private static final char[] MINUTE_CODE_MAPPING = {
		'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
		'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
		'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
		'U', 'V', 'W', 'X', 'Y', 'Z',
		'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
		'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't',
		'u', 'v', 'w', 'x'
	};

	// Seconds 0 to 59: 0..9 -> '0'..'9', 10..35 -> 'A'..'Z', 36..59 -> 'a'..'x'
	private static final char[] SECOND_CODE_MAPPING = {
		'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
		'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
		'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
		'U', 'V', 'W', 'X', 'Y', 'Z',
		'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
		'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't',
		'u', 'v', 'w', 'x'
	};

	// Reverse lookup arrays for O(1) in-memory decoding
	private static final int[] REVERSE_YEAR = new int[128];
	private static final int[] REVERSE_MONTH = new int[128];
	private static final int[] REVERSE_DATE = new int[128];
	private static final int[] REVERSE_HOUR = new int[128];
	private static final int[] REVERSE_MINUTE = new int[128];
	private static final int[] REVERSE_SECOND = new int[128];

	// =========================================================================
	// 14-CHARACTER COMPACT UID MAPPING CONSTANTS (STRICTLY NO '#')
	// Format: [VERSION:1][PLANT:1][LINE:1][YEAR:1][MONTH:1][DATE:1][TIME:3][RANDOM:5] = 14
	// =========================================================================

	// Plant mapping: P1..P50 -> 50 safe alphanumeric characters: 'A'..'Z' (26), 'a'..'x' (24)
	private static final char[] PLANT_14_CODE_MAP =
			"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwx".toCharArray();
	private static final int[] REVERSE_PLANT_14 = new int[128];

	// Line mapping: L1..L50 -> 50 safe alphanumeric characters: 'A'..'Z' (26), 'a'..'x' (24)
	private static final char[] LINE_14_CODE_MAP =
			"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwx".toCharArray();
	private static final int[] REVERSE_LINE_14 = new int[128];

	// Year mapping: 2026..2100 (75 years) -> 75 safe characters (strictly NO '#')
	// 2026-2051: 'A'..'Z' (26), 2052-2077: 'a'..'z' (26), 2078-2087: '0'..'9' (10)
	// 2088-2100: 13 safe URL characters (-, _, ., ~, !, *, (, ), +, =, @, $, ^)
	private static final char[] YEAR_14_CODE_MAP =
			"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_.~!*()+=@$^".toCharArray();
	private static final int[] REVERSE_YEAR_14 = new int[128];

	// Month mapping: 1..12 -> 'A'..'L'
	private static final char[] MONTH_14_CODE_MAP = {
			'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L'
	};

	// Date mapping: 1..31 -> 1..26: 'A'..'Z', 27..31: 'a'..'e'
	private static final char[] DATE_14_CODE_MAP =
			"ABCDEFGHIJKLMNOPQRSTUVWXYZabcde".toCharArray();

	// Base-62 alphabet for 3-character time code and 5-character random code
	private static final char[] BASE62_ALPHABET =
			"0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
	private static final int[] REVERSE_BASE62 = new int[128];

	static {
		Arrays.fill(REVERSE_YEAR, -1);
		for (int i = 0; i < YEAR_CODE_MAPPING.length; i++) {
			char c = YEAR_CODE_MAPPING[i];
			if (c < 128) REVERSE_YEAR[c] = i;
		}

		Arrays.fill(REVERSE_MONTH, -1);
		for (int i = 0; i < MONTH_CODE_MAPPING.length; i++) {
			char c = MONTH_CODE_MAPPING[i];
			if (c < 128) REVERSE_MONTH[c] = i + 1; // 1 to 12
		}

		Arrays.fill(REVERSE_DATE, -1);
		for (int i = 0; i < DATE_CODE_MAPPING.length; i++) {
			char c = DATE_CODE_MAPPING[i];
			if (c < 128) REVERSE_DATE[c] = i + 1; // 1 to 31
		}

		Arrays.fill(REVERSE_HOUR, -1);
		for (int i = 0; i < HOUR_CODE_MAPPING.length; i++) {
			char c = HOUR_CODE_MAPPING[i];
			if (c < 128) REVERSE_HOUR[c] = i; // 0 to 23
		}

		Arrays.fill(REVERSE_MINUTE, -1);
		for (int i = 0; i < MINUTE_CODE_MAPPING.length; i++) {
			char c = MINUTE_CODE_MAPPING[i];
			if (c < 128) REVERSE_MINUTE[c] = i; // 0 to 59
		}

		Arrays.fill(REVERSE_SECOND, -1);
		for (int i = 0; i < SECOND_CODE_MAPPING.length; i++) {
			char c = SECOND_CODE_MAPPING[i];
			if (c < 128) REVERSE_SECOND[c] = i; // 0 to 59
		}

		// 14-char reverse lookup tables initialization
		Arrays.fill(REVERSE_PLANT_14, -1);
		for (int i = 0; i < PLANT_14_CODE_MAP.length; i++) {
			char c = PLANT_14_CODE_MAP[i];
			if (c < 128) REVERSE_PLANT_14[c] = i + 1; // 1 to 50
		}

		Arrays.fill(REVERSE_LINE_14, -1);
		for (int i = 0; i < LINE_14_CODE_MAP.length; i++) {
			char c = LINE_14_CODE_MAP[i];
			if (c < 128) REVERSE_LINE_14[c] = i + 1; // 1 to 50
		}

		Arrays.fill(REVERSE_YEAR_14, -1);
		for (int i = 0; i < YEAR_14_CODE_MAP.length; i++) {
			char c = YEAR_14_CODE_MAP[i];
			if (c < 128) REVERSE_YEAR_14[c] = 2026 + i; // 2026 to 2100
		}

		Arrays.fill(REVERSE_BASE62, -1);
		for (int i = 0; i < BASE62_ALPHABET.length; i++) {
			char c = BASE62_ALPHABET[i];
			if (c < 128) REVERSE_BASE62[c] = i; // 0 to 61
		}
	}

	/**
	 * Generates exactly 6-character compact encoded timestamp component (s3).
	 * Format:
	 *   Char 0: Year (2020..2100 mapped via YEAR_CODE_MAPPING)
	 *   Char 1: Month (1..12 mapped to 'A'..'L')
	 *   Char 2: Date (1..31 mapped to 'A'..'Z', 'a'..'e')
	 *   Char 3: Hour (0..23 mapped to '0'..'9', 'A'..'N')
	 *   Char 4: Minute (0..59 mapped to '0'..'9', 'A'..'Z', 'a'..'x')
	 *   Char 5: Second (0..59 mapped to '0'..'9', 'A'..'Z', 'a'..'x')
	 * Total = 6 characters. Free of '#'.
	 */
	public static String generateTimestampCode() {
		return generateTimestampCode(Calendar.getInstance());
	}

	public static String generateTimestampCode(Date date) {
		if (date == null) {
			date = new Date();
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		return generateTimestampCode(cal);
	}

	public static String generateTimestampCode(Calendar cal) {
		if (cal == null) {
			cal = Calendar.getInstance();
		}
		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH) + 1; // 1-12
		int date = cal.get(Calendar.DAY_OF_MONTH); // 1-31
		int hour = cal.get(Calendar.HOUR_OF_DAY); // 0-23
		int minute = cal.get(Calendar.MINUTE); // 0-59
		int second = cal.get(Calendar.SECOND); // 0-59
		return generateTimestampCode(year, month, date, hour, minute, second);
	}

	public static String generateTimestampCode(int year, int month, int date, int hour, int minute, int second) {
		int yearOffset = year - 2020;
		if (yearOffset < 0) {
			yearOffset = 0;
		} else if (yearOffset >= YEAR_CODE_MAPPING.length) {
			yearOffset = YEAR_CODE_MAPPING.length - 1;
		}

		if (month < 1) month = 1;
		else if (month > 12) month = 12;

		if (date < 1) date = 1;
		else if (date > 31) date = 31;

		if (hour < 0) hour = 0;
		else if (hour > 23) hour = 23;

		if (minute < 0) minute = 0;
		else if (minute > 59) minute = 59;

		if (second < 0) second = 0;
		else if (second > 59) second = 59;

		char[] s3 = new char[6];
		s3[0] = YEAR_CODE_MAPPING[yearOffset];
		s3[1] = MONTH_CODE_MAPPING[month - 1];
		s3[2] = DATE_CODE_MAPPING[date - 1];
		s3[3] = HOUR_CODE_MAPPING[hour];
		s3[4] = MINUTE_CODE_MAPPING[minute];
		s3[5] = SECOND_CODE_MAPPING[second];

		return new String(s3);
	}

	/**
	 * Decodes s3 timestamp component back into constituent integer parts.
	 * Reversible and deterministic.
	 */
	public static Map<String, Integer> decodeTimestampCode(String s3) {
		if (s3 == null || s3.length() != 6) {
			return null;
		}
		char cYear = s3.charAt(0);
		char cMonth = s3.charAt(1);
		char cDate = s3.charAt(2);
		char cHour = s3.charAt(3);
		char cMinute = s3.charAt(4);
		char cSecond = s3.charAt(5);

		if (cYear >= 128 || cMonth >= 128 || cDate >= 128 || cHour >= 128 || cMinute >= 128 || cSecond >= 128) {
			return null;
		}

		int yearOffset = REVERSE_YEAR[cYear];
		int month = REVERSE_MONTH[cMonth];
		int date = REVERSE_DATE[cDate];
		int hour = REVERSE_HOUR[cHour];
		int minute = REVERSE_MINUTE[cMinute];
		int second = REVERSE_SECOND[cSecond];

		if (yearOffset < 0 || month < 0 || date < 0 || hour < 0 || minute < 0 || second < 0) {
			return null;
		}

		Map<String, Integer> result = new HashMap<>();
		result.put("year", 2020 + yearOffset);
		result.put("month", month);
		result.put("date", date);
		result.put("hour", hour);
		result.put("minute", minute);
		result.put("second", second);
		return result;
	}

	public static boolean isValidTimestampCode(String s3) {
		return decodeTimestampCode(s3) != null;
	}

	/**
	 * Extracts s1 (6 characters) from either a 24-char legacy UID or a 30-char new UID.
	 */
	public static String extractS1FromUID(String uid) {
		if (uid == null || uid.length() < 24) {
			return null;
		}
		char c = uid.charAt(3);
		int b = c - 'A';
		if (b < 4 || b + 6 > 24) {
			return null;
		}
		return uid.substring(b, b + 6);
	}

	/**
	 * Extracts s3 (6 characters) from a 30-char UID.
	 */
	public static String extractS3FromUID(String uid) {
		if (uid == null || uid.length() < 30) {
			return null;
		}
		return uid.substring(24, 30);
	}

	/**
	 * Validates whether a UID matches the new 14-character format, legacy 24-character
	 * format, or 30-character format.
	 * Strictly rejects '#' and whitespace.
	 */
	public static boolean isValidUID(String uid) {
		if (uid == null) {
			return false;
		}
		if (uid.contains("#")) {
			return false;
		}
		if (uid.contains(" ") || uid.contains("\t") || uid.contains("\n") || uid.contains("\r")) {
			return false;
		}
		int len = uid.length();
		if (len == 14) {
			return isValid14CharacterUid(uid);
		}
		if (len == 24 || len == 30) {
			return extractS1FromUID(uid) != null;
		}
		return false;
	}

	// =========================================================================
	// 14-CHARACTER UID ENCODING, DECODING & VALIDATION METHODS
	// Structure: [VERSION:1][PLANT:1][LINE:1][YEAR:1][MONTH:1][DATE:1][TIME:3][RANDOM:5]
	// Total = 14 characters.
	// =========================================================================

	/**
	 * Encodes version V1..V9 into a single character '1'..'9'.
	 */
	public static char encodeVersion14(int version) {
		if (version < 1 || version > 9) {
			throw new IllegalArgumentException("Version must be between 1 and 9 (V1-V9): " + version);
		}
		return (char) ('0' + version);
	}

	/**
	 * Decodes single character version code back to integer 1..9.
	 */
	public static int decodeVersion14(char c) {
		if (c >= '1' && c <= '9') {
			return c - '0';
		}
		throw new IllegalArgumentException("Invalid version character: " + c);
	}

	/**
	 * Helper to parse numeric part of codes like "P1", "p1", "L50", or raw integers "1".
	 */
	public static int parseCodeNumber(String str, String prefix) {
		if (str == null || str.trim().isEmpty()) {
			throw new IllegalArgumentException("Code string cannot be null or empty");
		}
		str = str.trim();
		if (str.toUpperCase().startsWith(prefix.toUpperCase())) {
			str = str.substring(prefix.length());
		}
		return Integer.parseInt(str);
	}

	/**
	 * Encodes plant ID ("P1".."P50" or "1".."50") into 1 safe alphanumeric character.
	 * P1..P26 -> 'A'..'Z', P27..P50 -> 'a'..'x'.
	 */
	public static char encodePlantCode14(String plantId) {
		int plantNum = parseCodeNumber(plantId, "P");
		return encodePlantCode14(plantNum);
	}

	public static char encodePlantCode14(int plantNum) {
		if (plantNum < 1 || plantNum > 50) {
			throw new IllegalArgumentException("Plant number must be between 1 and 50 (P1-P50): " + plantNum);
		}
		return PLANT_14_CODE_MAP[plantNum - 1];
	}

	public static String decodePlantCode14(char c) {
		if (c < 128 && REVERSE_PLANT_14[c] != -1) {
			return "P" + REVERSE_PLANT_14[c];
		}
		throw new IllegalArgumentException("Invalid plant character: " + c);
	}

	public static int decodePlantNumber14(char c) {
		if (c < 128 && REVERSE_PLANT_14[c] != -1) {
			return REVERSE_PLANT_14[c];
		}
		throw new IllegalArgumentException("Invalid plant character: " + c);
	}

	/**
	 * Encodes line ID ("L1".."L50" or "1".."50") into 1 safe alphanumeric character.
	 * L1..L26 -> 'A'..'Z', L27..L50 -> 'a'..'x'.
	 */
	public static char encodeLineCode14(String lineId) {
		int lineNum = parseCodeNumber(lineId, "L");
		return encodeLineCode14(lineNum);
	}

	public static char encodeLineCode14(int lineNum) {
		if (lineNum < 1 || lineNum > 50) {
			throw new IllegalArgumentException("Line number must be between 1 and 50 (L1-L50): " + lineNum);
		}
		return LINE_14_CODE_MAP[lineNum - 1];
	}

	public static String decodeLineCode14(char c) {
		if (c < 128 && REVERSE_LINE_14[c] != -1) {
			return "L" + REVERSE_LINE_14[c];
		}
		throw new IllegalArgumentException("Invalid line character: " + c);
	}

	public static int decodeLineNumber14(char c) {
		if (c < 128 && REVERSE_LINE_14[c] != -1) {
			return REVERSE_LINE_14[c];
		}
		throw new IllegalArgumentException("Invalid line character: " + c);
	}

	/**
	 * Encodes year 2026..2100 (75 years) into exactly 1 character.
	 * Strictly NO '#'. Safe alphanumeric and URL-approved characters.
	 */
	public static char encodeYearCode14(int year) {
		if (year < 2026 || year > 2100) {
			throw new IllegalArgumentException("Year out of supported range [2026, 2100]: " + year);
		}
		return YEAR_14_CODE_MAP[year - 2026];
	}

	public static int decodeYearCode14(char c) {
		if (c < 128 && REVERSE_YEAR_14[c] != -1) {
			return REVERSE_YEAR_14[c];
		}
		throw new IllegalArgumentException("Invalid year character: " + c);
	}

	/**
	 * Encodes month 1..12 into 1 character ('A'..'L').
	 */
	public static char encodeMonthCode14(int month) {
		if (month < 1 || month > 12) {
			throw new IllegalArgumentException("Month must be between 1 and 12: " + month);
		}
		return MONTH_14_CODE_MAP[month - 1];
	}

	public static int decodeMonthCode14(char c) {
		if (c >= 'A' && c <= 'L') {
			return c - 'A' + 1;
		}
		throw new IllegalArgumentException("Invalid month character: " + c);
	}

	/**
	 * Encodes date 1..31 into 1 character ('A'..'Z' for 1..26, 'a'..'e' for 27..31).
	 */
	public static char encodeDateCode14(int date) {
		if (date < 1 || date > 31) {
			throw new IllegalArgumentException("Date must be between 1 and 31: " + date);
		}
		return DATE_14_CODE_MAP[date - 1];
	}

	public static int decodeDateCode14(char c) {
		if (c >= 'A' && c <= 'Z') {
			return c - 'A' + 1;
		}
		if (c >= 'a' && c <= 'e') {
			return c - 'a' + 27;
		}
		throw new IllegalArgumentException("Invalid date character: " + c);
	}

	/**
	 * Compact deterministic 3-character time encoding (Base-62).
	 *
	 * Mathematical verification:
	 * A full day has 86,400 seconds (24 * 3600).
	 * 3 characters in Base-62 represent 62^3 = 238,328 states.
	 * Since 86,400 <= 238,328, second-of-day (0..86,399) fits 100% losslessly
	 * and deterministically into exactly 3 Base-62 characters.
	 * Full millisecond precision (86,400,000 ms) would require 5 characters (62^5 = 916,132,832).
	 * Uniqueness within the current second is guaranteed by the 5-character Base-62 random code
	 * (916,132,832 combinations per second) and database uniqueness check.
	 */
	public static String generateTimeCode3(int hour, int minute, int second) {
		if (hour < 0 || hour > 23) throw new IllegalArgumentException("Hour must be 0-23: " + hour);
		if (minute < 0 || minute > 59) throw new IllegalArgumentException("Minute must be 0-59: " + minute);
		if (second < 0 || second > 59) throw new IllegalArgumentException("Second must be 0-59: " + second);

		int totalSeconds = hour * 3600 + minute * 60 + second;
		char[] tc = new char[3];
		tc[0] = BASE62_ALPHABET[totalSeconds / 3844];
		tc[1] = BASE62_ALPHABET[(totalSeconds / 62) % 62];
		tc[2] = BASE62_ALPHABET[totalSeconds % 62];
		return new String(tc);
	}

	public static Map<String, Integer> decodeTimeCode3(String timeCode3) {
		if (timeCode3 == null || timeCode3.length() != 3) {
			return null;
		}
		char c0 = timeCode3.charAt(0);
		char c1 = timeCode3.charAt(1);
		char c2 = timeCode3.charAt(2);
		if (c0 >= 128 || c1 >= 128 || c2 >= 128) return null;
		int v0 = REVERSE_BASE62[c0];
		int v1 = REVERSE_BASE62[c1];
		int v2 = REVERSE_BASE62[c2];
		if (v0 < 0 || v1 < 0 || v2 < 0) return null;

		int totalSeconds = v0 * 3844 + v1 * 62 + v2;
		if (totalSeconds >= 86400) return null;

		int hour = totalSeconds / 3600;
		int minute = (totalSeconds % 3600) / 60;
		int second = totalSeconds % 60;

		Map<String, Integer> map = new HashMap<>();
		map.put("hour", hour);
		map.put("minute", minute);
		map.put("second", second);
		map.put("totalSeconds", totalSeconds);
		return map;
	}

	/**
	 * Generates exactly 5 random alphanumeric characters using SecureRandom from Base-62.
	 * 62^5 = 916,132,832 combinations. Strictly NO '#'.
	 */
	public static String generateRandomCode5() {
		char[] chars = new char[5];
		for (int i = 0; i < 5; i++) {
			chars[i] = BASE62_ALPHABET[SECURE_RANDOM.nextInt(62)];
		}
		return new String(chars);
	}

	/**
	 * Generates a complete 14-character UID with exact component inputs.
	 * [VERSION:1][PLANT:1][LINE:1][YEAR:1][MONTH:1][DATE:1][TIME:3][RANDOM:5] = 14
	 */
	public static String generate14CharacterUid(int version, String plantId, String lineId, int year,
	                                           int month, int date, int hour, int minute, int second) {
		char v = encodeVersion14(version);
		char p = encodePlantCode14(plantId);
		char l = encodeLineCode14(lineId);
		char y = encodeYearCode14(year);
		char m = encodeMonthCode14(month);
		char d = encodeDateCode14(date);
		String t = generateTimeCode3(hour, minute, second);
		String r = generateRandomCode5();

		char[] uid = new char[14];
		uid[0] = v;
		uid[1] = p;
		uid[2] = l;
		uid[3] = y;
		uid[4] = m;
		uid[5] = d;
		uid[6] = t.charAt(0);
		uid[7] = t.charAt(1);
		uid[8] = t.charAt(2);
		uid[9] = r.charAt(0);
		uid[10] = r.charAt(1);
		uid[11] = r.charAt(2);
		uid[12] = r.charAt(3);
		uid[13] = r.charAt(4);
		return new String(uid);
	}

	public static String generate14CharacterUid(int version, String plantId, String lineId, int year, Date date) {
		if (date == null) {
			date = new Date();
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		int m = cal.get(Calendar.MONTH) + 1;
		int d = cal.get(Calendar.DAY_OF_MONTH);
		int hour = cal.get(Calendar.HOUR_OF_DAY);
		int min = cal.get(Calendar.MINUTE);
		int sec = cal.get(Calendar.SECOND);
		return generate14CharacterUid(version, plantId, lineId, year, m, d, hour, min, sec);
	}

	public static String generate14CharacterUid(int version, String plantId, String lineId, int year) {
		return generate14CharacterUid(version, plantId, lineId, year, new Date());
	}

	/**
	 * Fast generator that accepts pre-computed prefix6 and timeCode3, generating only the
	 * 5-character random component for high-throughput batch generation.
	 */
	public static String generate14CharacterUidFast(String prefix6, String timeCode3) {
		char[] uid = new char[14];
		uid[0] = prefix6.charAt(0);
		uid[1] = prefix6.charAt(1);
		uid[2] = prefix6.charAt(2);
		uid[3] = prefix6.charAt(3);
		uid[4] = prefix6.charAt(4);
		uid[5] = prefix6.charAt(5);
		uid[6] = timeCode3.charAt(0);
		uid[7] = timeCode3.charAt(1);
		uid[8] = timeCode3.charAt(2);
		for (int i = 0; i < 5; i++) {
			uid[9 + i] = BASE62_ALPHABET[SECURE_RANDOM.nextInt(62)];
		}
		return new String(uid);
	}

	/**
	 * Decodes 14-character UID into constituent components.
	 */
	public static Map<String, Object> decode14CharacterUid(String uid) {
		if (uid == null || uid.length() != 14) {
			return null;
		}
		if (uid.contains("#") || uid.contains(" ")) {
			return null;
		}
		try {
			char vChar = uid.charAt(0);
			char pChar = uid.charAt(1);
			char lChar = uid.charAt(2);
			char yChar = uid.charAt(3);
			char mChar = uid.charAt(4);
			char dChar = uid.charAt(5);
			String timeCode = uid.substring(6, 9);
			String randomCode = uid.substring(9, 14);

			int version = decodeVersion14(vChar);
			String plant = decodePlantCode14(pChar);
			String line = decodeLineCode14(lChar);
			int year = decodeYearCode14(yChar);
			int month = decodeMonthCode14(mChar);
			int date = decodeDateCode14(dChar);
			Map<String, Integer> time = decodeTimeCode3(timeCode);
			if (time == null) {
				return null;
			}

			for (int i = 0; i < 5; i++) {
				char rc = randomCode.charAt(i);
				if (rc >= 128 || REVERSE_BASE62[rc] == -1) {
					return null;
				}
			}

			Map<String, Object> map = new LinkedHashMap<>();
			map.put("version", version);
			map.put("plant", plant);
			map.put("line", line);
			map.put("year", year);
			map.put("month", month);
			map.put("date", date);
			map.put("hour", time.get("hour"));
			map.put("minute", time.get("minute"));
			map.put("second", time.get("second"));
			map.put("random", randomCode);
			return map;
		} catch (Exception e) {
			return null;
		}
	}

	public static boolean isValid14CharacterUid(String uid) {
		return decode14CharacterUid(uid) != null;
	}

	/**
	 * Generates a 30-character UID with the new s3 timestamp component.
	 * Prefix (4 chars) + s1 (6 chars) + s2 (14 chars) + s3 (6 chars) = 30 characters.
	 */
	public static String getUIDWithDynamicKeyIndex(String genby, String vn, String vc, String s1, String s2) {
		return getUIDWithDynamicKeyIndex(genby, vn, vc, s1, s2, generateTimestampCode());
	}

	/**
	 * Generates a 30-character UID with a provided or generated s3 timestamp component.
	 */
	public static String getUIDWithDynamicKeyIndex(String genby, String vn, String vc, String s1, String s2, String s3) {
		if (s3 == null || s3.trim().isEmpty() || s3.length() != 6) {
			s3 = generateTimestampCode();
		}
		String base24 = getUIDWithDynamicKeyIndex24(genby, vn, vc, s1, s2);
		return base24 + s3;
	}

	/**
	 * Existing legacy 24-character UID generation logic preserved for backward compatibility.
	 */
	public static String getUIDWithDynamicKeyIndex24(String genby, String vn, String vc, String s1, String s2) {
		String s[] = new String[24];
		s[0] = genby;
		s[1] = vn;
		s[2] = vc;
		StringBuffer sb = new StringBuffer();

		int min = 5;
		int max = 19;
		int b = (int) (Math.random() * (max - min + 1) + min);
		b--;
		int rem = b % 26;
		char c = (char) ((int) 'A' + rem);
		s[3] = "" + c;

		int j = 0;
		for (int i = b; i <= b + 5; i++) {
			s[i] = "" + s1.charAt(j);
			j++;
		}

		int x = 0;
		for (int i = 0; i <= s.length - 1; i++) {
			if (s[i] != null) {
			} else {
				s[i] = "" + s2.charAt(x);
				x++;
			}
			sb.append(s[i]);
		}
		return sb.toString();
	}
      


    	public static synchronized String generateSecretRandomNumber()
    	{
    	    int sequence = SECRET_RANDOM_SEQUENCE.incrementAndGet();

    	    if (sequence > SECRET_RANDOM_MAX_SEQUENCE)
    	    {
    	        SECRET_RANDOM_SEQUENCE.set(1);
    	        sequence = 1;

    	        CURRENT_SECRET_RANDOM_PREFIX =
    	                generateSecretRandomPrefix();
    	    }

    	    if (CURRENT_SECRET_RANDOM_PREFIX == null)
    	    {
    	        CURRENT_SECRET_RANDOM_PREFIX =
    	                generateSecretRandomPrefix();
    	    }

    	    return CURRENT_SECRET_RANDOM_PREFIX + sequence;
    	}
//    	public static synchronized String generateSecretRandomNumber() {
//
//    	    /*
//    	     * =========================================================
//    	     * GET NEXT SEQUENCE NUMBER
//    	     * =========================================================
//    	     */
//
//    	    int sequence =
//    	            SECRET_RANDOM_SEQUENCE.incrementAndGet();
//
//
//    	    /*
//    	     * =========================================================
//    	     * AFTER 100
//    	     *
//    	     * Generate a new secret prefix and start
//    	     * sequence again from 1.
//    	     * =========================================================
//    	     */
//
//    	    if (sequence > SECRET_RANDOM_MAX_SEQUENCE) {
//
//    	        SECRET_RANDOM_SEQUENCE.set(1);
//
//    	        sequence = 1;
//    	    }
//
//
//    	    /*
//    	     * =========================================================
//    	     * GENERATE SECRET PREFIX
//    	     * =========================================================
//    	     */
//
//    	    String secretPrefix =
//    	            generateSecretRandomPrefix();
//
//
//    	    /*
//    	     * =========================================================
//    	     * FINAL RANDOM NUMBER
//    	     * =========================================================
//    	     */
//
//    	    return secretPrefix + sequence;
//    	}
    	private static String generateSecretRandomPrefix() {

    	    /*
    	     * Characters used for secret prefix.
    	     *
    	     * Includes:
    	     * Numbers
    	     * Uppercase
    	     * Lowercase
    	     * Special characters
    	     */

    	    String secretCharacters =
    	            "0123456789"
    	            + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    	            + "abcdefghijklmnopqrstuvwxyz"
    	            + "@A$%&*()_";


    	    final int PREFIX_LENGTH = 8;

    	    SecureRandom random =
    	            new SecureRandom();

    	    StringBuilder prefix =
    	            new StringBuilder(PREFIX_LENGTH);


    	    for (int i = 0; i < PREFIX_LENGTH; i++) {

    	        int randomIndex =
    	                random.nextInt(
    	                        secretCharacters.length());

    	        prefix.append(
    	                secretCharacters.charAt(randomIndex));
    	    }


    	    return prefix.toString();
    	}
}
