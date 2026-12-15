// default package

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class v9d {
    public final oxa a;
    public final p99 b;
    public final aia c;
    public final wl4 d;
    public final zm8 e;
    public final zm8 f;
    public kp6 h;
    public aad i;
    public ee9 j;
    public oed k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public z9d s;
    public z9d t;
    public kf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public v9d(boolean z, String str, String str2, String str3, oxa oxaVar) {
        this.a = oxaVar;
        p99 p99Var = new p99((byte) 6);
        p99Var.c = 1;
        p99Var.b = 1;
        this.b = p99Var;
        this.c = new aia(str, str2, str3, z);
        wl4 wl4Var = new wl4();
        wl4Var.c = new ArrayList();
        wl4Var.a = true;
        wl4Var.b = this;
        this.d = wl4Var;
        byte b = 16;
        this.e = new zm8(this, "PingSender", new am5(b));
        this.f = new zm8(this, "PongSender", new am5(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        bm.f3(new he7((Object) y95Var, r11.b, y95Var.a, y95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        y95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            p99 p99Var = this.b;
            if (p99Var.b != 1) {
                throw new w9d(1, "The current state of the WebSocket is not CREATED.");
            }
            p99Var.b = 2;
        }
        this.d.f();
        try {
            oxa oxaVar = this.a;
            try {
                oxaVar.a();
                h(oxaVar.g);
                ArrayList arrayList = this.l;
                kf8 kf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        x9d x9dVar = (x9d) obj;
                        if (x9dVar instanceof kf8) {
                            kf8Var = (kf8) x9dVar;
                            break;
                        }
                    }
                }
                this.u = kf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (w9d e) {
                Socket socket = oxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (w9d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.f();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = dt8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                p99 p99Var = this.b;
                p99Var.b = 4;
                if (p99Var.c == 1) {
                    p99Var.c = 3;
                }
                g(z9d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            gv2 gv2Var = new gv2("FinishThread", this, i, b);
            wl4 wl4Var = gv2Var.a.d;
            if (wl4Var != null) {
                ArrayList arrayList = (ArrayList) wl4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    y95 y95Var = (y95) obj;
                    try {
                        try {
                            y95Var.getClass();
                        } catch (Throwable unused) {
                            y95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            gv2Var.start();
        }
    }

    public final void d() {
        this.e.g();
        this.f.g();
        Socket socket = this.a.g;
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
        synchronized (this.b) {
            this.b.b = 5;
        }
        this.d.f();
        wl4 wl4Var = this.d;
        z9d z9dVar = this.s;
        z9d z9dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) wl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y95 y95Var = (y95) obj;
            try {
                try {
                    y95Var.a((v9d) wl4Var.b, z9dVar, z9dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                y95Var.getClass();
            }
        }
    }

    public final void e() {
        boolean z;
        synchronized (this.g) {
            this.o = true;
            z = this.p;
        }
        a();
        if (z) {
            f();
        }
    }

    public final void f() {
        zm8 zm8Var = this.e;
        synchronized (zm8Var) {
        }
        zm8Var.e();
        this.f.f();
    }

    public final void finalize() {
        boolean z;
        synchronized (this.b) {
            z = this.b.b == 1;
        }
        if (z) {
            d();
        }
        super.finalize();
    }

    public final void g(z9d z9dVar) {
        if (z9dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    oed oedVar = this.k;
                    if (oedVar == null) {
                        return;
                    }
                    oedVar.e(z9dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) {
        int i;
        x9d x9dVar;
        x9d x9dVar2;
        String str;
        try {
            byte b = 1;
            kp6 kp6Var = new kp6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                aad aadVar = new aad(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                ym7.a.nextBytes(bArr);
                String a = n41.a(bArr);
                aia aiaVar = this.c;
                aiaVar.e = a;
                String x = jo4.x("GET ", (String) aiaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) aiaVar.c});
                arrayList.add(aia.h);
                arrayList.add(aia.n);
                arrayList.add(aia.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) aiaVar.e});
                String str2 = (String) aiaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + n41.a(ym7.a(str2))});
                }
                StringBuilder m = o40.m(x, "\r\n");
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String[] strArr = (String[]) obj;
                    m.append(strArr[0]);
                    m.append(": ");
                    m.append(strArr[1]);
                    m.append("\r\n");
                }
                m.append("\r\n");
                String sb = m.toString();
                ArrayList arrayList2 = (ArrayList) this.d.u();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    y95 y95Var = (y95) obj2;
                    try {
                        try {
                            y95Var.getClass();
                        } catch (Throwable unused) {
                            y95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    aadVar.write(ym7.a(sb));
                    aadVar.flush();
                    w64 w64Var = new w64(this);
                    try {
                        String b2 = ym7.b(kp6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new w9d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            zo5 zo5Var = new zo5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = ym7.b(kp6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            w64.o0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new w9d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                w64.o0(sb2.toString(), treeMap);
                            }
                            if (zo5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        kp6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new g28(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + zo5Var, zo5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new g28(10, "The opening handshake response does not contain 'Upgrade' header.", zo5Var);
                            }
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String[] split = ((String) it.next()).split("\\s*,\\s*");
                                int length = split.length;
                                int i5 = 0;
                                while (i5 < length) {
                                    if ("websocket".equalsIgnoreCase(split[i5])) {
                                        List list2 = (List) treeMap.get("Connection");
                                        if (list2 == null || list2.size() == 0) {
                                            throw new g28(12, "The opening handshake response does not contain 'Connection' header.", zo5Var);
                                        }
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            String[] split2 = ((String) it2.next()).split("\\s*,\\s*");
                                            int length2 = split2.length;
                                            int i6 = 0;
                                            while (i6 < length2) {
                                                if ("Upgrade".equalsIgnoreCase(split2[i6])) {
                                                    List list3 = (List) treeMap.get("Sec-WebSocket-Accept");
                                                    if (list3 == null) {
                                                        throw new g28(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", zo5Var);
                                                    }
                                                    try {
                                                        if (!n41.a(MessageDigest.getInstance("SHA-1").digest(ym7.a(jo4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new g28(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", zo5Var);
                                                        }
                                                    } catch (Exception unused5) {
                                                    }
                                                    List list4 = (List) treeMap.get("Sec-WebSocket-Extensions");
                                                    if (list4 != null && list4.size() != 0) {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        Iterator it3 = list4.iterator();
                                                        while (it3.hasNext()) {
                                                            String[] split3 = ((String) it3.next()).split("\\s*,\\s*");
                                                            if (split3.length > 0) {
                                                                String str3 = split3[0];
                                                                if (str3 != null) {
                                                                    String[] split4 = str3.trim().split("\\s*;\\s*");
                                                                    if (split4.length != 0) {
                                                                        String str4 = split4[0];
                                                                        if (tbf.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                kf8 kf8Var = new kf8(str4);
                                                                                kf8Var.c = 32768;
                                                                                x9dVar2 = kf8Var;
                                                                            } else {
                                                                                x9dVar2 = new x9d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (tbf.a(str5)) {
                                                                                        if (split5.length != 2 || (str = split5[b]) == null) {
                                                                                            str = null;
                                                                                        } else {
                                                                                            int length3 = str.length();
                                                                                            if (length3 >= 2 && str.charAt(0) == '\"') {
                                                                                                int i8 = length3 - 1;
                                                                                                if (str.charAt(i8) == '\"') {
                                                                                                    str = str.substring(b, i8);
                                                                                                    if (str.indexOf(92) >= 0) {
                                                                                                        int length4 = str.length();
                                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                                        boolean z = false;
                                                                                                        for (int i9 = 0; i9 < length4; i9++) {
                                                                                                            char charAt2 = str.charAt(i9);
                                                                                                            if (charAt2 != '\\' || z) {
                                                                                                                sb3.append(charAt2);
                                                                                                                z = false;
                                                                                                            } else {
                                                                                                                z = true;
                                                                                                            }
                                                                                                        }
                                                                                                        str = sb3.toString();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (str == null || tbf.a(str)) {
                                                                                            if (!tbf.a(str5)) {
                                                                                                hi6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !tbf.a(str)) {
                                                                                                hi6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            x9dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            x9dVar = x9dVar2;
                                                                            if (x9dVar != null) {
                                                                                throw new g28(16, o40.j("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), zo5Var);
                                                                            }
                                                                            String str6 = x9dVar.a;
                                                                            aia aiaVar2 = ((v9d) w64Var.a).c;
                                                                            if (str6 == null) {
                                                                                aiaVar2.getClass();
                                                                            }
                                                                            throw new g28(17, o40.j("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), zo5Var);
                                                                        }
                                                                    }
                                                                }
                                                                x9dVar = null;
                                                                if (x9dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        x9d x9dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            x9d x9dVar4 = (x9d) obj3;
                                                            if (x9dVar4 instanceof kf8) {
                                                                if (x9dVar3 != null) {
                                                                    throw new g28(18, o40.k("'", x9dVar3.a, "' extension and '", x9dVar4.a, "' extension conflict with each other."), zo5Var);
                                                                }
                                                                x9dVar3 = x9dVar4;
                                                            }
                                                        }
                                                        ((v9d) w64Var.a).l = arrayList3;
                                                    }
                                                    w64Var.z0(zo5Var, treeMap);
                                                    this.h = kp6Var;
                                                    this.i = aadVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new g28(13, "'Upgrade' was not found in 'Connection' header.", zo5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new g28(11, "'websocket' was not found in 'Upgrade' header.", zo5Var);
                        } catch (Exception unused6) {
                            throw new w9d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new w9d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new w9d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new w9d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new w9d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        ee9 ee9Var = new ee9(this);
        oed oedVar = new oed(this);
        synchronized (this.g) {
            this.j = ee9Var;
            this.k = oedVar;
        }
        wl4 wl4Var = ee9Var.a.d;
        int i = 0;
        if (wl4Var != null) {
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.getClass();
                    } catch (Throwable unused) {
                        y95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        wl4 wl4Var2 = oedVar.a.d;
        if (wl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) wl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y95 y95Var2 = (y95) obj2;
                try {
                    try {
                        y95Var2.getClass();
                    } catch (Throwable unused3) {
                        y95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ee9Var.start();
        oedVar.start();
    }

    public final void j() {
        ee9 ee9Var;
        oed oedVar;
        synchronized (this.g) {
            ee9Var = this.j;
            oedVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ee9Var != null) {
            ee9Var.h();
        }
        if (oedVar != null) {
            oedVar.f();
        }
    }
}
