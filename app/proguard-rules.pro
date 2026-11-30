# ProGuard / R8 aggressive shrinking rules for FTP PC & Apache MINA FtpServer
-dontwarn java.nio.file.**
-dontwarn javax.naming.**
-dontwarn org.apache.ftpserver.**
-dontwarn org.apache.mina.**
-dontwarn org.slf4j.**
-dontwarn org.springframework.**
-dontwarn org.apache.log4j.**

-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int i(...);
    public static int w(...);
    public static int d(...);
}

# Only keep classes instantiated via reflection in Apache MINA NIO pool
-keep class org.apache.mina.transport.socket.nio.NioProcessor {
    public <init>(java.util.concurrent.ExecutorService);
    public <init>(java.util.concurrent.Executor);
}
