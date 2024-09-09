package com.gtaf.globallogic.website.poc.common;

import com.gl.testngfw.email.MailSender;
import com.gl.testngfw.utility.Util;

import java.io.File;
import java.io.IOException;

public class SendMail extends MailSender {
    public static void main(String[] args) {
        try {
            sendMail(Util.getRecentExecutionDirectory(System.getProperty("user.dir")+File.separator +"Reports")+ File.separator + "Execution_Report.html");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
