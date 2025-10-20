package org.example.modelos;

import lombok.Data;

@Data
public class CrashReports {
   private String timestamp;
   private String appName;
   private String errorCode;
   private String errorMessage;
   private String stackTrace;
   private String deviceModel;
   private String osVersion;
}
