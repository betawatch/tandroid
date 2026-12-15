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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class x9d {
    public final qxa a;
    public final r99 b;
    public final cia c;
    public final wl4 d;
    public final bn8 e;
    public final bn8 f;
    public mp6 h;
    public cad i;
    public ge9 j;
    public qed k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public bad s;
    public bad t;
    public mf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public x9d(boolean z, String str, String str2, String str3, qxa qxaVar) {
        this.a = qxaVar;
        r99 r99Var = new r99((byte) 6);
        r99Var.c = 1;
        r99Var.b = 1;
        this.b = r99Var;
        this.c = new cia(str, str2, str3, z);
        wl4 wl4Var = new wl4();
        wl4Var.c = new ArrayList();
        wl4Var.a = true;
        wl4Var.b = this;
        this.d = wl4Var;
        byte b = 16;
        this.e = new bn8(this, "PingSender", new cm5(b));
        this.f = new bn8(this, "PongSender", new cm5(b));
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
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        bm.f3(new je7((Object) aa5Var, r11.b, aa5Var.a, aa5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            r99 r99Var = this.b;
            if (r99Var.b != 1) {
                throw new y9d(1, "The current state of the WebSocket is not CREATED.");
            }
            r99Var.b = 2;
        }
        this.d.f();
        try {
            qxa qxaVar = this.a;
            try {
                qxaVar.a();
                h(qxaVar.g);
                ArrayList arrayList = this.l;
                mf8 mf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        z9d z9dVar = (z9d) obj;
                        if (z9dVar instanceof mf8) {
                            mf8Var = (mf8) z9dVar;
                            break;
                        }
                    }
                }
                this.u = mf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (y9d e) {
                Socket socket = qxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (y9d e2) {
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
            int F = ft8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                r99 r99Var = this.b;
                r99Var.b = 4;
                if (r99Var.c == 1) {
                    r99Var.c = 3;
                }
                g(bad.a(1000, null));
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
                    aa5 aa5Var = (aa5) obj;
                    try {
                        try {
                            aa5Var.getClass();
                        } catch (Throwable unused) {
                            aa5Var.getClass();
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
        bad badVar = this.s;
        bad badVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) wl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            aa5 aa5Var = (aa5) obj;
            try {
                try {
                    aa5Var.a((x9d) wl4Var.b, badVar, badVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                aa5Var.getClass();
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
        bn8 bn8Var = this.e;
        synchronized (bn8Var) {
        }
        bn8Var.e();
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

    public final void g(bad badVar) {
        if (badVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    qed qedVar = this.k;
                    if (qedVar == null) {
                        return;
                    }
                    qedVar.e(badVar);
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
        z9d z9dVar;
        z9d z9dVar2;
        String str;
        try {
            byte b = 1;
            mp6 mp6Var = new mp6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                cad cadVar = new cad(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                an7.a.nextBytes(bArr);
                String a = n41.a(bArr);
                cia ciaVar = this.c;
                ciaVar.e = a;
                String x = jo4.x("GET ", (String) ciaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) ciaVar.c});
                arrayList.add(cia.h);
                arrayList.add(cia.n);
                arrayList.add(cia.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) ciaVar.e});
                String str2 = (String) ciaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + n41.a(an7.a(str2))});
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
                    aa5 aa5Var = (aa5) obj2;
                    try {
                        try {
                            aa5Var.getClass();
                        } catch (Throwable unused) {
                            aa5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    cadVar.write(an7.a(sb));
                    cadVar.flush();
                    w64 w64Var = new w64(this);
                    try {
                        String b2 = an7.b(mp6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new y9d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            bp5 bp5Var = new bp5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = an7.b(mp6Var);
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
                                    throw new y9d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                w64.o0(sb2.toString(), treeMap);
                            }
                            if (bp5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        mp6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new i28(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + bp5Var, bp5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new i28(10, "The opening handshake response does not contain 'Upgrade' header.", bp5Var);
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
                                            throw new i28(12, "The opening handshake response does not contain 'Connection' header.", bp5Var);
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
                                                        throw new i28(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", bp5Var);
                                                    }
                                                    try {
                                                        if (!n41.a(MessageDigest.getInstance("SHA-1").digest(an7.a(jo4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new i28(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", bp5Var);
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
                                                                        if (vbf.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                mf8 mf8Var = new mf8(str4);
                                                                                mf8Var.c = 32768;
                                                                                z9dVar2 = mf8Var;
                                                                            } else {
                                                                                z9dVar2 = new z9d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (vbf.a(str5)) {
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
                                                                                        if (str == null || vbf.a(str)) {
                                                                                            if (!vbf.a(str5)) {
                                                                                                ji6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !vbf.a(str)) {
                                                                                                ji6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            z9dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            z9dVar = z9dVar2;
                                                                            if (z9dVar != null) {
                                                                                throw new i28(16, o40.j("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), bp5Var);
                                                                            }
                                                                            String str6 = z9dVar.a;
                                                                            cia ciaVar2 = ((x9d) w64Var.a).c;
                                                                            if (str6 == null) {
                                                                                ciaVar2.getClass();
                                                                            }
                                                                            throw new i28(17, o40.j("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), bp5Var);
                                                                        }
                                                                    }
                                                                }
                                                                z9dVar = null;
                                                                if (z9dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        z9d z9dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            z9d z9dVar4 = (z9d) obj3;
                                                            if (z9dVar4 instanceof mf8) {
                                                                if (z9dVar3 != null) {
                                                                    throw new i28(18, o40.k("'", z9dVar3.a, "' extension and '", z9dVar4.a, "' extension conflict with each other."), bp5Var);
                                                                }
                                                                z9dVar3 = z9dVar4;
                                                            }
                                                        }
                                                        ((x9d) w64Var.a).l = arrayList3;
                                                    }
                                                    w64Var.z0(bp5Var, treeMap);
                                                    this.h = mp6Var;
                                                    this.i = cadVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new i28(13, "'Upgrade' was not found in 'Connection' header.", bp5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new i28(11, "'websocket' was not found in 'Upgrade' header.", bp5Var);
                        } catch (Exception unused6) {
                            throw new y9d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new y9d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new y9d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new y9d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new y9d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        ge9 ge9Var = new ge9(this);
        qed qedVar = new qed(this);
        synchronized (this.g) {
            this.j = ge9Var;
            this.k = qedVar;
        }
        wl4 wl4Var = ge9Var.a.d;
        int i = 0;
        if (wl4Var != null) {
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        wl4 wl4Var2 = qedVar.a.d;
        if (wl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) wl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                aa5 aa5Var2 = (aa5) obj2;
                try {
                    try {
                        aa5Var2.getClass();
                    } catch (Throwable unused3) {
                        aa5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ge9Var.start();
        qedVar.start();
    }

    public final void j() {
        ge9 ge9Var;
        qed qedVar;
        synchronized (this.g) {
            ge9Var = this.j;
            qedVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ge9Var != null) {
            ge9Var.h();
        }
        if (qedVar != null) {
            qedVar.f();
        }
    }
}
