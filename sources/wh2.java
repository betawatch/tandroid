// default package

import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import org.telegram.messenger.a;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wh2 extends io7 {
    public static final yh2 l;
    public static final HashMap m;
    public final ExtendedDefaultDataSourceFactory e;
    public final zw1 f;
    public final jri g;
    public final HashMap h;
    public Pair i;
    public boolean j;
    public final AtomicInteger k;

    static {
        yh2 yh2Var = new yh2(new xh2("image/png", Uri.parse("file:///android_asset/cast/default.png"), "/assets/default"));
        l = yh2Var;
        yh2[] yh2VarArr = {yh2Var};
        HashMap hashMap = new HashMap();
        m = hashMap;
        yh2 yh2Var2 = yh2VarArr[0];
        hashMap.put(yh2Var2.d, yh2Var2);
    }

    public wh2() {
        this.c = new hh2((byte) 5);
        this.h = new HashMap();
        this.i = null;
        this.j = false;
        this.k = new AtomicInteger();
        this.f = new zw1((byte) 16);
        this.g = new jri((byte) 20);
        this.e = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
    }

    public static String h() {
        int ipAddress = ((WifiManager) a.b.getSystemService("wifi")).getConnectionInfo().getIpAddress();
        if (ipAddress == 0) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        if (nextElement.isSiteLocalAddress()) {
                            byte[] address = nextElement.getAddress();
                            ipAddress = ((address[0] + ConnectionsManager.USE_IPV4_ONLY) % 256) + (((address[1] + ConnectionsManager.USE_IPV4_ONLY) % 256) << 8) + (((address[2] + ConnectionsManager.USE_IPV4_ONLY) % 256) << 16) + (((address[3] + ConnectionsManager.USE_IPV4_ONLY) % 256) << 24);
                        }
                    }
                }
            } catch (SocketException e) {
                qe4.g(e, true);
            }
        }
        return (String.valueOf(ipAddress & ws7.d4) + '.' + ((ipAddress >> 8) & ws7.d4) + '.' + ((ipAddress >> 16) & ws7.d4) + '.' + ((ipAddress >> 24) & ws7.d4)).concat(":61578");
    }

    public static String i(String str, String str2) {
        return zo6.o("http://", str, str2);
    }

    @Override // io7
    public final go7 d(qz1 qz1Var) {
        String str;
        int incrementAndGet = this.k.incrementAndGet();
        StringBuilder n = loa.n(incrementAndGet, "Request ", " ");
        switch (qz1Var.c) {
            case 1:
                str = "GET";
                break;
            case 2:
                str = "PUT";
                break;
            case 3:
                str = "POST";
                break;
            case 4:
                str = "DELETE";
                break;
            case 5:
                str = "HEAD";
                break;
            case 6:
                str = "OPTIONS";
                break;
            case 7:
                str = "TRACE";
                break;
            case 8:
                str = "CONNECT";
                break;
            case 9:
                str = "PATCH";
                break;
            case 10:
                str = "PROPFIND";
                break;
            case 11:
                str = "PROPPATCH";
                break;
            case 12:
                str = "MKCOL";
                break;
            case 13:
                str = "MOVE";
                break;
            case 14:
                str = "COPY";
                break;
            case 15:
                str = "LOCK";
                break;
            case 16:
                str = "UNLOCK";
                break;
            default:
                str = "null";
                break;
        }
        n.append(str);
        n.append(" ");
        n.append((String) qz1Var.g);
        n.append(" ");
        n.append((String) ((HashMap) qz1Var.i).get("range"));
        Log.d("CAST_SERVER", n.toString());
        try {
            go7 j = j(qz1Var);
            gz1 gz1Var = j.e;
            gz1Var.put("Access-Control-Allow-Origin", "*");
            gz1Var.put("Access-Control-Max-Age", "3628800");
            gz1Var.put("Access-Control-Allow-Methods", "*");
            gz1Var.put("Access-Control-Allow-Headers", "*");
            return j;
        } catch (Throwable unused) {
            Log.d("CAST_SERVER", "Error " + incrementAndGet);
            go7 b = io7.b(29, "text/plain", "Error reading file");
            gz1 gz1Var2 = b.e;
            gz1Var2.put("Access-Control-Allow-Origin", "*");
            gz1Var2.put("Access-Control-Max-Age", "3628800");
            gz1Var2.put("Access-Control-Allow-Methods", "*");
            gz1Var2.put("Access-Control-Allow-Headers", "*");
            return b;
        }
    }

    public final void g() {
        boolean isEmpty = this.h.isEmpty();
        boolean z = this.j;
        if (!isEmpty) {
            if (z) {
                return;
            }
            try {
                e();
                this.j = true;
                return;
            } catch (IOException e) {
                une.c(e);
                return;
            }
        }
        if (z) {
            try {
                io7.c(this.a);
                ArrayList arrayList = new ArrayList((List) this.c.c);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    do7 do7Var = (do7) obj;
                    io7.c(do7Var.a);
                    io7.c(do7Var.b);
                }
                Thread thread = this.b;
                if (thread != null) {
                    thread.join();
                }
            } catch (Exception e2) {
                io7.d.log(Level.SEVERE, "Could not stop all connections", (Throwable) e2);
            }
            this.j = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final go7 j(qz1 qz1Var) {
        String str;
        wz0 wz0Var;
        long j;
        long j2;
        go7 b;
        long parseLong;
        long j3;
        long j4;
        String str2 = (String) ((HashMap) qz1Var.i).get("host");
        StringBuilder l2 = c50.l("http://", str2);
        l2.append((String) qz1Var.g);
        String path = Uri.parse(l2.toString()).getPath();
        if (qp8.c(6, qz1Var.c)) {
            return io7.b(2, "text/plain", "");
        }
        boolean equals = TextUtils.equals(path, "/");
        HashMap hashMap = this.h;
        HashMap hashMap2 = m;
        int i = 0;
        if (equals) {
            StringBuilder sb = new StringBuilder();
            if (this.i != null) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(i(str2, (String) this.i.first));
            }
            while (i < 2) {
                for (Map.Entry entry : (i == 0 ? hashMap2 : hashMap).entrySet()) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(i(str2, (String) entry.getKey()));
                    dx6 dx6Var = ((yh2) entry.getValue()).b;
                    if (dx6Var != null) {
                        Bundle bundle = dx6Var.b;
                        dx6.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string = bundle.getString("com.google.android.gms.cast.metadata.TITLE");
                        dx6.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                        String string2 = bundle.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                        if (string != null) {
                            sb.append(' ');
                            sb.append(string);
                        }
                        if (string2 != null) {
                            sb.append(" [");
                            sb.append(string2);
                            sb.append(']');
                        }
                    }
                }
                i++;
            }
            return io7.b(2, "text/plain", sb.toString());
        }
        yh2 yh2Var = (yh2) hashMap2.get(path);
        if (yh2Var == null) {
            yh2Var = (yh2) hashMap.get(path);
        }
        if (yh2Var == null) {
            Pair pair = this.i;
            File file = (pair == null || !((String) pair.first).equalsIgnoreCase(path)) ? null : (File) this.i.second;
            return file != null ? new go7(2, "image/jpeg", new BufferedInputStream(new FileInputStream(file)), file.length()) : io7.b(16, "text/plain", "file not found");
        }
        Uri uri = yh2Var.c;
        String str3 = (String) ((HashMap) qz1Var.i).get("host");
        String str4 = yh2Var.a;
        if (uri.toString().startsWith("data:application/x-mpegurl;base64,")) {
            return io7.b(2, str4, new String(Base64.decode(uri.toString().substring(34), 0)).replaceAll("mtproto:", i(str3, "/mtproto_")));
        }
        t73 createDataSource = (uri.toString().startsWith("file://") ? uri.toString().startsWith("file:///android_asset/") ? this.f : this.g : this.e).createDataSource();
        Map map = Collections.EMPTY_MAP;
        long j5 = 0;
        long j6 = -1;
        long open = createDataSource.open(new z73(uri, 1, null, map, 0L, -1L, null, 0));
        createDataSource.close();
        boolean equals2 = TextUtils.equals(str4, "application/x-mpegURL");
        if (!equals2) {
            String str5 = (String) ((HashMap) qz1Var.i).get("range");
            if (!TextUtils.isEmpty(str5)) {
                String substring = str5.trim().substring(6);
                if (substring.startsWith("-")) {
                    parseLong = open - 1;
                    j3 = parseLong - Long.parseLong(substring.substring(1));
                } else {
                    String[] split = substring.split("-");
                    long parseLong2 = Long.parseLong(split[0]);
                    parseLong = split.length > 1 ? Long.parseLong(split[1]) : open - 1;
                    j3 = parseLong2;
                }
                long j7 = open - 1;
                if (parseLong > j7) {
                    str = "";
                    j4 = j7;
                } else {
                    str = "";
                    j4 = parseLong;
                }
                wz0Var = new wz0(j3, j4);
                if (wz0Var == null) {
                    long j8 = wz0Var.b;
                    long j9 = wz0Var.a;
                    j6 = (j8 - j9) + 1;
                    j5 = j9;
                    j = j6;
                } else {
                    j = open;
                }
                if (!equals2) {
                    int i2 = (int) j;
                    byte[] bArr = new byte[i2];
                    createDataSource.open(new z73(uri, 1, null, map, j5, j6, null, 0));
                    createDataSource.read(bArr, 0, i2);
                    createDataSource.close();
                    return io7.b(2, str4, new String(bArr).replaceAll("mtproto:", i(str3, "/mtproto_")));
                }
                if (j != 0) {
                    j2 = open;
                    b = new go7(wz0Var != null ? 6 : 2, yh2Var.a, new vh2(createDataSource, new z73(uri, 1, null, map, j5, j6, null, 0)), j);
                } else {
                    j2 = open;
                    b = io7.b(5, str4, str);
                }
                go7 go7Var = b;
                if (wz0Var != null) {
                    go7Var.e.put("Content-Range", "bytes " + wz0Var.a + "-" + wz0Var.b + "/" + j2);
                }
                return go7Var;
            }
        }
        str = "";
        wz0Var = null;
        if (wz0Var == null) {
        }
        if (!equals2) {
        }
    }

    public final void k(File file, String str) {
        if (str == null || file == null) {
            Pair pair = this.i;
            if (pair != null && ((File) pair.second).exists()) {
                try {
                    ((File) this.i.second).delete();
                } catch (Exception unused) {
                }
            }
            this.i = null;
        } else {
            this.i = new Pair(str, file);
        }
        g();
    }
}
