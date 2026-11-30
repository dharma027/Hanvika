package com.hanvika.utils;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;

public class SFTPUtils {
	private static final Log LOG = LogFactory.getLog(SFTPUtils.class);
	private  static String remoteHost;
	private static String username;
	private static String password;
	private static int port;
	private static String cortovaSheedsFilePath;
	private static Properties properties = new Properties();
	static
    {
		
        try
        {
        	properties.load(SFTPUtils.class.getClassLoader().getResourceAsStream("appConfig.properties"));
        	remoteHost=properties.getProperty("sftp.remoteHost");
        	username=properties.getProperty("sftp.username");
        	password=properties.getProperty("sftp.password");
        	port=Integer.parseInt(properties.getProperty("sftp.port"));
        	cortovaSheedsFilePath=properties.getProperty("cortovaSheedsFilePath");
        	LOG.info("sftp.remoteHost:::"+remoteHost);
        	LOG.info("sftp.username:::"+username);
        	LOG.info("sftp.password:::"+password);
        	LOG.info("sftp.port"+port);
        	LOG.info("cortovaSheedsFilePath"+cortovaSheedsFilePath);
        	
        } catch (Exception e)
        {
            LOG.info(e.getCause(), e);
        }
    }
	
	public static ChannelSftp setupJsch() throws JSchException {
		try {
			LOG.info("==USERNAME=="+username);
			LOG.info("==HOST NAME=="+remoteHost);
			LOG.info("==PORT=="+port);
	    JSch jsch = new JSch();
	    jsch.setKnownHosts("");
	    Session jschSession = jsch.getSession(username, remoteHost,port);
	    jschSession.setPassword(password);
	    java.util.Properties config = new java.util.Properties(); 
	    config.put("StrictHostKeyChecking", "no");
	    jschSession.setConfig(config);
	    jschSession.connect();
	    return (ChannelSftp) jschSession.openChannel("sftp");
		}
		catch (Exception e)
        {
            LOG.info(e.getStackTrace(), e);
            return null;
        }

	}
	
	public static String copyFileLocalToFileSFTPServer(String localFilePath,String remoteFilePath,String fileName)
	{
		String sftpFilePath ="Error";
	    try 
	    {
	    	Calendar cal = Calendar.getInstance();
			 DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
			 cal.add(Calendar.DATE, -1);
			 String previousDate =dateFormat.format(cal.getTime());
	    	LOG.info("=copyFileLocalToFileSFTPServer==");
	    	LOG.info("=LOCAL_PATH=="+localFilePath);
	    	LOG.info("=REMOTE_PATH=="+remoteFilePath);
	    	ChannelSftp channelSftp = setupJsch();
		    channelSftp.connect();
	        // transfer file from local to remote server
		    LOG.info("=CHANNEL_CONNECTED==");
		    //String dir=curDate;
            try {
            channelSftp.stat(remoteFilePath+previousDate);
            }
            catch(Exception e) {
                LOG.info("CREATED_FOLDER");
                channelSftp.mkdir(remoteFilePath+previousDate);
            }
            sftpFilePath = remoteFilePath+previousDate+"/"+fileName;
	        channelSftp.put(localFilePath,sftpFilePath);
	        LOG.info("=AFTER_CHANNEL_CONNECTED==");
	        channelSftp.exit();
	        // download file from remote server to local
	        // channelSftp.get(remoteFile, localFile);
	        channelSftp.exit();
	    } catch (JSchException | SftpException e) {
	        LOG.info(""+e.getStackTrace(),e);
	    } 
	    return sftpFilePath;
	}
	
	
	
	
	
	
	
  
}
