package com.hanvika.components;

import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component
public class ObjectSizeFetcher 
{
	private static final Log LOG = LogFactory.getLog(ObjectSizeFetcher.class);
	
	public static String getSizeOfObject(String object)
	{
		try
		{
			ByteArrayOutputStream ostream = new ByteArrayOutputStream();
            ObjectOutputStream obStream = new ObjectOutputStream(ostream);
            obStream.writeObject(object);
            byte[] rawObject = ostream.toByteArray();
            int size = rawObject.length;
//            String objectSize = String.valueOf(((double)(size/1024)));//to convert into KB
            ostream.close();
			return String.valueOf(size);
		}
		catch(Exception e)
		{
			LOG.info(e.getCause(), e);
			return null;
		}
	}

}
